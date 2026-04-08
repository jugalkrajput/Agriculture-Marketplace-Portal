package com.agri.dao;

import com.agri.model.Product;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    // Helper method to extract number from string (e.g., "10 Kg" -> 10)
    private int getQuantityNumber(String qtyStr) {
        if (qtyStr == null || qtyStr.isEmpty()) {
            return 0;
        }
        try {
            // Remove all non-numeric characters
            String num = qtyStr.replaceAll("[^0-9]", "");
            if (num.isEmpty()) return 0;
            return Integer.parseInt(num);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    // Add Product Logic: Checks if crop exists for the farmer, then Updates or Inserts
    public boolean addProduct(Product p) {
        Connection con = null;
        try {
            con = DBUtil.getConnection();
            
            // Step 1: Check if the farmer already has this crop listed
            String checkSql = "SELECT product_id, quantity FROM products WHERE farmer_id=? AND crop_name=?";
            PreparedStatement psCheck = con.prepareStatement(checkSql);
            psCheck.setInt(1, p.getFarmerId());
            psCheck.setString(2, p.getCropName());
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                // Step 2: Product exists -> UPDATE Quantity (Merge Stock)
                int existingId = rs.getInt("product_id");
                String existingQtyStr = rs.getString("quantity");
                
                // Calculate total safely
                int oldQty = getQuantityNumber(existingQtyStr);
                int addQty = getQuantityNumber(p.getQuantity());
                int totalQty = oldQty + addQty;

                // Update the existing record
                String updateSql = "UPDATE products SET quantity=?, price=?, description=? WHERE product_id=?";
                PreparedStatement psUpdate = con.prepareStatement(updateSql);
                psUpdate.setString(1, String.valueOf(totalQty));
                psUpdate.setDouble(2, p.getPrice()); // Update to new price
                psUpdate.setString(3, p.getDescription());
                psUpdate.setInt(4, existingId);
                
                return psUpdate.executeUpdate() > 0;
                
            } else {
                // Step 3: Product does not exist -> INSERT New Record
                String insertSql = "INSERT INTO products(farmer_id, crop_name, quantity, price, description, upload_date) VALUES(?,?,?,?,?, CURDATE())";
                PreparedStatement psInsert = con.prepareStatement(insertSql);
                psInsert.setInt(1, p.getFarmerId());
                psInsert.setString(2, p.getCropName());
                psInsert.setString(3, p.getQuantity());
                psInsert.setDouble(4, p.getPrice());
                psInsert.setString(5, p.getDescription());
                return psInsert.executeUpdate() > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (con != null) con.close(); } catch (Exception e) { e.printStackTrace(); }
        }
        return false;
    }

    // Get all products with Farmer Name (and Farmer ID)
    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection()) {
            String sql = "SELECT p.*, u.name as farmer_name FROM products p JOIN users u ON p.farmer_id = u.id";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setFarmerId(rs.getInt("farmer_id")); // CRITICAL for ordering
                p.setCropName(rs.getString("crop_name"));
                p.setQuantity(rs.getString("quantity"));
                p.setPrice(rs.getDouble("price"));
                p.setDescription(rs.getString("description"));
                p.setFarmerName(rs.getString("farmer_name"));
                list.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
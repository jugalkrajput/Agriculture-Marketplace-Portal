package com.agri.dao;

import com.agri.model.Order;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {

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

    // Place Order and Update Stock (Decreases Stock)
    public boolean placeOrder(int buyerId, int productId, int farmerId, int orderQty) {
        Connection con = null;
        try {
            con = DBUtil.getConnection();
            con.setAutoCommit(false); // Transaction start

            // 1. Check current stock
            int currentStock = 0;
            String checkSql = "SELECT quantity FROM products WHERE product_id=?";
            PreparedStatement psCheck = con.prepareStatement(checkSql);
            psCheck.setInt(1, productId);
            ResultSet rs = psCheck.executeQuery();
            if (rs.next()) {
                currentStock = getQuantityNumber(rs.getString("quantity"));
            }

            if (currentStock < orderQty) {
                con.rollback();
                return false; // Not enough stock
            }

            // 2. Insert Order
            String insertSql = "INSERT INTO orders(buyer_id, product_id, farmer_id, quantity, status, order_date) VALUES(?, ?, ?, ?, 'Pending', CURDATE())";
            PreparedStatement psInsert = con.prepareStatement(insertSql);
            psInsert.setInt(1, buyerId);
            psInsert.setInt(2, productId);
            psInsert.setInt(3, farmerId);
            psInsert.setInt(4, orderQty);
            psInsert.executeUpdate();

            // 3. Decrease Product Stock
            int newStock = currentStock - orderQty;
            String updateSql = "UPDATE products SET quantity=? WHERE product_id=?";
            PreparedStatement psUpdate = con.prepareStatement(updateSql);
            psUpdate.setString(1, String.valueOf(newStock));
            psUpdate.setInt(2, productId);
            psUpdate.executeUpdate();

            con.commit(); // Transaction end
            return true;

        } catch (Exception e) {
            try { if (con != null) con.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            e.printStackTrace();
            return false;
        } finally {
            try { if (con != null) con.close(); } catch (Exception e) { e.printStackTrace(); }
        }
    }

    // Approve Order (Just updates status)
    public boolean approveOrder(int orderId) {
        try (Connection con = DBUtil.getConnection()) {
            String sql = "UPDATE orders SET status='Approved' WHERE order_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, orderId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Reject Order (Updates status AND Restores Stock)
    public boolean rejectOrder(int orderId) {
        Connection con = null;
        try {
            con = DBUtil.getConnection();
            con.setAutoCommit(false);

            // 1. Get Order Details (Product ID and Quantity to restore)
            int productId = 0;
            int orderQty = 0;
            String getOrderSql = "SELECT product_id, quantity FROM orders WHERE order_id=?";
            PreparedStatement ps1 = con.prepareStatement(getOrderSql);
            ps1.setInt(1, orderId);
            ResultSet rs = ps1.executeQuery();
            if (rs.next()) {
                productId = rs.getInt("product_id");
                orderQty = rs.getInt("quantity");
            }

            if (productId == 0) {
                con.rollback();
                return false; // Order not found
            }

            // 2. Get Current Product Stock
            int currentStock = 0;
            String getProdSql = "SELECT quantity FROM products WHERE product_id=?";
            PreparedStatement ps2 = con.prepareStatement(getProdSql);
            ps2.setInt(1, productId);
            ResultSet rs2 = ps2.executeQuery();
            if (rs2.next()) {
                currentStock = getQuantityNumber(rs2.getString("quantity"));
            }

            // 3. Restore Stock (Add orderQty back to currentStock)
            int newStock = currentStock + orderQty;
            String updateProdSql = "UPDATE products SET quantity=? WHERE product_id=?";
            PreparedStatement ps3 = con.prepareStatement(updateProdSql);
            ps3.setString(1, String.valueOf(newStock));
            ps3.setInt(2, productId);
            ps3.executeUpdate();

            // 4. Update Order Status to 'Rejected'
            String updateOrderSql = "UPDATE orders SET status='Rejected' WHERE order_id=?";
            PreparedStatement ps4 = con.prepareStatement(updateOrderSql);
            ps4.setInt(1, orderId);
            ps4.executeUpdate();

            con.commit();
            return true;

        } catch (Exception e) {
            try { if (con != null) con.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            e.printStackTrace();
            return false;
        } finally {
            try { if (con != null) con.close(); } catch (Exception e) { e.printStackTrace(); }
        }
    }

    // Get Orders for Farmer (Ascending Order)
    public List<Order> getFarmerOrders(int farmerId) {
        List<Order> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection()) {
            String sql = "SELECT o.*, u.name as buyer_name, p.crop_name FROM orders o " +
                         "JOIN users u ON o.buyer_id = u.id " +
                         "JOIN products p ON o.product_id = p.product_id " +
                         "WHERE o.farmer_id = ? ORDER BY o.order_id ASC";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, farmerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Order o = new Order();
                o.setOrderId(rs.getInt("order_id"));
                o.setCropName(rs.getString("crop_name"));
                o.setBuyerName(rs.getString("buyer_name"));
                o.setQuantity(rs.getInt("quantity"));
                o.setStatus(rs.getString("status"));
                list.add(o);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    // Get Orders for Buyer (Ascending Order)
    public List<Order> getBuyerOrders(int buyerId) {
        List<Order> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection()) {
            String sql = "SELECT o.*, u.name as farmer_name, p.crop_name FROM orders o " +
                         "JOIN users u ON o.farmer_id = u.id " +
                         "JOIN products p ON o.product_id = p.product_id " +
                         "WHERE o.buyer_id = ? ORDER BY o.order_id ASC";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, buyerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Order o = new Order();
                o.setOrderId(rs.getInt("order_id"));
                o.setCropName(rs.getString("crop_name"));
                o.setFarmerName(rs.getString("farmer_name"));
                o.setQuantity(rs.getInt("quantity"));
                o.setStatus(rs.getString("status"));
                list.add(o);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}
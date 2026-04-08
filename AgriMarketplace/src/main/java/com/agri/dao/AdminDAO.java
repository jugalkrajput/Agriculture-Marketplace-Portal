package com.agri.dao;

import com.agri.model.User;
import com.agri.model.Product;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminDAO {

    // Get all users except Admins
    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection()) {
            String sql = "SELECT * FROM users WHERE role != 'Admin'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setPhone(rs.getString("phone"));
                u.setRole(rs.getString("role"));
                list.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Get all products for Admin Panel
    public List<Product> getAllProductsAdmin() {
        List<Product> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection()) {
            String sql = "SELECT p.*, u.name as farmer_name FROM products p JOIN users u ON p.farmer_id = u.id";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setCropName(rs.getString("crop_name"));
                p.setQuantity(rs.getString("quantity"));
                p.setPrice(rs.getDouble("price"));
                p.setFarmerName(rs.getString("farmer_name"));
                list.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Delete User
    public boolean deleteUser(int userId) {
        try (Connection con = DBUtil.getConnection()) {
            // Optional: Delete user's orders first to avoid foreign key errors
            String sql1 = "DELETE FROM orders WHERE buyer_id=? OR farmer_id=?";
            PreparedStatement ps1 = con.prepareStatement(sql1);
            ps1.setInt(1, userId);
            ps1.setInt(2, userId);
            ps1.executeUpdate();

            // Optional: Delete user's products
            String sql2 = "DELETE FROM products WHERE farmer_id=?";
            PreparedStatement ps2 = con.prepareStatement(sql2);
            ps2.setInt(1, userId);
            ps2.executeUpdate();

            // Finally delete user
            String sql3 = "DELETE FROM users WHERE id=?";
            PreparedStatement ps3 = con.prepareStatement(sql3);
            ps3.setInt(1, userId);
            return ps3.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Delete Product
    public boolean deleteProduct(int productId) {
        try (Connection con = DBUtil.getConnection()) {
            // Delete orders for this product first
            String sql1 = "DELETE FROM orders WHERE product_id=?";
            PreparedStatement ps1 = con.prepareStatement(sql1);
            ps1.setInt(1, productId);
            ps1.executeUpdate();

            // Then delete product
            String sql2 = "DELETE FROM products WHERE product_id=?";
            PreparedStatement ps2 = con.prepareStatement(sql2);
            ps2.setInt(1, productId);
            return ps2.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
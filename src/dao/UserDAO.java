package dao;

import db.DBConnection;
import java.sql.*;

public class UserDAO {

   
    public static boolean register(String name, String email, String password, String role, String roll) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO users(name,email,password,role,roll_no) VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, role);
            ps.setString(5, roll);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLIntegrityConstraintViolationException e) {
            
            System.out.println("Email already exists ❌");
            return false;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    
    public static int login(String email, String password) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT id FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("id"); 
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public static int getUserId(String email, String password) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT id FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
    public static String getRole(String email, String password) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT role FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("role");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    public static String getName(String email, String password) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT name FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("name");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
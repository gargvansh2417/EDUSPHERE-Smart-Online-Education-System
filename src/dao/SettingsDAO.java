package dao;

import db.DBConnection;
import java.sql.*;

public class SettingsDAO {

  
    public static int getExamTime() {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT duration_minutes FROM exam_settings WHERE id=1";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(q);

            if (rs.next()) {
                return rs.getInt("duration_minutes");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 10; 
    }

    
    public static boolean updateExamTime(int minutes) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "UPDATE exam_settings SET duration_minutes=? WHERE id=1";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, minutes);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
package dao;

import db.DBConnection;
import java.sql.*;

public class ResultDAO {

    public static boolean saveResult(int studentId, int score, int total) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO results(student_id, score, total_marks) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, studentId);
            ps.setInt(2, score);
            ps.setInt(3, total);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public static String getTopper() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT users.name, results.score " +
                       "FROM results JOIN users ON users.id = results.student_id " +
                       "ORDER BY results.score DESC LIMIT 1";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            if (rs.next()) {
                return rs.getString("name") + " (" + rs.getInt("score") + ")";
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "No Data";
    }
    public static double getAverageScore() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT AVG(score) AS avg_score FROM results";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            if (rs.next()) {
                return rs.getDouble("avg_score");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
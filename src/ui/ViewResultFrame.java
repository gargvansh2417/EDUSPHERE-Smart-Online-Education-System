package ui;

import javax.swing.*;
import java.sql.*;
import db.DBConnection;

public class ViewResultFrame extends JFrame {

    JTextArea area;

    public ViewResultFrame() {
        setTitle("Results");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);

        area = new JTextArea();
        area.setBounds(20, 20, 350, 220);
        add(area);

        loadResults();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    void loadResults() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT users.name, users.roll_no, results.score, results.total_marks " +
                           "FROM users JOIN results ON users.id = results.student_id";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            StringBuilder sb = new StringBuilder();

            while (rs.next()) {
                sb.append("Name: ").append(rs.getString("name"))
                  .append(" | Roll: ").append(rs.getString("roll_no"))
                  .append(" | Score: ").append(rs.getInt("score"))
                  .append("/").append(rs.getInt("total_marks"))
                  .append("\n");
            }

            area.setText(sb.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
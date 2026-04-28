package dao;

import db.DBConnection;
import java.sql.*;
import java.util.*;
import model.Question;

public class QuestionDAO {

    
    public static boolean addQuestion(String question, String o1, String o2, String o3, String o4, int correct) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO questions(question, option1, option2, option3, option4, correct_option) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, question);
            ps.setString(2, o1);
            ps.setString(3, o2);
            ps.setString(4, o3);
            ps.setString(5, o4);
            ps.setInt(6, correct);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    
    public static List<Question> getAllQuestions() {
        List<Question> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM questions";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                Question q = new Question(
                        rs.getInt("id"),
                        rs.getString("question"),
                        rs.getString("option1"),
                        rs.getString("option2"),
                        rs.getString("option3"),
                        rs.getString("option4"),
                        rs.getInt("correct_option")
                );

                list.add(q);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
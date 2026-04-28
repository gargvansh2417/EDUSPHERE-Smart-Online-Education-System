package ui;

import javax.swing.*;
import dao.SettingsDAO;

public class AdminDashboard extends JFrame {

    String name;

    public AdminDashboard(String name) {
        this.name = name;

        setTitle("Admin Dashboard");
        setSize(350, 320); 
        setLayout(null);
        setLocationRelativeTo(null);

       
        JLabel label = new JLabel("Welcome " + name + " 👨‍🏫");
        label.setBounds(80, 20, 200, 30);
        add(label);

        
        JButton addQ = new JButton("Add Question");
        addQ.setBounds(90, 60, 150, 30);
        add(addQ);

        addQ.addActionListener(e -> new AddQuestionFrame());

      
        JButton result = new JButton("View Results");
        result.setBounds(90, 100, 150, 30);
        add(result);

        result.addActionListener(e -> new ViewResultFrame());

        
        JButton setTime = new JButton("Set Exam Time");
        setTime.setBounds(90, 140, 150, 30);
        add(setTime);

        setTime.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Enter time (minutes):");

            try {
                int minutes = Integer.parseInt(input);

                if (minutes <= 0) {
                    JOptionPane.showMessageDialog(this, "Invalid time ");
                    return;
                }

                boolean ok = SettingsDAO.updateExamTime(minutes);

                if (ok) {
                    JOptionPane.showMessageDialog(this, "Time Updated ");
                } else {
                    JOptionPane.showMessageDialog(this, "Error ");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input ");
            }
        });

       
        JButton logout = new JButton("Logout");
        logout.setBounds(90, 180, 150, 30);
        add(logout);

        logout.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
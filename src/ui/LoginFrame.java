package ui;

import javax.swing.*;
import java.awt.*;
import dao.UserDAO;
import ui.RegisterFrame;

public class LoginFrame extends JFrame {

    JTextField emailField;
    JPasswordField passwordField;

    public LoginFrame() {

        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {}

        setTitle("EDUSPHERE Login");
        setSize(350, 260);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(30, 30, 30));

        JLabel title = new JLabel("EDUSPHERE");
        title.setBounds(100, 10, 200, 30);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title);

        JLabel l1 = new JLabel("Email:");
        l1.setBounds(30, 60, 80, 25);
        l1.setForeground(Color.LIGHT_GRAY);
        add(l1);

        emailField = new JTextField();
        emailField.setBounds(110, 60, 180, 25);
        add(emailField);

        JLabel l2 = new JLabel("Password:");
        l2.setBounds(30, 100, 80, 25);
        l2.setForeground(Color.LIGHT_GRAY);
        add(l2);

        passwordField = new JPasswordField();
        passwordField.setBounds(110, 100, 180, 25);
        add(passwordField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(120, 150, 100, 35);
        add(loginBtn);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(120, 190, 100, 30);
        add(registerBtn);

        registerBtn.addActionListener(e -> {
            new RegisterFrame();  
            dispose();            
        });

        loginBtn.addActionListener(e -> {
            String email = emailField.getText().trim();
            String pass = new String(passwordField.getPassword()).trim();

            if (email.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields");
                return;
            }

            int userId = UserDAO.getUserId(email, pass);
            String role = UserDAO.getRole(email, pass);
            String name = UserDAO.getName(email, pass);

           
            System.out.println("ID: " + userId + " Role: " + role + " Name: " + name);

            if (userId != -1 && role != null && name != null) {

                dispose();

                if (role.equalsIgnoreCase("admin")) {
                    new AdminDashboard(name);
                } else {
                    new StudentDashboard(userId, name);
                }

            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login");
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new LoginFrame();
    }
}
package ui;

import javax.swing.*;
import java.awt.*;

public class AuthFrame extends JFrame {

    public AuthFrame() {
        setTitle("EDUSPHERE");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();

       
        JPanel loginPanel = new JPanel(null);

        JLabel l1 = new JLabel("Email:");
        l1.setBounds(30, 40, 80, 25);
        loginPanel.add(l1);

        JTextField email = new JTextField();
        email.setBounds(120, 40, 200, 25);
        loginPanel.add(email);

        JLabel l2 = new JLabel("Password:");
        l2.setBounds(30, 80, 80, 25);
        loginPanel.add(l2);

        JPasswordField pass = new JPasswordField();
        pass.setBounds(120, 80, 200, 25);
        loginPanel.add(pass);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(140, 130, 100, 30);
        loginPanel.add(loginBtn);

      
        loginBtn.addActionListener(e -> {
            String em = email.getText();
            String pw = new String(pass.getPassword());

            int userId = dao.UserDAO.getUserId(em, pw);
            String role = dao.UserDAO.getRole(em, pw);
            String name = dao.UserDAO.getName(em, pw);
            
            if (userId != -1 && role != null) {
                dispose();

                if (role.equalsIgnoreCase("student")) {
                    new StudentDashboard(userId, name);
                } else {
                    new AdminDashboard(name);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login ❌");
            }
        });

        
        JPanel registerPanel = new JPanel(null);

        JTextField name = new JTextField();
        JTextField emailR = new JTextField();
        JPasswordField passR = new JPasswordField();
        JComboBox<String> roleBox = new JComboBox<>(new String[]{"student", "admin"});

        name.setBounds(120, 20, 200, 25);
        emailR.setBounds(120, 60, 200, 25);
        passR.setBounds(120, 100, 200, 25);
        roleBox.setBounds(120, 140, 200, 25);

        registerPanel.add(new JLabel("Name:")).setBounds(30, 20, 80, 25);
        registerPanel.add(name);

        registerPanel.add(new JLabel("Email:")).setBounds(30, 60, 80, 25);
        registerPanel.add(emailR);

        registerPanel.add(new JLabel("Password:")).setBounds(30, 100, 80, 25);
        registerPanel.add(passR);

        registerPanel.add(new JLabel("Role:")).setBounds(30, 140, 80, 25);
        registerPanel.add(roleBox);

        JButton regBtn = new JButton("Register");
        regBtn.setBounds(140, 190, 100, 30);
        registerPanel.add(regBtn);

        
        regBtn.addActionListener(e -> {
            boolean ok = dao.UserDAO.register(
                    name.getText(),
                    emailR.getText(),
                    new String(passR.getPassword()),
                    roleBox.getSelectedItem().toString(),
                    null
            );

            if (ok) {
                JOptionPane.showMessageDialog(this, "Registered ✅");
            } else {
                JOptionPane.showMessageDialog(this, "Error ❌");
            }
        });

        
        tabs.add("Login", loginPanel);
        tabs.add("Register", registerPanel);

        add(tabs);
        setVisible(true);
    }

    public static void main(String[] args) {
        new AuthFrame();
    }
}
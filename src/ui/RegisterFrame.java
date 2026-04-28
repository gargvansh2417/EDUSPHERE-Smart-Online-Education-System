package ui;

import javax.swing.*;
import dao.UserDAO;
import ui.LoginFrame;

public class RegisterFrame extends JFrame {

    JTextField nameField, emailField, rollField;
    JPasswordField passwordField;
    JComboBox<String> roleBox;

    public RegisterFrame() {
        setTitle("EDUSPHERE Register");
        setSize(350, 300);
        setLayout(null);

        
        JLabel l1 = new JLabel("Name:");
        l1.setBounds(20, 20, 100, 25);
        add(l1);

        nameField = new JTextField();
        nameField.setBounds(120, 20, 180, 25);
        add(nameField);

        
        JLabel l2 = new JLabel("Email:");
        l2.setBounds(20, 60, 100, 25);
        add(l2);

        emailField = new JTextField();
        emailField.setBounds(120, 60, 180, 25);
        add(emailField);

        
        JLabel l3 = new JLabel("Password:");
        l3.setBounds(20, 100, 100, 25);
        add(l3);

        passwordField = new JPasswordField();
        passwordField.setBounds(120, 100, 180, 25);
        add(passwordField);

        
        JLabel l4 = new JLabel("Role:");
        l4.setBounds(20, 140, 100, 25);
        add(l4);

        String roles[] = {"student", "admin"};
        roleBox = new JComboBox<>(roles);
        roleBox.setBounds(120, 140, 180, 25);
        add(roleBox);

        
        JLabel l5 = new JLabel("Roll No:");
        l5.setBounds(20, 180, 100, 25);
        add(l5);

        rollField = new JTextField();
        rollField.setBounds(120, 180, 180, 25);
        add(rollField);

        
        roleBox.addActionListener(e -> {
            String role = roleBox.getSelectedItem().toString();

            if (role.equals("admin")) {
                rollField.setText("");
                rollField.setEnabled(false); 
            } else {
                rollField.setEnabled(true); 
            }
        });

        
        rollField.setEnabled(true);

        
        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(120, 220, 100, 30);
        add(registerBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(230, 220, 80, 30);
        add(backBtn);

        backBtn.addActionListener(e -> {
            new LoginFrame();  
            dispose();         
        });

        
        registerBtn.addActionListener(e -> {
            String name = nameField.getText();
            String email = emailField.getText();
            String pass = new String(passwordField.getPassword());
            String role = roleBox.getSelectedItem().toString();
            String roll = rollField.getText();

           
            if (role.equals("admin")) {
                roll = null;
            }

            boolean success = UserDAO.register(name, email, pass, role, roll);

            if (success) {
                JOptionPane.showMessageDialog(this, "Registration Successful 🔥");
            } else {
                JOptionPane.showMessageDialog(this, "Error ❌ Mail aleady exist");
            }
        });

        
        roleBox.setSelectedItem("student");

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new RegisterFrame();
    }
}
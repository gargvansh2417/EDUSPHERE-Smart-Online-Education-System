package ui;

import javax.swing.*;

public class StudentDashboard extends JFrame {

    int studentId;
    String name;

    public StudentDashboard(int id, String name) {
        this.studentId = id;
        this.name = name;

        setTitle("Student Dashboard");
        setSize(350, 250);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel label = new JLabel("Welcome " + name + " 👨‍🎓");
        label.setBounds(80, 40, 200, 30);
        add(label);

        JButton examBtn = new JButton("Start Exam");
        examBtn.setBounds(100, 100, 140, 35);
        add(examBtn);

        examBtn.addActionListener(e -> {
            new ExamFrame(studentId);
            dispose();
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
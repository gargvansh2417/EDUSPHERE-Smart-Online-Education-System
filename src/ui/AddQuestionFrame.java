package ui;

import javax.swing.*;
import dao.QuestionDAO;

public class AddQuestionFrame extends JFrame {

    JTextField questionField, o1Field, o2Field, o3Field, o4Field;
    JComboBox<String> correctBox;

    public AddQuestionFrame() {
        setTitle("Add Question");
        setSize(400, 360);
        setLayout(null);
        setLocationRelativeTo(null);

       
        JLabel l1 = new JLabel("Question:");
        l1.setBounds(20, 20, 100, 25);
        add(l1);

        questionField = new JTextField();
        questionField.setBounds(120, 20, 230, 25);
        add(questionField);

        
        JLabel l2 = new JLabel("Option 1:");
        l2.setBounds(20, 60, 100, 25);
        add(l2);

        o1Field = new JTextField();
        o1Field.setBounds(120, 60, 230, 25);
        add(o1Field);

        JLabel l3 = new JLabel("Option 2:");
        l3.setBounds(20, 100, 100, 25);
        add(l3);

        o2Field = new JTextField();
        o2Field.setBounds(120, 100, 230, 25);
        add(o2Field);

        JLabel l4 = new JLabel("Option 3:");
        l4.setBounds(20, 140, 100, 25);
        add(l4);

        o3Field = new JTextField();
        o3Field.setBounds(120, 140, 230, 25);
        add(o3Field);

        JLabel l5 = new JLabel("Option 4:");
        l5.setBounds(20, 180, 100, 25);
        add(l5);

        o4Field = new JTextField();
        o4Field.setBounds(120, 180, 230, 25);
        add(o4Field);

        
        JLabel l6 = new JLabel("Correct:");
        l6.setBounds(20, 220, 100, 25);
        add(l6);

        String options[] = {"1", "2", "3", "4"};
        correctBox = new JComboBox<>(options);
        correctBox.setBounds(120, 220, 230, 25);
        add(correctBox);

        
        JButton addBtn = new JButton("Add Question");
        addBtn.setBounds(120, 260, 150, 30);
        add(addBtn);

        
        addBtn.addActionListener(e -> {
            String q = questionField.getText().trim();
            String o1 = o1Field.getText().trim();
            String o2 = o2Field.getText().trim();
            String o3 = o3Field.getText().trim();
            String o4 = o4Field.getText().trim();

            
            if (q.isEmpty() || o1.isEmpty() || o2.isEmpty() || o3.isEmpty() || o4.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields required ⚠️");
                return;
            }

            int correct = Integer.parseInt(correctBox.getSelectedItem().toString());

            boolean success = QuestionDAO.addQuestion(q, o1, o2, o3, o4, correct);

            if (success) {
                JOptionPane.showMessageDialog(this, "Question Added ✅");

                
                questionField.setText("");
                o1Field.setText("");
                o2Field.setText("");
                o3Field.setText("");
                o4Field.setText("");
                correctBox.setSelectedIndex(0);

            } else {
                JOptionPane.showMessageDialog(this, "Error ❌");
            }
        });

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        setVisible(true);
    }

    public static void main(String[] args) {
        new AddQuestionFrame();
    }
}
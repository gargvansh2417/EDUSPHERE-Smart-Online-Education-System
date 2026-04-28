package ui;

import javax.swing.*;
import dao.QuestionDAO;
import model.Question;
import java.util.List;
import dao.ResultDAO;
import dao.SettingsDAO;

public class ExamFrame extends JFrame {

    List<Question> questions;
    int index = 0;
    int score = 0;
    int studentId;

    int[] answers;

    JLabel qLabel, timerLabel, countLabel;
    JRadioButton o1, o2, o3, o4;
    ButtonGroup bg;

    javax.swing.Timer timer;
    int timeLeft;

    public ExamFrame(int id) {
        this.studentId = id;

        setTitle("Exam");
        setSize(550, 400);
        setLayout(null);
        setLocationRelativeTo(null);

        questions = QuestionDAO.getAllQuestions();
        
        if (questions == null || questions.size() == 0) {
            JOptionPane.showMessageDialog(this, "No questions available ❌");
            dispose();
            return;
        }

        answers = new int[questions.size()];

        
        int minutes = SettingsDAO.getExamTime();
        this.timeLeft = minutes * 60;

       
        timerLabel = new JLabel();
        timerLabel.setBounds(400, 10, 120, 25);
        add(timerLabel);

       
        countLabel = new JLabel();
        countLabel.setBounds(20, 10, 120, 25);
        add(countLabel);

        
        qLabel = new JLabel();
        qLabel.setBounds(20, 50, 500, 30);
        add(qLabel);

       
        o1 = new JRadioButton();
        o1.setBounds(20, 90, 400, 25);
        o2 = new JRadioButton();
        o2.setBounds(20, 120, 400, 25);
        o3 = new JRadioButton();
        o3.setBounds(20, 150, 400, 25);
        o4 = new JRadioButton();
        o4.setBounds(20, 180, 400, 25);

        bg = new ButtonGroup();
        bg.add(o1); bg.add(o2); bg.add(o3); bg.add(o4);

        add(o1); add(o2); add(o3); add(o4);

        
        JButton backBtn = new JButton("Back");
        backBtn.setBounds(50, 260, 100, 35);
        add(backBtn);

        JButton nextBtn = new JButton("Next");
        nextBtn.setBounds(200, 260, 100, 35);
        add(nextBtn);

        JButton exitBtn = new JButton("Exit");
        exitBtn.setBounds(350, 260, 100, 35);
        add(exitBtn);

        loadQuestion();

        
        timer = new javax.swing.Timer(1000, e -> {
            timeLeft--;

            int min = timeLeft / 60;
            int sec = timeLeft % 60;

            timerLabel.setText(String.format("Time: %02d:%02d", min, sec));

            if (timeLeft <= 10) {
                timerLabel.setForeground(java.awt.Color.RED);
            }

            if (timeLeft <= 0) {
                timer.stop();
                submitExam();
            }
        });
        timer.start();

        
        nextBtn.addActionListener(e -> {

            
            if (!o1.isSelected() && !o2.isSelected() && !o3.isSelected() && !o4.isSelected()) {
                JOptionPane.showMessageDialog(this, "Please select an option ⚠️");
                return;
            }

            saveAnswer();

            if (index < questions.size() - 1) {
                index++;
                loadQuestion();
            } else {
                timer.stop();
                submitExam();
            }
        });

        
        backBtn.addActionListener(e -> {
            if (index > 0) {
                saveAnswer();
                index--;
                loadQuestion();
            }
        });

        
        exitBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure to exit?\nYour exam will be submitted!",
                    "Confirm Exit",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                timer.stop();
                submitExam();
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    
    void loadQuestion() {
        Question q = questions.get(index);

        countLabel.setText("Q " + (index + 1) + "/" + questions.size());

        qLabel.setText((index + 1) + ". " + q.question);

        o1.setText(q.o1);
        o2.setText(q.o2);
        o3.setText(q.o3);
        o4.setText(q.o4);

        bg.clearSelection();

        
        if (answers[index] == 1) o1.setSelected(true);
        else if (answers[index] == 2) o2.setSelected(true);
        else if (answers[index] == 3) o3.setSelected(true);
        else if (answers[index] == 4) o4.setSelected(true);
    }

    
    void saveAnswer() {
        int selected = 0;

        if (o1.isSelected()) selected = 1;
        else if (o2.isSelected()) selected = 2;
        else if (o3.isSelected()) selected = 3;
        else if (o4.isSelected()) selected = 4;

        answers[index] = selected;
    }

    
    void submitExam() {

        score = 0;

        for (int i = 0; i < questions.size(); i++) {
            if (answers[i] == questions.get(i).correct) {
                score++;
            }
        }

        ResultDAO.saveResult(studentId, score, questions.size());

        JOptionPane.showMessageDialog(this,
                "Exam Submitted ✅\nScore: " + score + "/" + questions.size());

        dispose();
    }
}
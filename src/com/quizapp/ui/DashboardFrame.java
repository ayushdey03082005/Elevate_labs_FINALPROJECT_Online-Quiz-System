package com.quizapp.ui;

import com.quizapp.dao.QuizDAO;
import com.quizapp.dao.ResultDAO;
import com.quizapp.model.Quiz;
import com.quizapp.model.Result;
import com.quizapp.model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DashboardFrame extends JFrame {
    private User user;
    private JComboBox<Quiz> quizCombo;

    public DashboardFrame(User user) {
        this.user = user;
        setTitle("Quiz Dashboard - " + user.getUsername());
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel welcome = new JLabel("Welcome, " + user.getFullName() + "!", SwingConstants.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 18));
        add(welcome, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        List<Quiz> quizzes = new QuizDAO().getAllQuizzes();
        quizCombo = new JComboBox<>(quizzes.toArray(new Quiz[0]));
        centerPanel.add(new JLabel("Select Quiz:"));
        centerPanel.add(quizCombo);
        JButton startBtn = new JButton("Start Quiz");
        centerPanel.add(startBtn);
        add(centerPanel, BorderLayout.CENTER);

        JButton resultsBtn = new JButton("View My Results");
        JButton logoutBtn = new JButton("Logout");
        JPanel bottom = new JPanel();
        bottom.add(resultsBtn);
        bottom.add(logoutBtn);
        add(bottom, BorderLayout.SOUTH);

        startBtn.addActionListener(e -> {
            Quiz selected = (Quiz) quizCombo.getSelectedItem();
            if (selected != null) {
                new QuizFrame(user, selected).setVisible(true);
                dispose();
            }
        });

        resultsBtn.addActionListener(e -> showResults());
        logoutBtn.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }

    private void showResults() {
        List<Result> results = new ResultDAO().getResultsForUser(user.getId());
        String[] columns = {"Quiz", "Score", "Correct/Total", "Time Taken", "Date"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        for (Result r : results) {
            model.addRow(new Object[]{
                    r.getQuizTitle(), r.getScore(), r.getCorrectAnswers() + "/" + r.getTotalQuestions(),
                    String.format("%02d:%02d", r.getTimeTakenSeconds() / 60, r.getTimeTakenSeconds() % 60),
                    r.getAttemptedAt()
            });
        }
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(550, 300));
        JOptionPane.showMessageDialog(this, scrollPane, "My Quiz Results", JOptionPane.PLAIN_MESSAGE);
    }
}

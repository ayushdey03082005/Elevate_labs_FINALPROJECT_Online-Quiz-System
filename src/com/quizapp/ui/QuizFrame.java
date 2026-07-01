package com.quizapp.ui;

import com.quizapp.dao.QuestionDAO;
import com.quizapp.dao.ResultDAO;
import com.quizapp.model.Question;
import com.quizapp.model.Quiz;
import com.quizapp.model.User;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class QuizFrame extends JFrame {
    private User user;
    private Quiz quiz;
    private List<Question> questions;
    private int currentIndex = 0;
    private int remainingSeconds;
    private int elapsedSeconds = 0;
    private Timer timer;

    private JLabel questionLabel;
    private JLabel timerLabel;
    private JLabel counterLabel;
    private JRadioButton optA, optB, optC, optD;
    private ButtonGroup group;
    private JButton nextBtn, prevBtn, submitBtn;

    public QuizFrame(User user, Quiz quiz) {
        this.user = user;
        this.quiz = quiz;
        this.questions = new QuestionDAO().getQuestionsByQuiz(quiz.getId());
        this.remainingSeconds = quiz.getDurationMinutes() * 60;

        setTitle("Quiz - " + quiz.getTitle());
        setSize(550, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // force use of Submit button
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new BorderLayout());
        counterLabel = new JLabel();
        timerLabel = new JLabel();
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        topPanel.add(counterLabel, BorderLayout.WEST);
        topPanel.add(timerLabel, BorderLayout.EAST);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        optA = new JRadioButton();
        optB = new JRadioButton();
        optC = new JRadioButton();
        optD = new JRadioButton();
        group = new ButtonGroup();
        group.add(optA); group.add(optB); group.add(optC); group.add(optD);
        centerPanel.add(questionLabel);
        centerPanel.add(Box.createVerticalStrut(15));
        centerPanel.add(optA);
        centerPanel.add(optB);
        centerPanel.add(optC);
        centerPanel.add(optD);
        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        prevBtn = new JButton("Previous");
        nextBtn = new JButton("Next");
        submitBtn = new JButton("Submit Quiz");
        bottomPanel.add(prevBtn);
        bottomPanel.add(nextBtn);
        bottomPanel.add(submitBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        prevBtn.addActionListener(e -> { saveCurrentAnswer(); currentIndex--; showQuestion(); });
        nextBtn.addActionListener(e -> { saveCurrentAnswer(); currentIndex++; showQuestion(); });
        submitBtn.addActionListener(e -> { saveCurrentAnswer(); confirmAndSubmit(); });

        showQuestion();
        startTimer();
    }

    private void startTimer() {
        timer = new Timer(1000, e -> {
            remainingSeconds--;
            elapsedSeconds++;
            updateTimerLabel();
            if (remainingSeconds <= 0) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Time's up! Submitting your quiz.");
                saveCurrentAnswer();
                finishQuiz();
            }
        });
        updateTimerLabel();
        timer.start();
    }

    private void updateTimerLabel() {
        int m = remainingSeconds / 60;
        int s = remainingSeconds % 60;
        timerLabel.setText(String.format("Time Left: %02d:%02d", m, s));
    }

    private void showQuestion() {
        Question q = questions.get(currentIndex);
        counterLabel.setText("Question " + (currentIndex + 1) + " of " + questions.size());
        questionLabel.setText("<html><body style='width:400px'>" + (currentIndex + 1) + ". "
                + q.getText() + "</body></html>");
        optA.setText("A. " + q.getOptionA());
        optB.setText("B. " + q.getOptionB());
        optC.setText("C. " + q.getOptionC());
        optD.setText("D. " + q.getOptionD());
        group.clearSelection();
        if (q.getSelectedOption() != null) {
            switch (Character.toUpperCase(q.getSelectedOption())) {
                case 'A': optA.setSelected(true); break;
                case 'B': optB.setSelected(true); break;
                case 'C': optC.setSelected(true); break;
                case 'D': optD.setSelected(true); break;
            }
        }
        prevBtn.setEnabled(currentIndex > 0);
        nextBtn.setEnabled(currentIndex < questions.size() - 1);
    }

    private void saveCurrentAnswer() {
        Question q = questions.get(currentIndex);
        if (optA.isSelected()) q.setSelectedOption('A');
        else if (optB.isSelected()) q.setSelectedOption('B');
        else if (optC.isSelected()) q.setSelectedOption('C');
        else if (optD.isSelected()) q.setSelectedOption('D');
    }

    private void confirmAndSubmit() {
        int unanswered = 0;
        for (Question q : questions) if (q.getSelectedOption() == null) unanswered++;
        String msg = unanswered > 0
                ? "You have " + unanswered + " unanswered question(s). Submit anyway?"
                : "Submit your quiz?";
        int choice = JOptionPane.showConfirmDialog(this, msg, "Confirm Submit", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            timer.stop();
            finishQuiz();
        }
    }

    private void finishQuiz() {
        int correct = 0, score = 0;
        for (Question q : questions) {
            if (q.isCorrect()) { correct++; score += q.getMarks(); }
        }
        new ResultDAO().saveResult(user.getId(), quiz.getId(), score, questions.size(),
                correct, elapsedSeconds, questions);
        new ResultFrame(quiz, questions, score, correct, elapsedSeconds).setVisible(true);
        dispose();
    }
}

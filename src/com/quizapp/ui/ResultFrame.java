package com.quizapp.ui;

import com.quizapp.model.Question;
import com.quizapp.model.Quiz;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ResultFrame extends JFrame {
    public ResultFrame(Quiz quiz, List<Question> questions, int score, int correct, int timeTakenSeconds) {
        setTitle("Quiz Results - " + quiz.getTitle());
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel summary = new JLabel(String.format(
                "<html><h2>%s</h2>Score: %d &nbsp;|&nbsp; Correct: %d / %d &nbsp;|&nbsp; Time Taken: %02d:%02d</html>",
                quiz.getTitle(), score, correct, questions.size(),
                timeTakenSeconds / 60, timeTakenSeconds % 60));
        summary.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(summary, BorderLayout.NORTH);

        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        int i = 1;
        for (Question q : questions) {
            String selected = q.getSelectedOption() == null ? "Not answered" : q.getSelectedOption().toString();
            String status = q.isCorrect() ? "Correct" : "Incorrect";
            String color = q.isCorrect() ? "green" : "red";
            JLabel qLabel = new JLabel("<html><body style='width:500px'>" + i + ". " + q.getText()
                    + "<br>Your answer: " + selected + " &nbsp;|&nbsp; Correct answer: " + q.getCorrectOption()
                    + " (<span style='color:" + color + "'>" + status + "</span>)</body></html>");
            qLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
            listPanel.add(qLabel);
            listPanel.add(new JSeparator());
            i++;
        }
        JScrollPane scrollPane = new JScrollPane(listPanel);
        add(scrollPane, BorderLayout.CENTER);

        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());
        JPanel bottom = new JPanel();
        bottom.add(closeBtn);
        add(bottom, BorderLayout.SOUTH);
    }
}

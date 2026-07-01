package com.quizapp.ui;

import com.quizapp.dao.UserDAO;

import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {
    private JTextField usernameField, fullNameField, emailField;
    private JPasswordField passwordField;

    public RegisterFrame() {
        setTitle("Quiz App - Register");
        setSize(380, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] labels = {"Username:", "Password:", "Full Name:", "Email:"};
        usernameField = new JTextField(15);
        passwordField = new JPasswordField(15);
        fullNameField = new JTextField(15);
        emailField = new JTextField(15);
        JComponent[] fields = {usernameField, passwordField, fullNameField, emailField};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i;
            add(new JLabel(labels[i]), gbc);
            gbc.gridx = 1;
            add(fields[i], gbc);
        }

        JButton registerBtn = new JButton("Register");
        JButton backBtn = new JButton("Back to Login");
        gbc.gridx = 0; gbc.gridy = labels.length;
        add(registerBtn, gbc);
        gbc.gridx = 1;
        add(backBtn, gbc);

        registerBtn.addActionListener(e -> doRegister());
        backBtn.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }

    private void doRegister() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String fullName = fullNameField.getText().trim();
        String email = emailField.getText().trim();
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username and password are required.");
            return;
        }
        boolean success = new UserDAO().register(username, password, fullName, email);
        if (success) {
            JOptionPane.showMessageDialog(this, "Registration successful! Please login.");
            new LoginFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Registration failed. Username may already exist.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

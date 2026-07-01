package com.quizapp.dao;

import com.quizapp.db.DBConnection;
import com.quizapp.model.Quiz;

import java.sql.*;
import java.util.*;

public class QuizDAO {

    public List<Quiz> getAllQuizzes() {
        List<Quiz> quizzes = new ArrayList<>();
        String sql = "SELECT * FROM quizzes";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                quizzes.add(new Quiz(rs.getInt("id"), rs.getString("title"),
                        rs.getString("description"), rs.getInt("duration_minutes")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return quizzes;
    }
}

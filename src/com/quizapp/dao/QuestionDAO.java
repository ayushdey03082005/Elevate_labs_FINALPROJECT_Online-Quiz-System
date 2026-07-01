package com.quizapp.dao;

import com.quizapp.db.DBConnection;
import com.quizapp.model.Question;

import java.sql.*;
import java.util.*;

public class QuestionDAO {

    public List<Question> getQuestionsByQuiz(int quizId) {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM questions WHERE quiz_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, quizId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    questions.add(new Question(
                            rs.getInt("id"), rs.getInt("quiz_id"), rs.getString("question_text"),
                            rs.getString("option_a"), rs.getString("option_b"),
                            rs.getString("option_c"), rs.getString("option_d"),
                            rs.getString("correct_option").charAt(0), rs.getInt("marks")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        Collections.shuffle(questions); // randomize order per attempt
        return questions;
    }
}

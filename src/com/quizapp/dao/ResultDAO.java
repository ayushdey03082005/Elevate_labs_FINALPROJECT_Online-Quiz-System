package com.quizapp.dao;

import com.quizapp.db.DBConnection;
import com.quizapp.model.Question;
import com.quizapp.model.Result;

import java.sql.*;
import java.util.*;

public class ResultDAO {

    public int saveResult(int userId, int quizId, int score, int totalQuestions, int correctAnswers,
                           int timeTakenSeconds, List<Question> questions) {
        String sql = "INSERT INTO quiz_results " +
                "(user_id, quiz_id, score, total_questions, correct_answers, time_taken_seconds) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, userId);
            ps.setInt(2, quizId);
            ps.setInt(3, score);
            ps.setInt(4, totalQuestions);
            ps.setInt(5, correctAnswers);
            ps.setInt(6, timeTakenSeconds);
            ps.executeUpdate();

            int resultId = -1;
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) resultId = keys.getInt(1);
            }
            saveAnswers(con, resultId, questions);
            return resultId;
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }

    private void saveAnswers(Connection con, int resultId, List<Question> questions) throws SQLException {
        String sql = "INSERT INTO quiz_answers (result_id, question_id, selected_option, is_correct) " +
                "VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            for (Question q : questions) {
                ps.setInt(1, resultId);
                ps.setInt(2, q.getId());
                if (q.getSelectedOption() != null) {
                    ps.setString(3, q.getSelectedOption().toString());
                } else {
                    ps.setNull(3, Types.CHAR);
                }
                ps.setBoolean(4, q.isCorrect());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    public List<Result> getResultsForUser(int userId) {
        List<Result> results = new ArrayList<>();
        String sql = "SELECT r.*, q.title AS quiz_title FROM quiz_results r " +
                "JOIN quizzes q ON r.quiz_id = q.id WHERE r.user_id = ? ORDER BY r.attempted_at DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    results.add(new Result(
                            rs.getInt("id"), rs.getInt("user_id"), rs.getInt("quiz_id"),
                            rs.getString("quiz_title"), rs.getInt("score"), rs.getInt("total_questions"),
                            rs.getInt("correct_answers"), rs.getInt("time_taken_seconds"),
                            rs.getTimestamp("attempted_at")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return results;
    }
}

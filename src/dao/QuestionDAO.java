package dao;

import config.DBConnection;
import model.Question;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuestionDAO {

    // ========== ADD QUESTION ==========
    public boolean addQuestion(Question q) {

        String sql = "INSERT INTO questions (quiz_id, question, option_a, option_b, option_c, option_d, correct) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, q.getQuizId());
            ps.setString(2, q.getQuestionText());
            ps.setString(3, q.getOptionA());
            ps.setString(4, q.getOptionB());
            ps.setString(5, q.getOptionC());
            ps.setString(6, q.getOptionD());
            ps.setString(7, q.getCorrect());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                // 🔥 UPDATE QUIZ QUESTION COUNT
                String upd = "UPDATE quizzes SET total_questions = total_questions + 1 WHERE id = ?";
                PreparedStatement ps2 = con.prepareStatement(upd);
                ps2.setInt(1, q.getQuizId());
                ps2.executeUpdate();

                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ========== READ QUESTIONS (BY QUIZ ID) ==========
    public List<Question> getQuestionsByQuiz(int quizId) {
        List<Question> list = new ArrayList<>();
        String sql = "SELECT * FROM questions WHERE quiz_id = ?";

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quizId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Question q = new Question();
                q.setId(rs.getInt("id"));
                q.setQuizId(rs.getInt("quiz_id"));
                q.setQuestionText(rs.getString("question"));
                q.setOptionA(rs.getString("option_a"));
                q.setOptionB(rs.getString("option_b"));
                q.setOptionC(rs.getString("option_c"));
                q.setOptionD(rs.getString("option_d"));
                q.setCorrect(rs.getString("correct"));

                list.add(q);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ========== GET QUESTION BY ID ==========
    public Question getQuestionById(int id) {
        String sql = "SELECT * FROM questions WHERE id = ?";
        Question q = null;

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                q = new Question();
                q.setId(rs.getInt("id"));
                q.setQuizId(rs.getInt("quiz_id"));
                q.setQuestionText(rs.getString("question"));
                q.setOptionA(rs.getString("option_a"));
                q.setOptionB(rs.getString("option_b"));
                q.setOptionC(rs.getString("option_c"));
                q.setOptionD(rs.getString("option_d"));
                q.setCorrect(rs.getString("correct"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return q;
    }

    // ========== UPDATE QUESTION ==========
    public boolean updateQuestion(int id, Scanner sc) {

        Question q = getQuestionById(id);
        if (q == null) {
            System.out.println("Question not found!");
            return false;
        }

        System.out.println("\n--- Current Values ---");
        System.out.println("Question: " + q.getQuestionText());
        System.out.println("A: " + q.getOptionA());
        System.out.println("B: " + q.getOptionB());
        System.out.println("C: " + q.getOptionC());
        System.out.println("D: " + q.getOptionD());
        System.out.println("Correct: " + q.getCorrect());

        System.out.print("\nNew Question (press Enter to skip): ");
        String newQ = sc.nextLine();
        if (!newQ.trim().isEmpty())
            q.setQuestionText(newQ);

        System.out.print("New A (skip = Enter): ");
        String newA = sc.nextLine();
        if (!newA.trim().isEmpty())
            q.setOptionA(newA);

        System.out.print("New B: ");
        String newB = sc.nextLine();
        if (!newB.trim().isEmpty())
            q.setOptionB(newB);

        System.out.print("New C: ");
        String newC = sc.nextLine();
        if (!newC.trim().isEmpty())
            q.setOptionC(newC);

        System.out.print("New D: ");
        String newD = sc.nextLine();
        if (!newD.trim().isEmpty())
            q.setOptionD(newD);

        System.out.print("New Correct Option (A/B/C/D): ");
        String newCorrect = sc.nextLine();
        if (!newCorrect.trim().isEmpty())
            q.setCorrect(newCorrect);

        String sql = "UPDATE questions SET question=?, option_a=?, option_b=?, option_c=?, option_d=?, correct=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, q.getQuestionText());
            ps.setString(2, q.getOptionA());
            ps.setString(3, q.getOptionB());
            ps.setString(4, q.getOptionC());
            ps.setString(5, q.getOptionD());
            ps.setString(6, q.getCorrect());
            ps.setInt(7, id);

            boolean updated = ps.executeUpdate() > 0;

            if (updated)
                System.out.println("Question updated successfully!");
            else
                System.out.println("Update failed!");

            return updated;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ========== DELETE QUESTION ==========
    public boolean deleteQuestion(int id) {
        String sql = "DELETE FROM questions WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            boolean deleted = ps.executeUpdate() > 0;

            if (deleted)
                System.out.println("Question deleted successfully!");
            else
                System.out.println("Question ID not found!");

            return deleted;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}

package app;

import dao.QuizDAO;
import dao.QuestionDAO;
import model.Quiz;
import model.Question;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuizDAO quizDAO = new QuizDAO();
        QuestionDAO questionDAO = new QuestionDAO();

        System.out.println("====== LOGIN ======");
        System.out.println("1. Admin");
        System.out.println("2. User");
        System.out.print("Enter choice: ");
        int role = sc.nextInt();
        sc.nextLine();

        if (role == 1) {
            adminMenu(sc, quizDAO, questionDAO);
        } else {
            userMenu(sc, quizDAO, questionDAO);
        }
    }

    // ==================== ADMIN MENU ====================
    private static void adminMenu(Scanner sc, QuizDAO quizDAO, QuestionDAO questionDAO) {
        while (true) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Add Quiz");
            System.out.println("2. View All Quizzes");
            System.out.println("3. Update Quiz");
            System.out.println("4. Delete Quiz");
            System.out.println("5. Add Question to Quiz");
            System.out.println("6. View Questions of Quiz");
            System.out.println("7. Update Question");
            System.out.println("8. Delete Question");
            System.out.println("9. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Quiz Title: ");
                    String title = sc.nextLine();
                    Quiz quiz = new Quiz(title);
                    if (quizDAO.addQuiz(quiz))
                        System.out.println("Quiz Added Successfully!");
                    break;

                case 2:
                    List<Quiz> quizzes = quizDAO.getAllQuizzes();
                    quizzes.forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter Quiz ID to update: ");
                    int qid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new title: ");
                    String newTitle = sc.nextLine();
                    quizDAO.updateQuiz(qid, newTitle);
                    break;

                case 4:
                    System.out.print("Enter Quiz ID to delete: ");
                    quizDAO.deleteQuiz(sc.nextInt());
                    break;

                case 5:
                    System.out.print("Enter Quiz ID: ");
                    int quizId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Question: ");
                    String qText = sc.nextLine();

                    System.out.print("Option A: ");
                    String A = sc.nextLine();

                    System.out.print("Option B: ");
                    String B = sc.nextLine();

                    System.out.print("Option C: ");
                    String C = sc.nextLine();

                    System.out.print("Option D: ");
                    String D = sc.nextLine();

                    System.out.print("Correct Option (A/B/C/D): ");
                    String correct = sc.nextLine();

                    Question ques = new Question(quizId, qText, A, B, C, D, correct);
                    questionDAO.addQuestion(ques);
                    break;

                case 6:
                    System.out.print("Enter Quiz ID: ");
                    List<Question> qList = questionDAO.getQuestionsByQuiz(sc.nextInt());
                    qList.forEach(q -> {
                        System.out.println(q.getId() + ". " + q.getQuestionText());
                    });
                    break;

                case 7:
                    System.out.print("Enter Question ID: ");
                    int updId = sc.nextInt();
                    sc.nextLine();
                    questionDAO.updateQuestion(updId, sc);
                    break;

                case 8:
                    System.out.print("Enter Question ID to delete: ");
                    questionDAO.deleteQuestion(sc.nextInt());
                    break;

                case 9:
                    return;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
    }

    // ==================== USER MENU ====================
    private static void userMenu(Scanner sc, QuizDAO quizDAO, QuestionDAO questionDAO) {
        while (true) {
            System.out.println("\n===== USER MENU =====");
            System.out.println("1. View All Quizzes");
            System.out.println("2. Take Quiz");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    List<Quiz> quizzes = quizDAO.getAllQuizzes();
                    quizzes.forEach(System.out::println);
                    break;

                case 2:
                    System.out.print("Enter Quiz ID: ");
                    int quizId = sc.nextInt();
                    List<Question> questions = questionDAO.getQuestionsByQuiz(quizId);
                    int score = 0;
                    sc.nextLine();

                    for (Question q : questions) {
                        System.out.println("\n" + q.getQuestionText());
                        System.out.println("A. " + q.getOptionA());
                        System.out.println("B. " + q.getOptionB());
                        System.out.println("C. " + q.getOptionC());
                        System.out.println("D. " + q.getOptionD());

                        System.out.print("Your Answer: ");
                        String ans = sc.nextLine();

                        if (ans.equalsIgnoreCase(q.getCorrect())) {
                            score++;
                        }
                    }
                    System.out.println("Your score: " + score + "/" + questions.size());
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
    }
}

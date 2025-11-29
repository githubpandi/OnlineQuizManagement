package model;

public class Quiz {

    private int id;
    private String title;
    private static int totalQuestions;

    public Quiz() {
    }

    public Quiz(int id, String title, int totalQuestions) {
        this.id = id;
        this.title = title;
        this.totalQuestions = totalQuestions;
    }

    public Quiz(String title) {
        this.title = title;
    }

    // GETTERS AND SETTERS
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    @Override
    public String toString() {
        return id + ": " + title;
    }
}

package com.quizapp.model;

public class Question {
    private int id;
    private int quizId;
    private String text;
    private String optionA, optionB, optionC, optionD;
    private char correctOption;
    private int marks;
    private Character selectedOption; // null until the user picks an answer

    public Question(int id, int quizId, String text, String a, String b, String c, String d,
                     char correct, int marks) {
        this.id = id;
        this.quizId = quizId;
        this.text = text;
        this.optionA = a;
        this.optionB = b;
        this.optionC = c;
        this.optionD = d;
        this.correctOption = correct;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getText() { return text; }
    public String getOptionA() { return optionA; }
    public String getOptionB() { return optionB; }
    public String getOptionC() { return optionC; }
    public String getOptionD() { return optionD; }
    public char getCorrectOption() { return correctOption; }
    public int getMarks() { return marks; }
    public Character getSelectedOption() { return selectedOption; }
    public void setSelectedOption(Character selectedOption) { this.selectedOption = selectedOption; }

    public boolean isCorrect() {
        return selectedOption != null && Character.toUpperCase(selectedOption) == correctOption;
    }
}

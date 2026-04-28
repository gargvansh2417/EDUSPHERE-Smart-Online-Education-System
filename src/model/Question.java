package model;

public class Question {
    public int id;
    public String question, o1, o2, o3, o4;
    public int correct;

    public Question(int id, String q, String o1, String o2, String o3, String o4, int correct) {
        this.id = id;
        this.question = q;
        this.o1 = o1;
        this.o2 = o2;
        this.o3 = o3;
        this.o4 = o4;
        this.correct = correct;
    }
}
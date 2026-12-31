package com.aryan.marksservice.entity;
import jakarta.persistence.*;
@Entity @Table(name = "marks")
public class Marks {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long marksId;
    private String studentName;
    private String subject;
    private int score;
    public Marks() { }
    public Long getMarksId() { return marksId; }
    public void setMarksId(Long marksId) { this.marksId = marksId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
}

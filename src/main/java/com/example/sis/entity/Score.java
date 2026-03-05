package com.example.sis.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "student_score_t")
public class Score {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer studentScoreId;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject;

    private Double score1;
    private Double score2;

    public Score() {
    }

    // ===== Calculate grade =====
    public String getGrade() {

        if(score1 == null || score2 == null){
            return "N/A";
        }

        double avg = score1 * 0.3 + score2 * 0.7;

        if(avg >= 8) return "A";
        if(avg >= 6) return "B";
        if(avg >= 4) return "D";
        return "F";
    }

    // ===== Getter & Setter =====

    public Integer getStudentScoreId() {
        return studentScoreId;
    }

    public void setStudentScoreId(Integer studentScoreId) {
        this.studentScoreId = studentScoreId;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public Double getScore1() {
        return score1;
    }

    public void setScore1(Double score1) {
        this.score1 = score1;
    }

    public Double getScore2() {
        return score2;
    }

    public void setScore2(Double score2) {
        this.score2 = score2;
    }
}
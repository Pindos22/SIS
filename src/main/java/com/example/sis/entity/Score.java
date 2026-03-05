package com.example.sis.entity;

import jakarta.persistence.*;

@Entity
@Table(name="student_score_t")
public class Score {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer studentScoreId;

    @ManyToOne
    @JoinColumn(name="student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name="subject_id")
    private Subject subject;

    private Double score1;
    private Double score2;

    public String getGrade(){

        double avg = score1*0.3 + score2*0.7;

        if(avg>=8) return "A";
        if(avg>=6) return "B";
        if(avg>=4) return "D";
        return "F";
    }

    public Double getScore1() { return score1; }
    public Double getScore2() { return score2; }

    public Student getStudent() { return student; }
    public Subject getSubject() { return subject; }
}
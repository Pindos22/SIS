package com.example.sis.entity;

import jakarta.persistence.*;

@Entity
@Table(name="subject_t")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer subjectId;

    private String subjectCode;

    private String subjectName;

    private Integer credit;

    public Integer getSubjectId() {
        return subjectId;
    }

    public String getSubjectName() {
        return subjectName;
    }
}
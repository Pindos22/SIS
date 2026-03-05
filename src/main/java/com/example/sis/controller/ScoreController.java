package com.example.sis.controller;

import com.example.sis.entity.Score;
import com.example.sis.entity.Student;
import com.example.sis.entity.Subject;
import com.example.sis.repository.ScoreRepository;
import com.example.sis.repository.StudentRepository;
import com.example.sis.repository.SubjectRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ScoreController {

    private final ScoreRepository scoreRepo;
    private final StudentRepository studentRepo;
    private final SubjectRepository subjectRepo;

    public ScoreController(
            ScoreRepository scoreRepo,
            StudentRepository studentRepo,
            SubjectRepository subjectRepo) {

        this.scoreRepo = scoreRepo;
        this.studentRepo = studentRepo;
        this.subjectRepo = subjectRepo;
    }

    @GetMapping("/addScore")
    public String form(Model model) {

        model.addAttribute("students", studentRepo.findAll());
        model.addAttribute("subjects", subjectRepo.findAll());

        return "addScore";
    }

    @PostMapping("/saveScore")
    public String save(
            @RequestParam Integer studentId,
            @RequestParam Integer subjectId,
            @RequestParam Double score1,
            @RequestParam Double score2) {

        Student student = studentRepo.findById(studentId).orElse(null);
        Subject subject = subjectRepo.findById(subjectId).orElse(null);

        Score score = new Score();
        score.setStudent(student);
        score.setSubject(subject);
        score.setScore1(score1);
        score.setScore2(score2);

        scoreRepo.save(score);

        return "redirect:/";
    }
}
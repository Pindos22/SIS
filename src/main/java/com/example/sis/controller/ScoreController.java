package com.example.sis.controller;

import org.springframework.ui.Model;
import com.example.sis.entity.Score;
import com.example.sis.repository.ScoreRepository;
import com.example.sis.repository.StudentRepository;
import com.example.sis.repository.SubjectRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ScoreController {

    private final ScoreRepository scoreRepo;
    private final StudentRepository studentRepo;
    private final SubjectRepository subjectRepo;

    public ScoreController(
            ScoreRepository scoreRepo,
            StudentRepository studentRepo,
            SubjectRepository subjectRepo){

        this.scoreRepo = scoreRepo;
        this.studentRepo = studentRepo;
        this.subjectRepo = subjectRepo;
    }

    @GetMapping("/addScore")
    public String form(Model model){

        model.addAttribute("students",studentRepo.findAll());
        model.addAttribute("subjects",subjectRepo.findAll());
        model.addAttribute("score",new Score());

        return "addScore";
    }

    @PostMapping("/saveScore")
    public String save(Score score){

        scoreRepo.save(score);

        return "redirect:/";
    }
}
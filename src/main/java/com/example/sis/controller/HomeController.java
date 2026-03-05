package com.example.sis.controller;

import com.example.sis.repository.ScoreRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ScoreRepository scoreRepo;

    public HomeController(ScoreRepository scoreRepo){
        this.scoreRepo = scoreRepo;
    }

    @GetMapping("/")
    public String home(Model model){

        model.addAttribute("scores",scoreRepo.findAll());

        return "index";
    }
}
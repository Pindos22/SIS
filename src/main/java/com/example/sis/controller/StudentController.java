package com.example.sis.controller;

import com.example.sis.entity.Student;
import com.example.sis.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    private final StudentRepository studentRepo;

    public StudentController(StudentRepository studentRepo){
        this.studentRepo = studentRepo;
    }

    @GetMapping("/addStudent")
    public String form(Model model){

        model.addAttribute("student",new Student());
        return "addStudent";
    }

    @PostMapping("/saveStudent")
    public String save(Student student){

        studentRepo.save(student);
        return "redirect:/";
    }
}
package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ViewController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("student", new Student());
        model.addAttribute("students",
                studentService.getAllStudents());

        return "index";
    }

    @PostMapping("/saveStudent")
    public String saveStudent(@ModelAttribute Student student) {

        studentService.createStudent(student);

        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);

        return "redirect:/";
    }
}
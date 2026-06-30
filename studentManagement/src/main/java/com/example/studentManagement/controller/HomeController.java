package com.example.studentManagement.controller;

import com.example.studentManagement.entity.student;
import com.example.studentManagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/addStudentForm")
    public String addStudentForm() {
        return "addStudent";
    }

    @PostMapping("/saveStudent")
    public String saveStudent(student s) {

        studentService.saveStudent(s);

        return "redirect:/";
    }

    @GetMapping("/viewStudents")
    public String viewStudents(Model model) {

        model.addAttribute("students", studentService.getAllStudents());

        return "viewStudents";
    }

    @GetMapping("/deleteStudent/{id}")
    public String deleteStudent(@PathVariable int id) {

        studentService.deleteStudent(id);

        return "redirect:/viewStudents";
    }

    @GetMapping("/editStudent/{id}")
    public String editStudent(@PathVariable int id, Model model) {

        model.addAttribute("student", studentService.getStudentById(id));

        return "editStudent";
    }

    @PostMapping("/updateStudent")
    public String updateStudent(student s) {

        studentService.updateStudent(s.getId(), s);

        return "redirect:/viewStudents";
    }

    @GetMapping("/searchStudent")
    public String searchStudent(@RequestParam("name") String name, Model model) {

        model.addAttribute("students", studentService.searchStudents(name));

        return "viewStudents";
    }
}
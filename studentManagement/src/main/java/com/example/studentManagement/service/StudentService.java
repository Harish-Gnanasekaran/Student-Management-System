package com.example.studentManagement.service;

import com.example.studentManagement.entity.student;
import com.example.studentManagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public student saveStudent(student s) {
        return studentRepository.save(s);
    }

    public List<student> getAllStudents() {
        return studentRepository.findAll();
    }

    public student getStudentById(int id) {
        return studentRepository.findById(id).orElse(null);
    }

    public student updateStudent(int id, student s) {
        student existingStudent = studentRepository.findById(id).orElse(null);

        if (existingStudent != null) {
            existingStudent.setName(s.getName());
            existingStudent.setDepartment(s.getDepartment());
            return studentRepository.save(existingStudent);
        }

        return null;
    }

    public void deleteStudent(int id) {
        studentRepository.deleteById(id);
    }

    public List<student> searchStudents(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }
}
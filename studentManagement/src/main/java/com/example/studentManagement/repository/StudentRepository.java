package com.example.studentManagement.repository;

import com.example.studentManagement.entity.student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<student, Integer> {

    List<student> findByNameContainingIgnoreCase(String name);

}
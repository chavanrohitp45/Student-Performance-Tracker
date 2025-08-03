package com.example.Student_tracker.repository;

import com.example.Student_tracker.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long>{
} 

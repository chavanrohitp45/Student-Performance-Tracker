package com.example.Student_tracker.service;

import com.example.Student_tracker.model.Student;
import com.example.Student_tracker.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository repo;

    public List<Student> getAll(){
        return repo.findAll();
    }

    public Student getById(Long id){
        return repo.findById(id).orElse(null);
    }

    public Student addStudent(Student s) {
        return repo.save(s);
    }

    public Student updateStudent(Long id, Student updated){
        Student existing = repo.findById(id).orElse(null);
        if(existing != null){
            existing.setName(updated.getName());
            existing.setMarks(updated.getMarks());
            existing.setGrade(updated.getGrade());
            return repo.save(existing);
        }
        return null;
    }

    public void deleteStudent(Long id){
        repo.deleteById(id);
    }
}

package com.lalita.student_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.lalita.student_management.entity.Student;
import com.lalita.student_management.repository.StudentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository repository;

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}
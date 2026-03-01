package com.lalita.student_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lalita.student_management.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
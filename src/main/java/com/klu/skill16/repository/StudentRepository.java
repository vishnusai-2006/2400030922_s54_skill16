package com.klu.skill16.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.skill16.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
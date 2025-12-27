package com.practice.restcrudjpaspringboot.repository;

import com.practice.restcrudjpaspringboot.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<Student, Long> {
    Student findByName(String name);
}

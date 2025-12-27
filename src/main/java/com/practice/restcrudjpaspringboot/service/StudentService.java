package com.practice.restcrudjpaspringboot.service;

import com.practice.restcrudjpaspringboot.entity.Student;

import java.util.List;

public interface StudentService {
    Student addStudent(Student student);

    List<Student> fetchAllStudents();
    Student fetchStudentById(Long id);
//    ---------Using Custom Finder Method...--------
    Student fetchStudentByName(String name);
//    ----------------------------------------------

    boolean updateStudentAllDetails(Long id, Student student);
    boolean updateStudentMarks(Long id, float marks);

    boolean deleteStudentById(Long id);
    boolean deleteStudentByName(String name);
}

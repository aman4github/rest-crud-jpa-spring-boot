package com.practice.restcrudjpaspringboot.service;

import com.practice.restcrudjpaspringboot.entity.Student;
import com.practice.restcrudjpaspringboot.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepo studentRepo;

    @Override
    public Student addStudent(Student student) {
        return studentRepo.save(student);
    }

    @Override
    public List<Student> fetchAllStudents() {
        return studentRepo.findAll();
    }

    @Override
    public Student fetchStudentById(Long id) {
        Optional<Student> optional = studentRepo.findById(id);

        if (optional.isPresent()) {
            return optional.get();
        } else {
            throw new RuntimeException("Student not founded with id : " + id);
        }
    }

    @Override
    public Student fetchStudentByName(String name) {
        Student student = studentRepo.findByName(name);

        if (student != null) {
            return student;
        } else {
            throw new RuntimeException("Student with name : " + name + " does not exists...");
        }
    }

    @Override
    public boolean updateStudentAllDetails(Long id, Student student) {
        Student studentData = fetchStudentById(id);

        if (studentData != null) {
            student.setId(id);
            studentRepo.save(student);
            return true;
        }

        return false;
    }

    @Override
    public boolean updateStudentMarks(Long id, float marks) {
        Student student = fetchStudentById(id);

        if (student != null) {
            student.setId(id);
            student.setMarks(marks);
            studentRepo.save(student);

            return true;
        }

        return false;
    }

    @Override
    public boolean deleteStudentById(Long id) {
        Student student = fetchStudentById(id);

        if (student != null)
        {
            student.setId(id);
            studentRepo.delete(student);
            return true;
        }

        return false;
    }

    @Override
    public boolean deleteStudentByName(String name) {
        Student student = fetchStudentByName(name);

        if (student != null) {
            student.setName(name);
            studentRepo.delete(student);

            return true;
        }

        return false;
    }

}

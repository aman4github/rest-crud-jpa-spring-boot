package com.practice.restcrudjpaspringboot.controller;

import com.practice.restcrudjpaspringboot.entity.Student;
import com.practice.restcrudjpaspringboot.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/studentController")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/welcome")
    public String welcomeMsg() {
        return "Welcome, Aman...";
    }

    @PostMapping("/addStudent")
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    @GetMapping("/fetchAllStudents")
    public List<Student> fetchAllStudents() {
        return studentService.fetchAllStudents();
    }

    @GetMapping("/fetchStudentById/{id}")
    public Student fetchStudentById(@PathVariable Long id) {
        return studentService.fetchStudentById(id);
    }

    @GetMapping("/fetchStudentByName")
    public Student fetchStudentByName(@RequestBody String name) {
        return studentService.fetchStudentByName(name);
    }

    @PutMapping("/updateStudentAllDetails/{id}")
    public ResponseEntity<String> updateStudentAllDetails(@PathVariable Long id, @RequestBody Student student) {
        boolean status = studentService.updateStudentAllDetails(id, student);

        if (status) {
            return ResponseEntity.ok().body("Student Updated with id : " + id + " Successfully...");
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/updateStudentMarks/{id}")
    public ResponseEntity<String> updateStudentMarks(@PathVariable Long id, @RequestBody Float marks) {
        boolean status = studentService.updateStudentMarks(id, marks);

        if (status) {
            return ResponseEntity.ok().body("Student's marks Updated with id : " + id + " Successfully...");
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/deleteStudentById/{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable Long id) {
        boolean status = studentService.deleteStudentById(id);

        if (status) {
            return ResponseEntity.ok("Student with id : " + id + " Deleted Successfully...");
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/deleteStudentByName")
    public ResponseEntity<String> deleteStudentByName(@RequestBody String name) {
        boolean status = studentService.deleteStudentByName(name);

        if (status) {
            return ResponseEntity.ok("Student with name : " + name + " deleted Successfully...");
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

}

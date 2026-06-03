package com.example.coursemanagmentsystem.controller;


import com.example.coursemanagmentsystem.entity.Student;
import com.example.coursemanagmentsystem.service.CourseService;
import com.example.coursemanagmentsystem.service.StudentService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


@RestController
@RequestMapping(value = "/students")
public class StudentController {

    private final StudentService studentService;
    private final CourseService courseService;

    public StudentController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
    return studentService.getStudentById(id);
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@RequestBody Student student, @PathVariable Long id) {

        return studentService.updateStudent(id, student);

    }

    @DeleteMapping("/{id}")

    public void deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);
    }

    @PostMapping ("/{studentId}/courses/{courseId}")
        public Student enrollStudentToCourse(@PathVariable Long studentId,@PathVariable Long courseId) {

        return studentService.enrollStudentToCourse(studentId, courseId);
    }

    @DeleteMapping ("/{studentId}/courses/{courseId}")

    public Student deleteStudentFromCourse(@PathVariable Long studentId, @PathVariable Long courseId) {

        return studentService.removeStudentFromCourse(studentId, courseId);
    }
}

package com.example.coursemanagmentsystem.controller;

import com.example.coursemanagmentsystem.entity.Course;
import com.example.coursemanagmentsystem.entity.Student;
import com.example.coursemanagmentsystem.service.CourseService;
import com.example.coursemanagmentsystem.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/{id}")

    public Course getCourseById(@PathVariable Long id) {

        return courseService.getCourseById(id);
    }

    @PostMapping
    public Course createCourse(@RequestBody Course course) {
        return courseService.createCourse(course);
    }

    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable Long id, @RequestBody Course course) {

        return courseService.updateCourse(id, course);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id) {

        courseService.deleteCourse(id);
    }

}

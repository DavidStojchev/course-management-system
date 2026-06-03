package com.example.coursemanagmentsystem.service;

import com.example.coursemanagmentsystem.entity.Course;
import com.example.coursemanagmentsystem.entity.Student;
import com.example.coursemanagmentsystem.repository.CourseRepository;
import com.example.coursemanagmentsystem.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public List<Student> getAllStudents() {

        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student student) {

        Student existingStudent = studentRepository.findById(id).orElse(null);

        if (existingStudent == null) {
            return null;
        } else {
            existingStudent.setFirstName(student.getFirstName());
            existingStudent.setLastName(student.getLastName());
            existingStudent.setEmail(student.getEmail());

            return studentRepository.save(existingStudent);
        }

    }

    public void deleteStudent(Long id) {
    }

    public Student enrollStudentToCourse(Long studentId, Long courseId) {

        Student student = studentRepository.findById(studentId).orElse(null);
        Course course = courseRepository.findById(courseId).orElse(null);

        if (student == null || course == null) {
            return null;
        } else {
            student.getCourses().add(course);
           return studentRepository.save(student);
        }

    }

    public Student removeStudentFromCourse(Long studentId, Long courseId) {

        Student student = studentRepository.findById(studentId).orElse(null);
        Course course = courseRepository.findById(courseId).orElse(null);

        if (student == null || course == null) {

            return null;
        } else {

            student.getCourses().remove(course);
            return studentRepository.save(student);
        }
    }
}
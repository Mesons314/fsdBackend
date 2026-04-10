package com.example.CollegeStudent.controller;

import com.example.CollegeStudent.entity.Student;
import com.example.CollegeStudent.entity.User;
import com.example.CollegeStudent.service.StudentService;
import com.example.CollegeStudent.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*")
@Tag(name = "Student Management", description = "APIs for managing students")
public class StudentController {

    private static final Logger logger = LoggerFactory.getLogger(StudentController.class);

    @Autowired
    private StudentService studentService;

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userService.saveUser(user);
    }
    
    @Operation(summary = "Create a new student")
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        logger.info("Request to create student: {}", student.getFirstName());
        Student saved = studentService.saveStudent(student);
        logger.info("Student created with ID: {}", saved.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @Operation(summary = "Get all students")
    @GetMapping("/all")
    public ResponseEntity<?> getAllStudents() {
        logger.info("Request to fetch all students");
        try {
            List<Student> students = studentService.getAllStudents();
            logger.info("Number of students fetched: {}", students.size());
            return ResponseEntity.ok(students);
        } catch (Exception e) {
            logger.error("Error fetching students", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error fetching students.");
        }
    }

    @Operation(summary = "Get student by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Integer id) {
        logger.info("Request to get student by ID: {}", id);
        Student student = studentService.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    @Operation(summary = "Update student by ID")
    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Integer id, @RequestBody Student updatedStudent) {
        logger.info("Request to update student with ID: {}", id);
        Student student = studentService.updateStudent(id, updatedStudent);
        logger.info("Student updated with ID: {}", id);
        return ResponseEntity.ok(student);
    }

    @Operation(summary = "Patch student by ID")
    @PatchMapping("/patch/{id}")
    public ResponseEntity<Student> patchStudent(@PathVariable Integer id, @RequestBody Student patchStudent) {
        logger.info("Request to patch student with ID: {}", id);
        Student student = studentService.patchStudent(id, patchStudent);
        logger.info("Student patched with ID: {}", id);
        return ResponseEntity.ok(student);
    }

    @Operation(summary = "Delete student by ID")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Integer id) {
        logger.info("Request to delete student with ID: {}", id);
        studentService.deleteStudent(id);
        logger.info("Student deleted with ID: {}", id);
        return ResponseEntity.ok("Student deleted successfully with ID: " + id);
    }
}

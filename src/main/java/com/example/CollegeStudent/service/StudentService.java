package com.example.CollegeStudent.service;

import com.example.CollegeStudent.entity.Student;
import com.example.CollegeStudent.exceptions.StudentNotFoundException;
import com.example.CollegeStudent.exceptions.InvalidStudentDataException;
import com.example.CollegeStudent.repo.StudentRepo;
import io.swagger.v3.oas.annotations.Operation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

    @Autowired
    private StudentRepo studentRepository;

    @Operation(summary = "Save a new student")
    public Student saveStudent(Student student) {
        logger.debug("Validating student data for save");
        if (student.getFirstName() == null || student.getEmailId() == null) {
            logger.error("Failed to save student - missing required fields");
            throw new InvalidStudentDataException("First name and Email are required!");
        }
        Student saved = studentRepository.save(student);
        logger.info("Student saved with ID: {}", saved.getId());
        return saved;
    }

    @Operation(summary = "Retrieve all students")
    public List<Student> getAllStudents() {
        logger.debug("Fetching all students from repository");
        return studentRepository.findAll();
    }

    @Operation(summary = "Get student by ID")
    public Student getStudentById(Integer id) {
        logger.debug("Looking up student with ID: {}", id);
        return studentRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Student not found with ID: {}", id);
                    return new StudentNotFoundException("Student not found with id: " + id);
                });
    }

    @Operation(summary = "Update student with given ID")
    public Student updateStudent(Integer id, Student updatedStudent) {
        logger.debug("Updating student with ID: {}", id);
        return studentRepository.findById(id)
                .map(student -> {
                    student.setFirstName(updatedStudent.getFirstName());
                    student.setMiddleName(updatedStudent.getMiddleName());
                    student.setLastName(updatedStudent.getLastName());
                    student.setGender(updatedStudent.getGender());
                    student.setEmailId(updatedStudent.getEmailId());
                    student.setPhoneNo(updatedStudent.getPhoneNo());
                    student.setDob(updatedStudent.getDob());
                    student.setAge(updatedStudent.getAge());
                    student.setCourseId(updatedStudent.getCourseId());
                    student.setEnrollmentDate(updatedStudent.getEnrollmentDate());
                    student.setCourseName(updatedStudent.getCourseName());
                    Student saved = studentRepository.save(student);
                    logger.info("Student updated successfully with ID: {}", id);
                    return saved;
                })
                .orElseThrow(() -> {
                    logger.error("Cannot update. Student not found with ID: {}", id);
                    return new StudentNotFoundException("Cannot update. Student not found with id: " + id);
                });
    }

    @Operation(summary = "Patch student partially with given ID")
    public Student patchStudent(Integer id, Student patchStudent) {
        logger.debug("Patching student with ID: {}", id);
        return studentRepository.findById(id)
                .map(student -> {
                    if (patchStudent.getFirstName() != null) student.setFirstName(patchStudent.getFirstName());
                    if (patchStudent.getMiddleName() != null) student.setMiddleName(patchStudent.getMiddleName());
                    if (patchStudent.getLastName() != null) student.setLastName(patchStudent.getLastName());
                    if (patchStudent.getGender() != null) student.setGender(patchStudent.getGender());
                    if (patchStudent.getEmailId() != null) student.setEmailId(patchStudent.getEmailId());
                    if (patchStudent.getPhoneNo() != null) student.setPhoneNo(patchStudent.getPhoneNo());
                    if (patchStudent.getDob() != null) student.setDob(patchStudent.getDob());
                    if (patchStudent.getAge() != null) student.setAge(patchStudent.getAge());
                    if (patchStudent.getCourseId() != null) student.setCourseId(patchStudent.getCourseId());
                    if (patchStudent.getEnrollmentDate() != null) student.setEnrollmentDate(patchStudent.getEnrollmentDate());
                    if (patchStudent.getCourseName() != null) student.setCourseName(patchStudent.getCourseName());

                    if (student.getFirstName() == null || student.getEmailId() == null) {
                        logger.error("Patch failed - required fields cannot be null");
                        throw new InvalidStudentDataException("First name and Email cannot be updated to null!");
                    }
                    Student saved = studentRepository.save(student);
                    logger.info("Student patched successfully with ID: {}", id);
                    return saved;
                })
                .orElseThrow(() -> {
                    logger.error("Cannot patch. Student not found with ID: {}", id);
                    return new StudentNotFoundException("Cannot patch. Student not found with id: " + id);
                });
    }

    @Operation(summary = "Delete student with given ID")
    public void deleteStudent(Integer id) {
        logger.debug("Deleting student with ID: {}", id);
        if (!studentRepository.existsById(id)) {
            logger.error("Cannot delete. Student not found with ID: {}", id);
            throw new StudentNotFoundException("Cannot delete. Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
        logger.info("Student deleted with ID: {}", id);
    }
}

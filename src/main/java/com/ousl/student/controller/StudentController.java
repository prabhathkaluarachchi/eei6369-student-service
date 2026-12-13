package com.ousl.student.controller;

import com.ousl.student.model.Student;
import com.ousl.student.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Student createStudent(@RequestBody Map<String, String> payload) {
        Student student = new Student(
                payload.get("registrationNo"),
                payload.get("fullName"),
                payload.get("degreeProgram")
        );
        return repository.save(student);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Map<String, String> payload) {
        return repository.findById(id)
                .map(existingStudent -> {
                    if (payload.containsKey("registrationNo")) {
                        existingStudent.setRegistrationNo(payload.get("registrationNo"));
                    }
                    if (payload.containsKey("fullName")) {
                        existingStudent.setFullName(payload.get("fullName"));
                    }
                    if (payload.containsKey("degreeProgram")) {
                        existingStudent.setDegreeProgram(payload.get("degreeProgram"));
                    }
                    return ResponseEntity.ok(repository.save(existingStudent));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
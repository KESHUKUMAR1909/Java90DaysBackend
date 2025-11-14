package com.cfs.JPAP01.controller;

import com.cfs.JPAP01.Entity.Student;
import com.cfs.JPAP01.repo.StudentRepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentRepo studentRepo;

    public StudentController(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    @PostMapping("/create")
    public Student createStudent(@RequestBody Student student) {
        return studentRepo.save(student);
    }

    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
        Student s = studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        s.setName(student.getName());
        s.setEmail(student.getEmail());

        return studentRepo.save(s);
    }

    @PatchMapping
    public Student updateStudentName(@RequestParam Long id, @RequestParam String name) {
        Student s = studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        s.setName(name);

        return studentRepo.save(s);
    }
}

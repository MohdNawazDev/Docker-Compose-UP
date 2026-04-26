package org.web.nawaz.dockercompose.controller;

import org.springframework.web.bind.annotation.*;
import org.web.nawaz.dockercompose.Repository.StudentRepo;
import org.web.nawaz.dockercompose.entity.Student;

import java.util.List;

@RestController
@RequestMapping("/api/students/")
public class StudentController {

    public final StudentRepo studentRepo;

    public StudentController(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    @PostMapping("/save")
    public Student createStudent(@RequestBody Student student)
    {
        return studentRepo.save(student);
    }

    @GetMapping("/all-students")
    public List<Student> getAllStudents()
    {
        return studentRepo.findAll();
    }
}

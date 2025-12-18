package com.example.student_system.service;

import com.example.student_system.model.Student;
import com.example.student_system.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(int id) {
        return studentRepository.findById(id).orElse(null);
    }

    public String deleteStudent(int id) {
        studentRepository.deleteById(id);
        return "Student removed !! " + id;
    }

    public Student updateStudent(Student student) {
        // In a real app, you'd check if the ID exists first
        return studentRepository.save(student);
    }
}
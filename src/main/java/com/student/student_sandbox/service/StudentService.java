package com.student.student_sandbox.service;

import com.student.student_sandbox.dto.StudentRequest;
import com.student.student_sandbox.exception.StudentNotFoundException;
import com.student.student_sandbox.model.Student;
import com.student.student_sandbox.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public Student addStudent(StudentRequest request) {
        Student s = new Student(request.getName(), request.getMarks());
        return repository.save(s);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public List<Student> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    public void deleteStudent(int id) {
        getStudentById(id);
        repository.deleteById(id);
    }

    public Student updateMarks(int id, int newMarks) {
        if (newMarks < 0 || newMarks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }
        Student s = getStudentById(id);
        s.setMarks(newMarks);
        return repository.save(s);
    }
}

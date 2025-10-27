package com.almousleck.studentservice;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentService {

    private final StudentRepository studentRepository;

    public void save(Student student) {
        log.info("Saving student: {}", student);
        studentRepository.save(student);
    }

    public List<Student> findAll() {
        log.info("Fetching all students");
        return studentRepository.findAll();
    }
}

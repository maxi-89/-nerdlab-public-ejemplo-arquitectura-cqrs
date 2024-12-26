package com.nerdlab.cqrs.query.service;

import com.nerdlab.cqrs.query.model.Student;
import com.nerdlab.cqrs.query.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class QueryService {

    private final StudentRepository studentRepository;

    public Student getStudentById(String id) {
        return studentRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}

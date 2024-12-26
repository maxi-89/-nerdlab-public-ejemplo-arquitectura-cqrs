package com.nerdlab.cqrs.query.controller;

import com.nerdlab.cqrs.query.model.Student;
import com.nerdlab.cqrs.query.service.QueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class QueryController {
    private final QueryService queryService;

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable("id") String id) {
        return queryService.getStudentById(id);
    }
}

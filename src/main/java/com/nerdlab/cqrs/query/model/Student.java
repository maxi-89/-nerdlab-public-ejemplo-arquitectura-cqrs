package com.nerdlab.cqrs.query.model;

import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document("students")
@Data
public class Student {
    @Id
    private String id;
    private String fullName;
    private List<Grade> gradeList;
}

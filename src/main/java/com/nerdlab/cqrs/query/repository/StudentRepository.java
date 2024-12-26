package com.nerdlab.cqrs.query.repository;

import com.nerdlab.cqrs.query.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StudentRepository extends MongoRepository<Student, String> {
}

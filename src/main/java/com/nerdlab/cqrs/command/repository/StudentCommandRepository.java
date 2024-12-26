package com.nerdlab.cqrs.command.repository;

import com.nerdlab.cqrs.command.model.StudentCommand;
import com.nerdlab.cqrs.query.model.Student;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface StudentCommandRepository extends CrudRepository<StudentCommand, String> {
    List<StudentCommand> findAllByLastModifiedDateAfter(Date lastSyncDate);
}

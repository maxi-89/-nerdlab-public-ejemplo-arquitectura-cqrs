package com.nerdlab.cqrs.command.repository;

import com.nerdlab.cqrs.command.model.SubjectCommand;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface SubjectCommandRepository extends CrudRepository<SubjectCommand, String> {
    List<SubjectCommand> findAllByLastModifiedDateAfter(Date lastSyncDate);
}

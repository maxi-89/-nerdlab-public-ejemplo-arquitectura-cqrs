package com.nerdlab.cqrs.command.repository;

import com.nerdlab.cqrs.command.model.GradeCommand;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface GradeCommandRepository extends CrudRepository<GradeCommand, Long> {
    List<GradeCommand> findAllByLastModifiedDateAfter(Date lastSyncDate);
}

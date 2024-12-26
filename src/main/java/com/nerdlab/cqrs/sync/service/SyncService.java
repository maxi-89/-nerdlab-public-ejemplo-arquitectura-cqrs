package com.nerdlab.cqrs.sync.service;

import com.nerdlab.cqrs.command.model.GradeCommand;
import com.nerdlab.cqrs.command.model.StudentCommand;
import com.nerdlab.cqrs.command.model.SubjectCommand;
import com.nerdlab.cqrs.command.repository.GradeCommandRepository;
import com.nerdlab.cqrs.command.repository.StudentCommandRepository;
import com.nerdlab.cqrs.command.repository.SubjectCommandRepository;
import com.nerdlab.cqrs.command.service.CommandService;
import com.nerdlab.cqrs.query.model.Grade;
import com.nerdlab.cqrs.query.model.Student;
import com.nerdlab.cqrs.query.model.Subject;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SyncService {
    Date lastSyncDate = new Date();

    private final StudentCommandRepository studentCommandRepository;
    private final GradeCommandRepository gradeCommandRepository;
    private final SubjectCommandRepository subjectCommandRepository;
    private final MongoOperations mongoOperations;

    public void sync() {
        Date newSyncDate = new Date();
        updateStudents();
        updateSubjects();
        updateGrades();
        lastSyncDate = newSyncDate;
    }

    private void updateGrades() {
        List<GradeCommand> newGrades = gradeCommandRepository.findAllByLastModifiedDateAfter(lastSyncDate);

        for (GradeCommand gradeCommand : newGrades) {

            SubjectCommand subjectCommand = subjectCommandRepository.findById(String.valueOf(gradeCommand.getSubject().getId())).orElse(null);
            if (subjectCommand == null) {
                continue;
            }

            StudentCommand studentCommand = studentCommandRepository.findById(String.valueOf(gradeCommand.getStudent().getId())).orElse(null);
            if (studentCommand == null) {
                continue;
            }

            Grade grade = new Grade();
            grade.setId(gradeCommand.getId().toString());
            grade.setGrade(gradeCommand.getGrade());
            grade.setSubject(new Subject(subjectCommand.getId().toString(), subjectCommand.getName(), subjectCommand.getDescription()));

            Query query = new Query(Criteria.where("id").is(studentCommand.getId().toString()));
            Update update = new Update();
            update.addToSet("gradeList", grade);
            mongoOperations.findAndModify(query, update, FindAndModifyOptions.options().returnNew(true).upsert(true), Student.class);
        }
    }

    private void updateSubjects() {
        List<SubjectCommand> newSubjects = subjectCommandRepository.findAllByLastModifiedDateAfter(lastSyncDate);
        for (SubjectCommand subjectCommand : newSubjects) {
            Query query = new Query(Criteria.where("id").is(subjectCommand.getId().toString()));
            Update update = new Update();
            update.set("name", subjectCommand.getName());
            update.set("description", subjectCommand.getDescription());
            mongoOperations.findAndModify(query, update, FindAndModifyOptions.options().returnNew(true).upsert(true),
                    Subject.class);
        }
    }

    private void updateStudents() {
        List<StudentCommand> newStudents = studentCommandRepository.findAllByLastModifiedDateAfter(lastSyncDate);
        for (StudentCommand studentCommand : newStudents) {
            Query query = new Query(Criteria.where("id").is(studentCommand.getId().toString()));
            Update update = new Update();
            update.set("fullName", studentCommand.getFullName());
            mongoOperations.findAndModify(query, update, FindAndModifyOptions.options().returnNew(true).upsert(true),
                    Student.class);
        }
    }


}

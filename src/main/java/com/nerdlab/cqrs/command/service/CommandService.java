package com.nerdlab.cqrs.command.service;

import com.nerdlab.cqrs.command.model.GradeCommand;
import com.nerdlab.cqrs.command.model.StudentCommand;
import com.nerdlab.cqrs.command.model.SubjectCommand;
import com.nerdlab.cqrs.command.repository.GradeCommandRepository;
import com.nerdlab.cqrs.command.repository.StudentCommandRepository;
import com.nerdlab.cqrs.command.repository.SubjectCommandRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@RequiredArgsConstructor
public class CommandService {

    private final StudentCommandRepository studentCommandRepository;

    private final SubjectCommandRepository subjectCommandRepository;

    private final GradeCommandRepository gradeCommandRepository;

    public StudentCommand addStudentCommand(StudentCommand studentCommand) {
        studentCommand.setLastModifiedDate(new Date());
        return studentCommandRepository.save(studentCommand);
    }

    public SubjectCommand addSubjectCommand(SubjectCommand subjectCommand) {
       subjectCommand.setLastModifiedDate(new Date());
        return subjectCommandRepository.save(subjectCommand);
    }

    public GradeCommand addGradeCommand(Long studentId, Long subjectId,
                                         String grade) {

        StudentCommand studentCommand = new StudentCommand();
        studentCommand.setId(studentId);
        SubjectCommand subjectCommand = new SubjectCommand();
        subjectCommand.setId(subjectId);
        GradeCommand gradeCommand = new GradeCommand();
        gradeCommand.setGrade(grade);
        gradeCommand.setStudent(studentCommand);
        gradeCommand.setSubject(subjectCommand);
        gradeCommand.setLastModifiedDate(new Date());
        return gradeCommandRepository.save(gradeCommand);
    }
}

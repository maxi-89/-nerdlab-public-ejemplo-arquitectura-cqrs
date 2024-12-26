package com.nerdlab.cqrs.command.controller;

import com.nerdlab.cqrs.command.model.GradeCommand;
import com.nerdlab.cqrs.command.model.StudentCommand;
import com.nerdlab.cqrs.command.model.SubjectCommand;
import com.nerdlab.cqrs.command.service.CommandService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CommandController {
    private final CommandService commandService;

    @PostMapping("/subject")
    public SubjectCommand addSubject(@RequestBody SubjectCommand subject) {
       return  commandService.addSubjectCommand(subject);
    }

    @PostMapping("/student")
    public StudentCommand addStudent(@RequestBody StudentCommand student) {
        return commandService.addStudentCommand(student);
    }

    @PostMapping("/subject/{subject_id}/student/{student_id}/grade")
    public GradeCommand addGrade(@RequestBody GradeCommand grade,
                                 @PathVariable Long student_id, @PathVariable Long subject_id) {
        return commandService.addGradeCommand(student_id, subject_id, grade.getGrade());

    }


}

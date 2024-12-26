package com.nerdlab.cqrs.command.model;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@Table(name = "grades")
public class GradeCommand {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private StudentCommand student;

    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    private SubjectCommand subject;

    @Column(name = "grade", nullable = false)
    private String grade;

    private Date lastModifiedDate;
}

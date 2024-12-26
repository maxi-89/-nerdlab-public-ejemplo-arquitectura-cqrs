package com.nerdlab.cqrs.query.model;

import lombok.Data;

@Data
public class Grade {

    private String id;
    private String grade;
    private Subject subject;
}

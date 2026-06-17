package com.todo.todo.model;

import java.sql.Date;
import java.util.UUID;

import lombok.Data;

@Data

public class Task {
    private UUID id;
    private String name;
    private Boolean priorite;
    private Date dateCreation;
    private boolean done;


    public Task() {
    }

    public Task(UUID id, String name, Boolean priorite, Date dateCreation, boolean done) {
        this.id = id;
        this.name = name;
        this.priorite = priorite;
        this.dateCreation = dateCreation;
        this.done = done;
    }


}

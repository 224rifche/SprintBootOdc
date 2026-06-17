package com.todo.todo.dto;

import lombok.Data;

@Data

public class TaskRequest {
    private String name;
    private Boolean priorite;
    private boolean done;
    public TaskRequest() {
    }
    public TaskRequest(String name, Boolean priorite, boolean done) {
        this.name = name;
        this.priorite = priorite;
        this.done = done;
    }

}

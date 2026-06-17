package com.todo.todo.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.todo.todo.model.Task;

import lombok.Data;

@Data

@Repository
public class TaskRepository {
     private final List<Task> tache = new ArrayList<>();

     public Task add(Task request){
        var newTache = new Task(UUID.randomUUID(), request.getName(), request.getPriorite(), request.getDateCreation(), request.isDone());
        tache.add(newTache);
        return newTache;
     }

    public List<Task> findAll() {
        return tache;
    }

    public Optional<Task> findById(String id) {
        return tache.stream()
            .filter(task -> task.getId().toString().equals(id))
            .findFirst();
    }

    public Task update(String id, Task request) {
        Optional<Task> existing = findById(id);
        if (existing.isEmpty()) {
            return null;
        }
        int index = tache.indexOf(existing.get());
        tache.set(index, request);
        return request;
    }

    public Task partialUpdate(String id, Task request) {
        Optional<Task> existing = findById(id);
        if (existing.isEmpty()) {
            return null;
        }
        Task task = existing.get();
        if (request.getName() != null) {
            task.setName(request.getName());
        }
        if (request.getPriorite() != null) {
            task.setPriorite(request.getPriorite());
        }
        if (request.getDateCreation() != null) {
            task.setDateCreation(request.getDateCreation());
        }
        task.setDone(request.isDone());
        return task;
    }

    public void delete(String id) {
        findById(id).ifPresent(tache::remove);
    }
}
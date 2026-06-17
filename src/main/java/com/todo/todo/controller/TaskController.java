package com.todo.todo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.todo.todo.model.Task;
import com.todo.todo.repository.TaskRepository;

import lombok.Data;

@Data
@RestController
@RequestMapping("/task")
public class TaskController {

    private final TaskRepository taskRepository;

    // ✅ POST - Créer une tâche
    @PostMapping
    public ResponseEntity<Task> create(@RequestBody Task request) {
        Task created = taskRepository.add(request);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // ✅ GET ALL - Récupérer toutes les tâches
    @GetMapping
    public ResponseEntity<List<Task>> getAll() {
        return new ResponseEntity<>(taskRepository.findAll(), HttpStatus.OK);
    }

    // ✅ GET BY ID - Récupérer une tâche par son ID
    @GetMapping("/{id}")
    public ResponseEntity<Task> getById(@PathVariable String id) {
        Optional<Task> task = taskRepository.findById(id);
        return task
            .map(t -> new ResponseEntity<>(t, HttpStatus.OK))
            .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // ✅ PUT - Remplacer complètement une tâche
    @PutMapping("/{id}")
    public ResponseEntity<Task> update(@PathVariable String id, @RequestBody Task request) {
        Optional<Task> existing = taskRepository.findById(id);
        if (existing.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        request.setId(UUID.fromString(id)); // on garde le même ID
        Task updated = taskRepository.update(id, request);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // ✅ PATCH - Modifier partiellement une tâche
    @PatchMapping("/{id}")
    public ResponseEntity<Task> patch(@PathVariable String id, @RequestBody Task request) {
        Optional<Task> existing = taskRepository.findById(id);
        if (existing.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Task patched = taskRepository.partialUpdate(id, request);
        return new ResponseEntity<>(patched, HttpStatus.OK);
    }

    // ✅ DELETE - Supprimer une tâche
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        Optional<Task> existing = taskRepository.findById(id);
        if (existing.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        taskRepository.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
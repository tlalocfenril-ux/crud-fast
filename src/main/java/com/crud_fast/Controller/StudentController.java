package com.crud_fast.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.crud_fast.entity.Student;
import com.crud_fast.service.Studentservice;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final Studentservice service;

    public StudentController(Studentservice service) {
        this.service = service;
    }

    // GET: CONSULTAR TODOS
    @GetMapping
    public ResponseEntity<List<Student>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // GET: CONSULTAR POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> findById(@PathVariable Long id) {

        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST: CREAR ESTUDIANTE
    @PostMapping
    public ResponseEntity<Student> save(@RequestBody Student student) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.save(student));
    }

    // PUT: ACTUALIZAR ESTUDIANTE
    @PutMapping("/{id}")
    public ResponseEntity<Student> update(
            @PathVariable Long id,
            @RequestBody Student student) {

        return service.update(id, student)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE: ELIMINAR ESTUDIANTE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        if (service.delete(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
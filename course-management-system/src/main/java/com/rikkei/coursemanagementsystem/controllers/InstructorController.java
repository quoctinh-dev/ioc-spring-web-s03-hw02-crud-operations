package com.rikkei.coursemanagementsystem.controllers;

import com.rikkei.coursemanagementsystem.models.Instructor;
import com.rikkei.coursemanagementsystem.services.InstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
@RequiredArgsConstructor
public class InstructorController {

    private final InstructorService instructorService;

    @GetMapping
    public ResponseEntity<List<Instructor>> getAllInstructors() {

        return ResponseEntity.ok(
                instructorService.getAllInstructors()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Instructor> getInstructorById(
            @PathVariable Long id
    ) {

        Instructor instructor = instructorService.getInstructorById(id);

        if (instructor == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(instructor);
    }

    @PostMapping
    public ResponseEntity<Instructor> createInstructor(
            @RequestBody Instructor instructor
    ) {

        Instructor createdInstructor =
                instructorService.createInstructor(instructor);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdInstructor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Instructor> updateInstructor(
            @PathVariable Long id,
            @RequestBody Instructor instructor
    ) {

        Instructor updatedInstructor =
                instructorService.updateInstructor(id, instructor);

        if (updatedInstructor == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedInstructor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructor(
            @PathVariable Long id
    ) {

        Instructor deletedInstructor =
                instructorService.deleteInstructorById(id);

        if (deletedInstructor == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

}
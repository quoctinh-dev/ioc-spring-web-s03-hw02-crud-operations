package com.rikkei.coursemanagementsystem.repositories;

import com.rikkei.coursemanagementsystem.models.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class InstructorRepository {

    private final List<Instructor> instructors = new ArrayList<>(
            List.of(
                    new Instructor(1L, "Tỏa", "toa@gmail.com"),
                    new Instructor(2L, "Bé Sâu", "besau@gmail.com")
            )
    );

    public List<Instructor> findAll() {
        return new ArrayList<>(instructors);
    }

    public Optional<Instructor> findById(Long id) {
        return instructors.stream()
                .filter(instructor -> Objects.equals(instructor.getId(), id))
                .findFirst();
    }

    public Instructor create(Instructor instructor) {

        instructor.setId((long) (instructors.size() + 1));

        instructors.add(instructor);

        return instructor;
    }

    public Instructor update(Long id, Instructor updatedInstructor) {

        Optional<Instructor> optionalInstructor = findById(id);

        if (optionalInstructor.isEmpty()) {
            return null;
        }

        Instructor instructor = optionalInstructor.get();

        instructor.setName(updatedInstructor.getName());
        instructor.setEmail(updatedInstructor.getEmail());

        return instructor;
    }

    public Instructor deleteById(Long id) {

        Optional<Instructor> optionalInstructor = findById(id);

        if (optionalInstructor.isEmpty()) {
            return null;
        }

        Instructor instructor = optionalInstructor.get();

        instructors.remove(instructor);

        return instructor;
    }

}
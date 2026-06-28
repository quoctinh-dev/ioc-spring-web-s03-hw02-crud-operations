package com.rikkei.coursemanagementsystem.repositories;

import com.rikkei.coursemanagementsystem.models.Course;
import com.rikkei.coursemanagementsystem.models.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class EnrollmentRepository {

    private final CourseRepository courseRepository;

    private final List<Enrollment> enrollments = new ArrayList<>();

    public EnrollmentRepository(CourseRepository courseRepository) {

        this.courseRepository = courseRepository;

        Course course1 = courseRepository.findById(1L).orElse(null);
        Course course2 = courseRepository.findById(2L).orElse(null);

        enrollments.add(
                new Enrollment(
                        1L,
                        "Tịnh",
                        course1
                )
        );

        enrollments.add(
                new Enrollment(
                        2L,
                        "Bé Sâu",
                        course2
                )
        );
    }

    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollments);
    }

    public Optional<Enrollment> findById(Long id) {

        return enrollments.stream()
                .filter(enrollment ->
                        Objects.equals(enrollment.getId(), id))
                .findFirst();
    }

    public Enrollment create(Enrollment enrollment) {

        enrollment.setId((long) (enrollments.size() + 1));

        enrollments.add(enrollment);

        return enrollment;
    }

    public Enrollment update(Long id, Enrollment updatedEnrollment) {

        Optional<Enrollment> optionalEnrollment = findById(id);

        if (optionalEnrollment.isEmpty()) {
            return null;
        }

        Enrollment enrollment = optionalEnrollment.get();

        enrollment.setStudentName(updatedEnrollment.getStudentName());
        enrollment.setCourse(updatedEnrollment.getCourse());

        return enrollment;
    }

    public Enrollment deleteById(Long id) {

        Optional<Enrollment> optionalEnrollment = findById(id);

        if (optionalEnrollment.isEmpty()) {
            return null;
        }

        Enrollment enrollment = optionalEnrollment.get();

        enrollments.remove(enrollment);

        return enrollment;
    }

}
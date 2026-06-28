package com.rikkei.coursemanagementsystem.repositories;

import com.rikkei.coursemanagementsystem.enums.CourseStatus;
import com.rikkei.coursemanagementsystem.models.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

// (id, title, status, instructorId)
@Repository
public class CourseRepository {
    private final List<Course> courses = new ArrayList<>(
            List.of(
                    new Course(1L, "Lập trình JAVA", CourseStatus.ACTIVE, null),
                    new Course(2L, "Lập trình WEB", CourseStatus.ACTIVE, null)
            )
    );

    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    public Optional<Course> findById(Long id) {

        return courses.stream()
                .filter(course -> Objects.equals(course.getId(), id))
                .findFirst();
    }

    public Course create(Course course) {

        course.setId((long) (courses.size() + 1));

        courses.add(course);

        return course;
    }

    public Course update(Long id, Course updatedCourse) {

        Optional<Course> optionalCourse = findById(id);

        if (optionalCourse.isEmpty()) {
            return null;
        }

        Course course = optionalCourse.get();

        course.setTitle(updatedCourse.getTitle());
        course.setStatus(updatedCourse.getStatus());
        course.setInstructor(updatedCourse.getInstructor());

        return course;
    }

    public Course deleteById(Long id) {

        Optional<Course> optionalCourse = findById(id);

        if (optionalCourse.isEmpty()) {
            return null;
        }

        Course course = optionalCourse.get();

        courses.remove(course);

        return course;
    }

}

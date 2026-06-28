package com.rikkei.coursemanagementsystem.models;

import com.rikkei.coursemanagementsystem.enums.CourseStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter @Getter
@AllArgsConstructor
@NoArgsConstructor
// (id, title, status, instructorId)
public class Course {
    private Long id;
    private String title;
    private CourseStatus status;
    private Instructor instructor;
}

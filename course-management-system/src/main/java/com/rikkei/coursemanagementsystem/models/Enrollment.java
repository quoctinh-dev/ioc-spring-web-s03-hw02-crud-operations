package com.rikkei.coursemanagementsystem.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter @Getter
@AllArgsConstructor
@NoArgsConstructor
// (id, studentName, courseId)
public class Enrollment {
    private Long id;
    private String studentName;
    private Course course;
}

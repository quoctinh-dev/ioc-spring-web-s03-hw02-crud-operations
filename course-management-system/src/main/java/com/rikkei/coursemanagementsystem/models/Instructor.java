package com.rikkei.coursemanagementsystem.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
//(id, name, email)
public class Instructor {
    private Long id;
    private String name;
    private String email;
}

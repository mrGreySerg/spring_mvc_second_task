package ru.serg.spring_mvc_project.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Book {

    private Integer id;
    private String author;
    private String title;

}


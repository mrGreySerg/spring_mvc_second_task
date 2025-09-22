package ru.serg.spring_mvc_project.service;

import ru.serg.spring_mvc_project.model.Book;

import java.util.List;

public interface BookService {

    List<Book> getAllBooks();
    Book getBookById(Integer id);

}

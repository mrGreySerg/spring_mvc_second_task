package ru.serg.spring_mvc_project.dao;

import ru.serg.spring_mvc_project.model.Book;

import java.util.List;

public interface BookDao {
    List<Book> getAllBooks();
    Book getBookById(Integer id);
}

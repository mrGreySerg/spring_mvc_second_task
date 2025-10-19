package ru.serg.spring_mvc_project.dao;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import ru.serg.spring_mvc_project.exception.NotFoundException;
import ru.serg.spring_mvc_project.model.Book;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Repository
@RequiredArgsConstructor
public class BookDaoImpl implements BookDao {

    private final DataSource dataSource;

    private final static String SELECT_ALL_SQL =
            "SELECT * FROM books";
    private final static String SELECT_BY_ID_SQL =
            "SELECT * FROM books where id = ?";

    @Override
    public List<Book> getAllBooks() {

        List<Book> books = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet resultSet = stmt.executeQuery(SELECT_ALL_SQL)) {

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String author = resultSet.getString("author");
                String title = resultSet.getString("title");
                books.add(new Book(id, author, title));
            }

        } catch (SQLException e) {
            log.error("Error getting list of books: {}", e.getMessage(), e);
            throw new RuntimeException("Error getting list of books", e);
        }

        return books;
    }

    @Override
    public Book getBookById(Integer id) {

        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_BY_ID_SQL)) {

            pstmt.setInt(1, id);
            ResultSet resultSet = pstmt.executeQuery();

            if (resultSet.next()) {
                return new Book(
                        resultSet.getInt("id"),
                        resultSet.getString("author"),
                        resultSet.getString("title")
                );
            } else {
                log.warn("Book with id = {} not found", id);
                throw new NotFoundException("Book with id = " + id + " not found");
            }

        } catch (SQLException e) {
            log.error("Error getting book by id = {}: {}",
                    id, e.getMessage(), e);
            throw new RuntimeException("Error while searching for a book", e);
        }
    }

}

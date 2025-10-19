package ru.serg.spring_mvc_project.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import ru.serg.spring_mvc_project.model.Book;
import ru.serg.spring_mvc_project.service.BookService;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Slf4j
@Controller
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

//    @RequestMapping(path = "/books", method = RequestMethod.GET)
//    public String getAllBooks(Model model) {
//        List<Book> books = bookService.getAllBooks();
//        model.addAttribute("books", books);
//        return "all_books";
//    }
    @GetMapping(path = "/books")
    public String  getAllBooks(HttpServletRequest request) {
        log.info("Request to display all books");
        List<Book> books = bookService.getAllBooks();
        request.setAttribute("books", books);

        return "all_books";
    }

    @GetMapping(path = "/books/{id}")
    public String getBookById(
            @PathVariable(name = "id") int id, Model model
    ) {
        log.info("Request to display book by id = {}", id);
        Book book = bookService.getBookById(id);
        model.addAttribute("book", book);
        return "book_by_id";
    }

}

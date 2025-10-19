package ru.serg.spring_mvc_project.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public String handleCustomException(NotFoundException ex, Model model) {
        log.warn("Book not found: {}", ex.getMessage(), ex);
        model.addAttribute("message", "Книга не найдена!");
        return "error/404error";
    }
    
    @ExceptionHandler(RuntimeException.class)
    public String handleRuntimeException(RuntimeException e, Model model) {
        log.error("Unhandled error: {}", e.getMessage(), e);
        model.addAttribute("message",
                "Произошла непредвиденная ошибка");
        return "error/general_error";
    }
}

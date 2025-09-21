package com.ldev.feather_library_system.infra;

import com.ldev.feather_library_system.exceptions.search.BookSearchNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(BookSearchNotFoundException.class)
    private ResponseEntity<String> bookNotFoundHandler(BookSearchNotFoundException exception){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Book not found in system");
    }

}

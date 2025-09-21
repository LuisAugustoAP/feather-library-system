package com.ldev.feather_library_system.controllers;


import com.ldev.feather_library_system.entity.book.Book;
import com.ldev.feather_library_system.entity.book.BookResponseDTO;
import com.ldev.feather_library_system.repositories.BookRepository;
import com.ldev.feather_library_system.services.SearchService;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {


    BookRepository bookRepository;

    private SearchService searchService;

    public SearchController(BookRepository bookRepository, SearchService searchService){
        this.bookRepository = bookRepository;
        this.searchService = searchService;
    }

    @GetMapping
    public ResponseEntity<List<BookResponseDTO>> searchAllBooks(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="15") int size){
        List<BookResponseDTO> bookList = searchService.searchAllBooks(page, size);
        Sort sortWay = Sort.by("publishDate").descending().and(
                Sort.by("title")
        );
        return ResponseEntity.ok(bookList);
    }


    @PostMapping("")
    public ResponseEntity<BookResponseDTO> search(@RequestBody Book body){
        BookResponseDTO bookFound = searchService.searchBook(body);
        return ResponseEntity.ok(bookFound);
    }
}

package com.ldev.feather_library_system.services;

import com.ldev.feather_library_system.entity.book.Book;
import com.ldev.feather_library_system.entity.book.BookResponseDTO;
import com.ldev.feather_library_system.exceptions.search.BookSearchNotFoundException;
import com.ldev.feather_library_system.repositories.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SearchService {

    private BookRepository bookRepository;

    public SearchService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    public List<BookResponseDTO> searchAllBooks(int page, int size){
        Sort sortWay = Sort.by("publishDate").descending().and(
            Sort.by("title")
        );

        Pageable pageable = PageRequest.of(page, size, sortWay);

        Page<Book> booksPage = this.bookRepository.findAll(pageable);

        return booksPage.map(book-> new BookResponseDTO(
            book.getId(),
            book.getTitle(),
            book.getAuthorId(),
            book.getVolume(),
            book.getPublishDate(),
            book.getPublisher()
        )).toList();
    }

    public BookResponseDTO searchBook(Book bookFilters){
        Book foundBook = this.bookRepository.findByTitle(bookFilters.getTitle()).orElseThrow(BookSearchNotFoundException::new);

        return new BookResponseDTO(
                foundBook.getId(),
                foundBook.getTitle(),
                foundBook.getAuthorId(),
                foundBook.getVolume(),
                foundBook.getPublishDate(),
                foundBook.getPublisher()
        );
    }
}

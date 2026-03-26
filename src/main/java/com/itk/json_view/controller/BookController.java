package com.itk.json_view.controller;

import com.fasterxml.jackson.annotation.JsonView;
import com.itk.json_view.common.BookJsonViews;
import com.itk.json_view.common.UserJsonViews;
import com.itk.json_view.entity.Book;
import com.itk.json_view.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("api/v1/books")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/{id}")
    @JsonView(BookJsonViews.BookSummary.class)
    public Book getById(@PathVariable Long id) {
        return bookService.findById(id);
    }

    @GetMapping
    @JsonView(BookJsonViews.BookSummary.class)
    public ResponseEntity<Page<Book>> getAll(Pageable pageable) {
        return new ResponseEntity<>(bookService.getAll(pageable), HttpStatus.OK);
    }

    @PostMapping(consumes = {"application/json", "application/json;charset=UTF-8"})
    public ResponseEntity<String> create(@RequestBody @Valid Book book) {
        bookService.save(book);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> update(@RequestBody @Valid Book book) {
        bookService.update(book);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        bookService.delete(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}

package com.itk.json_view.service;

import com.itk.json_view.entity.Book;
import com.itk.json_view.exception.books.BookAlreadyExistsException;
import com.itk.json_view.exception.books.BookNotFoundException;
import com.itk.json_view.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    @Autowired
    public BookService(BookRepository BookRepository) {
        this.bookRepository = BookRepository;
    }

    public Page<Book> getAll(Pageable pageable) {
        return bookRepository.findAll(pageable);
    }

    public Book findById(Long id) {
        Optional<Book> book = bookRepository.findById(id);
        if (book.isEmpty()) {
            throw new BookNotFoundException();
        }
        return book.get();
    }

    public void save(Book book) {
        if (bookRepository.findByName(book.getName()).isPresent()) {
            throw new BookAlreadyExistsException();
        }
        bookRepository.save(book);
    }

    public void update(Book bookDTO) {

        Book book = bookRepository.findById(bookDTO.getId()).orElseThrow(BookNotFoundException::new);
        book.setName(bookDTO.getName());
        book.setAuthors(bookDTO.getAuthors());

        bookRepository.save(book);
    }

    public void delete(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new BookNotFoundException();
        }

        bookRepository.deleteById(id);
    }
}

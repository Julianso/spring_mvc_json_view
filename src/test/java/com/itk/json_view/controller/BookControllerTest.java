package com.itk.json_view.controller;

import com.itk.json_view.entity.Author;
import com.itk.json_view.entity.Book;
import com.itk.json_view.service.BookService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@ExtendWith(SpringExtension.class)
@WebMvcTest(BookController.class)
public class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookService bookService;

    @Test
    public void testGetBookById_OK() throws Exception {
        Author author = new Author(1L, "Paul", null);
        List<Author> authors = new ArrayList<>();
        authors.add(author);

        Book book = new Book(1L, "Amazing planet", authors);

        Mockito.when(bookService.findById(1L)).thenReturn(book);

        mockMvc.perform(get("/api/v1/books/{id}", 1L)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Amazing planet"))
                .andExpect(jsonPath("$.authors[0].name").value("Paul"));

        Mockito.verify(bookService, Mockito.times(1)).findById(1L);
    }

    @Test
    public void testGetAllBooks_OK() throws Exception {

        Page<Book> bookPage = new PageImpl<>(new ArrayList<>());

        Mockito.when(bookService.getAll(Mockito.any(Pageable.class))).thenReturn(bookPage);

        mockMvc.perform(get("/api/v1/books")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(status().isOk());

        Mockito.verify(bookService, Mockito.times(1)).getAll(Mockito.any(Pageable.class));
    }

    @Test
    public void testCreate_OK() throws Exception {

        Mockito.doNothing().when(bookService).save(Mockito.any(Book.class));

        String bookJson = "{ \"name\": \"Amazing planet\", \"authors\": [{ \"name\": \"Paul\" }] }";

        mockMvc.perform(post("/api/v1/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(bookJson))
                .andExpect(status().isOk());

        Mockito.verify(bookService, Mockito.times(1)).save(Mockito.any(Book.class));
    }

    @Test
    public void testUpdate_OK() throws Exception {

        Mockito.doNothing().when(bookService).update(Mockito.any(Book.class));

        String bookJson = "{ \"name\": \"Amazing planet\", \"authors\": [{ \"name\": \"Paul\" }] }";

        mockMvc.perform(put("/api/v1/books/{id}", 1L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(bookJson))
                .andExpect(status().isOk());

        Mockito.verify(bookService, Mockito.times(1)).update(Mockito.any(Book.class));
    }

    @Test
    public void testDelete_OK() throws Exception {

        Mockito.doNothing().when(bookService).delete(1L);

        mockMvc.perform(delete("/api/v1/books/{id}", 1L)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());

        Mockito.verify(bookService, Mockito.times(1)).delete(1L);
    }
}
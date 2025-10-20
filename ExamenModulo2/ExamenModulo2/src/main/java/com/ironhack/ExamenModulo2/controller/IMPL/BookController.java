package com.ironhack.ExamenModulo2.controller.IMPL;


import com.ironhack.ExamenModulo2.controller.INTER.BookControllerInter;
import com.ironhack.ExamenModulo2.model.Book;
import com.ironhack.ExamenModulo2.service.IMPL.BookServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController implements BookControllerInter {

    @Autowired
    private BookServiceImpl serBoo;

    @GetMapping
    @Override
    public List<Book> getAll() {
        return serBoo.getAllBook();
    }

    @PostMapping
    @Override
    public Book create(@RequestBody @Valid Book book) {
        return serBoo.createBook(book);
    }

    @DeleteMapping("/{id}")
    @Override
    public void delete(Long id) {

    }
}

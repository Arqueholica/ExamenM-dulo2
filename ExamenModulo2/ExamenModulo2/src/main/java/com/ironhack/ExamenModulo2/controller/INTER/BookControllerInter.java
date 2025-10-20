package com.ironhack.ExamenModulo2.controller.INTER;

import com.ironhack.ExamenModulo2.model.Book;

import java.util.List;

public interface BookControllerInter {
    List<Book> getAll();
    Book create(Book book);
    void delete(Long id);
}

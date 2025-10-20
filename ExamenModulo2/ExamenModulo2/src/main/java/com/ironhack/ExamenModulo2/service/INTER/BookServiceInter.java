package com.ironhack.ExamenModulo2.service.INTER;

import com.ironhack.ExamenModulo2.model.Book;

import java.util.List;

public interface BookServiceInter {
    List<Book> getAllBook();
    Book createBook(Book book);
    void deleteBook(Long id);
}

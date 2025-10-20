package com.ironhack.ExamenModulo2.service.IMPL;

import com.ironhack.ExamenModulo2.model.Book;
import com.ironhack.ExamenModulo2.repository.BookRepository;
import com.ironhack.ExamenModulo2.service.INTER.BookServiceInter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookServiceInter {

    @Autowired
    private BookRepository repoBook;

    @Override
    public List<Book> getAllBook() {
        return repoBook.findAll();
    }

    @Override
    public Book createBook(Book book) {
        return repoBook.save(book);
    }

    @Override
    public void deleteBook(Long id) {
        repoBook.deleteById(id);
    }
}

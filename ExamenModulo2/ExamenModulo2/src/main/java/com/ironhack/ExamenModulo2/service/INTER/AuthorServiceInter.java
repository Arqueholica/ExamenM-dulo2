package com.ironhack.ExamenModulo2.service.INTER;

import com.ironhack.ExamenModulo2.model.Author;

import java.util.List;

public interface AuthorServiceInter {
    List<Author> getAllAuthors();
    Author getAuthorById(Long id);
    Author createAuthor(Author author);
    Author updateAuthor(Long id, Author author);
    void deleteAuthor(Long id);
}

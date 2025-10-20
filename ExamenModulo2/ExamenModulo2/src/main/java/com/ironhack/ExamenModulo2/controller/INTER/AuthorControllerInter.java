package com.ironhack.ExamenModulo2.controller.INTER;

import com.ironhack.ExamenModulo2.model.Author;

import java.util.List;

public interface AuthorControllerInter {
List<Author> getAll();
Author getById(Long id);
Author create(Author author);
Author update(Long id, Author author);
void delete(Long id);


}

package com.ironhack.ExamenModulo2.controller.IMPL;

import com.ironhack.ExamenModulo2.controller.INTER.AuthorControllerInter;
import com.ironhack.ExamenModulo2.model.Author;
import com.ironhack.ExamenModulo2.service.IMPL.AuthorServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")

public class AuthorController implements AuthorControllerInter {

    @Autowired
    private AuthorServiceImpl serAut;

    @GetMapping
    @Override
    public List<Author> getAll() {
        return serAut.getAllAuthors();
    }

    @GetMapping("/{id}")
    @Override
    public Author getById(@PathVariable Long id) {
        return serAut.getAuthorById(id);
    }

    @PutMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Override
    public Author create(Author author) {
        return serAut.createAuthor(author);
    }

    @PutMapping("/{id}")
    @Override
    public Author update(@PathVariable Long id, @RequestBody @Valid Author author) {
        return serAut.updateAuthor(id, author);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Override
    public void delete(@PathVariable Long id) {
    serAut.deleteAuthor(id);
    }
}

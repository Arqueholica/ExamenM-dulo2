package com.ironhack.ExamenModulo2.service.IMPL;
import com.ironhack.ExamenModulo2.model.Author;
import com.ironhack.ExamenModulo2.repository.AuthorRepository;
import com.ironhack.ExamenModulo2.service.INTER.AuthorServiceInter;
import com.ironhack.ExamenModulo2.service.INTER.BookServiceInter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorServiceImpl implements AuthorServiceInter {

@Autowired
private AuthorRepository repoAut;

    @Override
    public List<Author> getAllAuthors() {
        return repoAut.findAll();
    }

    @Override
    public Author getAuthorById(Long id) {
        return repoAut.findById(id).orElseThrow();
    }

    @Override
    public Author createAuthor(Author author) {
        repoAut.save(author);
        return null;
    }

    @Override
    public Author updateAuthor(Long id, Author author) {
        Optional <Author> optionalAuthor =repoAut.findById(id);
        if(optionalAuthor.isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND);

        return repoAut.save(author);
    }

    @Override
    public void deleteAuthor(Long id) {
    repoAut.deleteById(id);
    }
}

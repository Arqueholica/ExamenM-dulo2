package com.ironhack.ExamenModulo2.repository;

import com.ironhack.ExamenModulo2.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends JpaRepository <Author, Long> {
}

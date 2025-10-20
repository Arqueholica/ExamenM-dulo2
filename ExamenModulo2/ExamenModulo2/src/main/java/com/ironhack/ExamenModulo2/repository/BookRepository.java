package com.ironhack.ExamenModulo2.repository;

import com.ironhack.ExamenModulo2.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository <Book, Long> {
}

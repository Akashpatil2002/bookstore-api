package com.bookstore.repository;

import com.bookstore.entities.Books;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepositiries extends JpaRepository<Books, Long> {
}

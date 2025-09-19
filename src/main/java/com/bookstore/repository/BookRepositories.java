package com.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookstore.entities.Books;

public interface BookRepositories extends JpaRepository<Books, Integer> {

}

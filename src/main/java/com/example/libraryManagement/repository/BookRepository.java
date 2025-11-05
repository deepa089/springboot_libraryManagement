package com.example.libraryManagement.repository;

import com.example.libraryManagement.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Integer> {
    Book findById(int id);
    List<Book> getAllBooks();
    List<Book> getAllBooksByAuthor(String author);
    List<Book> getAllBooksByPublication(String publication);
    List<Book> getAllBooksByGenre(String genre);
}

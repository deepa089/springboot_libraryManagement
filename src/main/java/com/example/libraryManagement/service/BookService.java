package com.example.libraryManagement.service;

import com.example.libraryManagement.model.Book;
import com.example.libraryManagement.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService{
    private BookRepository bookRepository;
    List<Book> books = new ArrayList<>();


    public Book createBook(Book book) {
        return bookRepository.save(book);
    }

    public Book getBookById(int id) {
        return bookRepository.findById(id);
    }

    public Book updateBook(int id, Book updated) {
        Book b = getBookById(id);
        b.setTitle(updated.getTitle());
        b.setAuthor(updated.getAuthor());
        b.setPublication(updated.getPublication());
        b.setPublicationYear(updated.getPublicationYear());
        b.setAvailableCopies(updated.getAvailableCopies());
        b.setGenre(updated.getGenre());
        return bookRepository.save(b);
    }
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }


    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public List<Book> getAllBooksByAuthor(String author) {
        return bookRepository.getAllBooksByAuthor(author);
    }

    public List<Book> getAllBooksByPublication(String publication) {
        return bookRepository.getAllBooksByPublication(publication);
    }

    public List<Book> getAllBooksByGenre(String genre) {
        return bookRepository.getAllBooksByGenre(genre);
    }

    public void deleteBookById(int id) {
        bookRepository.deleteById(id);
    }
}

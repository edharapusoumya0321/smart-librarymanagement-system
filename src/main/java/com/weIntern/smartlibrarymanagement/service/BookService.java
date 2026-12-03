package com.weIntern.smartlibrarymanagement.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.weIntern.smartlibrarymanagement.entity.Book;
import com.weIntern.smartlibrarymanagement.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public Optional<Book> getBookByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn);
    }

    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Book> searchByAuthor(String authorName) {
        return bookRepository.findByAuthor_NameContainingIgnoreCase(authorName);
    }

    public List<Book> searchByCategory(String categoryName) {
        return bookRepository.findByCategory_NameContainingIgnoreCase(categoryName);
    }

    public boolean isbnExists(String isbn) {
        return bookRepository.existsByIsbn(isbn);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
}

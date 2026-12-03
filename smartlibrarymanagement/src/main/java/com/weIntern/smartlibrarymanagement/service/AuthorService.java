package com.weIntern.smartlibrarymanagement.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.weIntern.smartlibrarymanagement.entity.Author;
import com.weIntern.smartlibrarymanagement.repository.AuthorRepository;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public Author saveAuthor(Author author) {
        return authorRepository.save(author);
    }

    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public Optional<Author> getAuthorById(Long id) {
        return authorRepository.findById(id);
    }

    public Optional<Author> getAuthorByName(String name) {
        return authorRepository.findByName(name);
    }

    public boolean authorExists(String name) {
        return authorRepository.existsByName(name);
    }

    public void deleteAuthor(Long id) {
        authorRepository.deleteById(id);
    }
}

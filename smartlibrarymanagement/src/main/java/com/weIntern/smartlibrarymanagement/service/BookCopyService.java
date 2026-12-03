package com.weIntern.smartlibrarymanagement.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.weIntern.smartlibrarymanagement.entity.BookCopy;
import com.weIntern.smartlibrarymanagement.entity.CopyStatus;
import com.weIntern.smartlibrarymanagement.repository.BookCopyRepository;

@Service
public class BookCopyService {

    private final BookCopyRepository bookCopyRepository;

    public BookCopyService(BookCopyRepository bookCopyRepository) {
        this.bookCopyRepository = bookCopyRepository;
    }

    public BookCopy saveBookCopy(BookCopy bookCopy) {
        return bookCopyRepository.save(bookCopy);
    }

    public List<BookCopy> getAllBookCopies() {
        return bookCopyRepository.findAll();
    }

    public Optional<BookCopy> getBookCopyById(Long id) {
        return bookCopyRepository.findById(id);
    }

    public Optional<BookCopy> getBookCopyByNumber(String copyNumber) {
        return bookCopyRepository.findByCopyNumber(copyNumber);
    }

    public List<BookCopy> getCopiesByBook(Long bookId) {
        return bookCopyRepository.findByBook_Id(bookId);
    }

    public List<BookCopy> getAvailableCopies(Long bookId) {
        return bookCopyRepository.findByBook_IdAndStatus(
                bookId, CopyStatus.AVAILABLE);
    }

    public boolean copyNumberExists(String copyNumber) {
        return bookCopyRepository.existsByCopyNumber(copyNumber);
    }

    public void deleteBookCopy(Long id) {
        bookCopyRepository.deleteById(id);
    }
}

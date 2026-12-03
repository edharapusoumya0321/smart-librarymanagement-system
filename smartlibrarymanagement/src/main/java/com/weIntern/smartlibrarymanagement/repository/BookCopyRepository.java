package com.weIntern.smartlibrarymanagement.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.weIntern.smartlibrarymanagement.entity.BookCopy;
import com.weIntern.smartlibrarymanagement.entity.CopyStatus;

public interface BookCopyRepository extends JpaRepository<BookCopy, Long> {

    Optional<BookCopy> findByCopyNumber(String copyNumber);

    List<BookCopy> findByBook_Id(Long bookId);

    List<BookCopy> findByStatus(CopyStatus status);

    List<BookCopy> findByBook_IdAndStatus(Long bookId, CopyStatus status);

    boolean existsByCopyNumber(String copyNumber);
}

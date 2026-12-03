package com.weIntern.smartlibrarymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.weIntern.smartlibrarymanagement.entity.Loan;

public interface LoanRepository extends JpaRepository<Loan, Long> {
}

package com.weIntern.smartlibrarymanagement.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Service;

import com.weIntern.smartlibrarymanagement.entity.Fine;
import com.weIntern.smartlibrarymanagement.entity.Loan;
import com.weIntern.smartlibrarymanagement.repository.FineRepository;
import com.weIntern.smartlibrarymanagement.repository.LoanRepository;

@Service
public class FineService {

    private final FineRepository fineRepository;
    private final LoanRepository loanRepository;

    public FineService(FineRepository fineRepository,
                       LoanRepository loanRepository) {
        this.fineRepository = fineRepository;
        this.loanRepository = loanRepository;
    }

    public Fine calculateFine(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        LocalDate endDate = loan.getReturnDate() != null
                ? loan.getReturnDate() : LocalDate.now();

        long overdueDays = ChronoUnit.DAYS.between(
                loan.getDueDate(), endDate);

        if (overdueDays <= 0) {
            throw new RuntimeException("No fine applicable");
        }

        Fine fine = new Fine();
        fine.setLoan(loan);
        fine.setAmount(overdueDays * 5.0);
        fine.setFineDate(LocalDate.now());
        fine.setStatus("UNPAID");

        return fineRepository.save(fine);
    }

    public List<Fine> getAllFines() {
        return fineRepository.findAll();
    }

    public void markAsPaid(Long id) {
        Fine fine = fineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fine not found"));

        fine.setStatus("PAID");
        fineRepository.save(fine);
    }
}

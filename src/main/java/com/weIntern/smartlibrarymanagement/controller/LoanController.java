package com.weIntern.smartlibrarymanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.weIntern.smartlibrarymanagement.entity.Loan;
import com.weIntern.smartlibrarymanagement.service.LoanService;
import com.weIntern.smartlibrarymanagement.service.BookService;
import com.weIntern.smartlibrarymanagement.service.MemberService;

@Controller
public class LoanController {

    private final LoanService loanService;
    private final BookService bookService;
    private final MemberService memberService;

    public LoanController(LoanService loanService,
                          BookService bookService,
                          MemberService memberService) {
        this.loanService = loanService;
        this.bookService = bookService;
        this.memberService = memberService;
    }

    @GetMapping("/loans")
    public String loans(Model model) {
        model.addAttribute("loan", new Loan());
        model.addAttribute("loans", loanService.getAllLoans());
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("members", memberService.getAllMembers());
        return "loans";
    }

    @PostMapping("/loans/issue")
    public String issueBook(@ModelAttribute Loan loan) {
        loanService.issueBook(loan);
        return "redirect:/loans";
    }

    @GetMapping("/loans/return/{id}")
    public String returnBook(@PathVariable Long id) {
        loanService.returnBook(id);
        return "redirect:/loans";
    }
}

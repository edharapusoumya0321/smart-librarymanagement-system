package com.weIntern.smartlibrarymanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.weIntern.smartlibrarymanagement.service.FineService;

@Controller
public class FineController {

    private final FineService fineService;

    public FineController(FineService fineService) {
        this.fineService = fineService;
    }

    @GetMapping("/fines")
    public String fines(Model model) {
        model.addAttribute("fines", fineService.getAllFines());
        return "fines";
    }

    @GetMapping("/fines/calculate/{loanId}")
    public String calculateFine(@PathVariable Long loanId) {
        fineService.calculateFine(loanId);
        return "redirect:/fines";
    }

    @GetMapping("/fines/pay/{id}")
    public String payFine(@PathVariable Long id) {
        fineService.markAsPaid(id);
        return "redirect:/fines";
    }
}

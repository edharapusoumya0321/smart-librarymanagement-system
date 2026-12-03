package com.weIntern.smartlibrarymanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.weIntern.smartlibrarymanagement.entity.Reservation;
import com.weIntern.smartlibrarymanagement.service.ReservationService;
import com.weIntern.smartlibrarymanagement.service.BookService;
import com.weIntern.smartlibrarymanagement.service.MemberService;

@Controller
public class ReservationController {

    private final ReservationService reservationService;
    private final BookService bookService;
    private final MemberService memberService;

    public ReservationController(ReservationService reservationService,
                                 BookService bookService,
                                 MemberService memberService) {
        this.reservationService = reservationService;
        this.bookService = bookService;
        this.memberService = memberService;
    }

    @GetMapping("/reservations")
    public String reservations(Model model) {
        model.addAttribute("reservation", new Reservation());
        model.addAttribute("reservations", reservationService.getAllReservations());
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("members", memberService.getAllMembers());
        return "reservations";
    }

    @PostMapping("/reservations/save")
    public String saveReservation(@ModelAttribute Reservation reservation) {
        reservationService.saveReservation(reservation);
        return "redirect:/reservations";
    }

    @GetMapping("/reservations/cancel/{id}")
    public String cancelReservation(@PathVariable Long id) {
        reservationService.cancelReservation(id);
        return "redirect:/reservations";
    }
}

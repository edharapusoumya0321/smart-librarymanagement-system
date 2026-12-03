package com.weIntern.smartlibrarymanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.weIntern.smartlibrarymanagement.entity.Member;
import com.weIntern.smartlibrarymanagement.service.MemberService;

@Controller
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping("/members")
    public String members(Model model) {
        model.addAttribute("member", new Member());
        model.addAttribute("members", memberService.getAllMembers());
        return "members";
    }

    @PostMapping("/members/save")
    public String saveMember(@ModelAttribute Member member,
                             RedirectAttributes redirectAttributes) {
        memberService.saveMember(member);
        redirectAttributes.addFlashAttribute("message", "Member added successfully!");
        return "redirect:/members";
    }

    @GetMapping("/members/delete/{id}")
    public String deleteMember(@PathVariable Long id) {
        memberService.deleteMember(id);
        return "redirect:/members";
    }
}

package com.weIntern.smartlibrarymanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.weIntern.smartlibrarymanagement.entity.Book;
import com.weIntern.smartlibrarymanagement.service.BookService;
import com.weIntern.smartlibrarymanagement.service.AuthorService;
import com.weIntern.smartlibrarymanagement.service.CategoryService;

@Controller
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;
    private final CategoryService categoryService;

    public BookController(BookService bookService,
                          AuthorService authorService,
                          CategoryService categoryService) {
        this.bookService = bookService;
        this.authorService = authorService;
        this.categoryService = categoryService;
    }

    @GetMapping("/books")
    public String books(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.getAllAuthors());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "books";
    }

    @PostMapping("/books/save")
    public String saveBook(@ModelAttribute Book book,
                           RedirectAttributes redirectAttributes) {
        bookService.saveBook(book);
        redirectAttributes.addFlashAttribute(
                "message", "Book added successfully!");
        return "redirect:/books";
    }
    

@GetMapping("/books/search")
public String searchBooks(
        @org.springframework.web.bind.annotation.RequestParam String title,
        Model model) {

    model.addAttribute("books", bookService.searchByTitle(title));
    model.addAttribute("book", new Book());
    model.addAttribute("authors", authorService.getAllAuthors());
    model.addAttribute("categories", categoryService.getAllCategories());

    return "books";
}

@GetMapping("/books/delete/{id}")
public String deleteBook(
        @org.springframework.web.bind.annotation.PathVariable Long id) {

    bookService.deleteBook(id);
    return "redirect:/books";
}

}

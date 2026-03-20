/****package com.cbit.springboot_mvc_miniproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cbit.springboot_mvc_miniproject.entity.Book;
import com.cbit.springboot_mvc_miniproject.model.BookCatalog;
import com.cbit.springboot_mvc_miniproject.service.IBookCatalogService;



public class BookCatalogController {

	@Autowired
	private IBookCatalogService iBookCatalogService;

	@GetMapping("/")
	public String homePage(Model model) {
		model.addAttribute("book", new BookCatalog());
		return "index";

	}

	@PostMapping("/addbook")
	public String addBook(@ModelAttribute("book") BookCatalog bc) {
		int i = iBookCatalogService.saveBook(bc);
		if (i > 0)
			return "success";
		else
			return "failure";
	}

	@GetMapping("/allbooks")
	public String allBooksList(Model model) {
		List<Book> bList = iBookCatalogService.getAllBooks();
		model.addAttribute("bookList", bList);
		return "bookslist";
	}

	@GetMapping("/delete")
	public String deleteBook(@RequestParam("id") Integer id) {
		int i = iBookCatalogService.deleteBookById(id);
		if (i > 0)
			return "redirect:/allbooks";
		else
			return "failure";

	}
}**/




package com.cbit.springboot_mvc_miniproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cbit.springboot_mvc_miniproject.entity.Book;
import com.cbit.springboot_mvc_miniproject.model.BookCatalog;
import com.cbit.springboot_mvc_miniproject.service.IBookCatalogService;

@Controller
public class BookCatalogController {

    @Autowired
    private IBookCatalogService iBookCatalogService;

    @GetMapping("/")
    public String homePage(Model model) {
        model.addAttribute("book", new BookCatalog());
        return "index";
    }  

    @PostMapping("/addbook")
    public String addBook(@ModelAttribute("book") BookCatalog bc) { 
        int i = iBookCatalogService.saveBook(bc);
        return (i > 0) ? "success" : "failure";
    }

    @GetMapping("/allbooks")
    public String allBooksList(Model model) {
        List<Book> bList = iBookCatalogService.getAllBooks();
        model.addAttribute("bookList", bList);
        return "bookslist";
    }

    @GetMapping("/delete")
    public String deleteBook(@RequestParam("id") Integer id) {
        int i = iBookCatalogService.deleteBookById(id);
        return (i > 0) ? "redirect:/allbooks" : "failure";
    }
    
    
//    @GetMapping("/editBook/{id}")
//    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
//
//        BookCatalog book = iBookCatalogService.getBookById(id);
//        model.addAttribute("book", book);
//
//        return "updatebook"; // opens update form
//    }
//
//    @PostMapping("/updateBook")
//    public String updateBook(@ModelAttribute("book") BookCatalog book) {
//
//        iBookCatalogService.saveBook(book);
//
//        return "redirect:/allbooks";
//    }
    
//    @GetMapping("/update")
//    public String bookById(@RequestParam("id") Integer id) { 
//    	Book b=iBookCatalogService.bookById(id);
//        //int i = iBookCatalogService.deleteBookById(id);
//        //return (i > 0) ? "redirect:/allbooks" : "failure";
//    }
//    
   
}

package com.bookapp.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bookapp.model.BookDto;
import com.bookapp.service.IBookService;

@RestController
@RequestMapping("/book-api/v1")
public class BookController {
	
	@Autowired // injecting
	private IBookService bookService;
	
//	http://localhost:8080/book-api/v1/books
	@PostMapping("/books")
	void addBook(@RequestBody BookDto bookDto) {
		bookService.addBook(bookDto);
	}
	
//	http://localhost:8080/book-api/v1/books
	@PutMapping("/books")
	void updateBook(@RequestBody BookDto bookDto) {
		bookService.updateBook(bookDto);
	}
	
//	http://localhost:8080/book-api/v1/books/bookId/1
	@DeleteMapping("/books/bookId/{bookId}")
	void deleteBook(@PathVariable int bookId) {
	   bookService.deleteBook(bookId);
	}
	
//	http://localhost:8080/book-api/v1/books
	@GetMapping("/books")
	List<BookDto> getAll(){
		return bookService.getAll();
		
	}
	
//	http://localhost:8080/book-api/v1/books/id?bookId=1	
	@GetMapping("/books/id")
	BookDto  getById(@RequestParam int bookId) {
		return bookService.getById(bookId);
		
		
	}

}

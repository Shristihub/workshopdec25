package com.bookapp.service;

import java.util.List;

import com.bookapp.model.BookDto;

public interface IBookService {
	
	//crud operation
	
	void addBook(BookDto bookDto);
	void updateBook(BookDto bookDto);
	void deleteBook(int bookId);
	
	// query the database
	List<BookDto> getAll();
	List<BookDto> getByAuthor(String author);
	BookDto  getById(int bookId);
	List<BookDto> getByLesserPrice(double price);
}

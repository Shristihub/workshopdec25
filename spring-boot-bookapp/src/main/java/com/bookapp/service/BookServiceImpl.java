package com.bookapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bookapp.model.Book;
import com.bookapp.util.BookDetails;

@Service
public class BookServiceImpl implements IBookService{
	
	private BookDetails bookDetails;
	// this is constructor based DI
	public BookServiceImpl(BookDetails bookDetails) {
		super();
		this.bookDetails = bookDetails;
	}

	@Override
	public List<Book> getAll() {
		List<Book> books = bookDetails.showBooks();
		return books;
	}

	@Override
	public List<Book> getByAuthor(String author) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Book getById(int bookId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Book> getByLesserPrice(double price) {
		// TODO Auto-generated method stub
		return null;
	}
	

}

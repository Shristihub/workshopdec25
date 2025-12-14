package com.bookapp.util;

import java.util.List;

import org.springframework.stereotype.Component;

import com.bookapp.model.Book;

@Component
public class BookDetails {

	public List<Book> showBooks(){
		return List.of(
				new Book("Java",1,"Kathy",290),
				new Book("Java",2,"Kathy",290));
		
	}
}

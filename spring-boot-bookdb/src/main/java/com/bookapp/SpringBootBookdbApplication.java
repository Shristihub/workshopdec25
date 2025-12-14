package com.bookapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.bookapp.model.BookDto;
import com.bookapp.service.IBookService;

@SpringBootApplication
public class SpringBootBookdbApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(SpringBootBookdbApplication.class, args);
	}
	
	@Autowired
	private IBookService bookService;

	@Override
	public void run(String... args) throws Exception {
		BookDto bookDto = new BookDto("Spring in Action",null,"John",890);
		//call the addBook method
		bookService.addBook(bookDto);
		bookDto = bookService.getById(1);
		System.out.println(bookDto);
		
		bookService.getAll().forEach(System.out::println);
		
		
		
		
	}

}














package com.bookapp.service;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookapp.model.Book;
import com.bookapp.model.BookDto;
import com.bookapp.repository.IBookRepository;

@Service
public class BookServiceImpl implements IBookService{
	
	@Autowired
	private IBookRepository bookRepository ;
	@Autowired
	private ModelMapper mapper;

	@Override
	public void addBook(BookDto bookDto) {
		// convert dto to entity
		Book book = mapper.map(bookDto, Book.class);
		//call the method of jparepository to save the book object
		
		// if there is no id, a new record witll be inserted
		// if there is an id, check if there is a record with this id
		    // if yes -> update the record
		   // if no -> insert a new record
		bookRepository.save(book);
	}

	@Override
	public void updateBook(BookDto bookDto) {
		// convert dto to entity
		Book book = mapper.map(bookDto, Book.class);
		//call the method of jparepository to save the book object
		// always pass id to get the record updated else it willcreate a new record
		bookRepository.save(book);
		
	}

	@Override
	public void deleteBook(int bookId) {
		bookRepository.deleteById(bookId);
		
	}

	@Override
	public List<BookDto> getAll() {
		List<Book> books =  bookRepository.findAll();
		// convert bookentities into bookdtos and return them 
		return books.stream()
		     .map(bookentity->mapper.map(bookentity, BookDto.class))
		     .toList();
		
	}

	@Override
	public List<BookDto> getByAuthor(String author) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BookDto getById(int bookId) {
		Optional<Book> optBook = bookRepository.findById(bookId);
		if(optBook.isPresent()) {
			// get the book object from the optional 
			Book book = optBook.get();
			// convert book into bookDto
			return mapper.map(book, BookDto.class);
		}
		return null;
	}

	@Override
	public List<BookDto> getByLesserPrice(double price) {
		// TODO Auto-generated method stub
		return null;
	}
	

	

}

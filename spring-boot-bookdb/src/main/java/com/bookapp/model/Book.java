package com.bookapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
//@Table(name="book_details")
@Entity //class name is the table name
public class Book {
	private String title;
	@Id  // primary key
	@GeneratedValue // autogenerate id - starts from 1
	private Integer bookId;
	private String author;
	@Column(name = "cost")
	private double price;
	
	

}

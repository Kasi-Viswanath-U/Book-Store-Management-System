 package com.cbit.springboot_mvc_miniproject.service;

import java.util.List;

import com.cbit.springboot_mvc_miniproject.entity.Book;
import com.cbit.springboot_mvc_miniproject.model.BookCatalog;

public interface IBookCatalogService {

	public int saveBook(BookCatalog bc);

	public List<Book> getAllBooks();

	public int deleteBookById(Integer id);

	//public int updateBookById(Integer id);
	
//	BookCatalog getBookById(Long id);
//
//    BookCatalog saveBook(BookCatalog book);
}

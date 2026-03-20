/***package com.cbit.springboot_mvc_miniproject.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cbit.springboot_mvc_miniproject.entity.Book;
import com.cbit.springboot_mvc_miniproject.model.BookCatalog;
import com.cbit.springboot_mvc_miniproject.repo.BookCatalogRepo;
import java.util.List;

@Service
public class BookCatalogServiceImpl implements IBookCatalogService {

	@Autowired
	private BookCatalogRepo bookCatalogRepo;

	@Override
	public int saveBook(BookCatalog bc) {
		Book b = new Book(bc.getId(), bc.getName(), bc.getPublisher(), bc.getAuthor(), bc.getIsbn(), bc.getQty());
		Book b1 = bookCatalogRepo.save(b);
		return b1.getId();
	}

	@Override
	public List<Book> getAllBooks() {
		return bookCatalogRepo.findAll();
	}

	@Override
	public int deleteBookById(Integer id) {
		Optional<Book> opt = bookCatalogRepo.findById(id);
		if (opt.isPresent()) {
			bookCatalogRepo.deleteById(id);
			return 1;
		} else {
			return 0;
		}
	}

}
***/




package com.cbit.springboot_mvc_miniproject.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cbit.springboot_mvc_miniproject.entity.Book;
import com.cbit.springboot_mvc_miniproject.model.BookCatalog;
import com.cbit.springboot_mvc_miniproject.repo.BookCatalogRepo;

@Service
public class BookCatalogServiceImpl implements IBookCatalogService {

    @Autowired
    private BookCatalogRepo bookCatalogRepo;

    @Override
    public int saveBook(BookCatalog bc) {

        Book book = new Book(
                bc.getName(),
                bc.getPublisher(),
                bc.getAuthor(),
                bc.getIsbn(),
                bc.getQty()
        );

        Book savedBook = bookCatalogRepo.save(book);
        return savedBook.getId();
    }

    @Override
    public List<Book> getAllBooks() {
        return bookCatalogRepo.findAll();
    }

    @Override
    public int deleteBookById(Integer id) {
        Optional<Book> opt = bookCatalogRepo.findById(id);
        if (opt.isPresent()) {
            bookCatalogRepo.deleteById(id);
            return 1;
        }
        return 0;
    }
    
    
}

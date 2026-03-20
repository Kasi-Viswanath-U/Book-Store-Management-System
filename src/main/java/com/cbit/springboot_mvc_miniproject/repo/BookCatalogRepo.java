package com.cbit.springboot_mvc_miniproject.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cbit.springboot_mvc_miniproject.entity.Book;

public interface BookCatalogRepo extends JpaRepository <Book,Integer>{
	
}

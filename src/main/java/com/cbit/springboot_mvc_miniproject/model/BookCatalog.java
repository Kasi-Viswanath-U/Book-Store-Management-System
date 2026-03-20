package com.cbit.springboot_mvc_miniproject.model;

public class BookCatalog {
	private Integer id;
	private String name;
	private String publisher;
	private String author;
	private String isbn;
	private Integer qty;
	public Integer getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getPublisher() {
		return publisher;
	}
	public String getAuthor() {
		return author;
	}
	public String getIsbn() {
		return isbn;
	}
	public Integer getQty() {
		return qty;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	public void setQty(Integer qty) {
		this.qty = qty;
	}

}

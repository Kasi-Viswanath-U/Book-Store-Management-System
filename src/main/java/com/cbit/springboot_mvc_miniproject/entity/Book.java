/**package com.cbit.springboot_mvc_miniproject.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="books_catalog")

public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name="bc_id")
	private Integer id;
	@Column(name="bc_name")
	private String name;
	@Column(name="bc_publisher")
	private String publisher;
	@Column(name="bc_author")
	private String author;
	@Column(name="bc_isbn")
	private String isbn;
	@Column(name="bc_qty")
	private Integer qty;
	public Book(Integer id, String name, String publisher, String author, String isbn, Integer qty) {
		super();
		this.id = id;
		this.name = name;
		this.publisher = publisher;
		this.author = author;
		this.isbn = isbn;
		this.qty = qty;
	}
	

}
******/








/****package com.cbit.springboot_mvc_miniproject.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "books_catalog")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "bc_id")
    private Integer id;

    @Column(name = "bc_name")
    private String name;

    @Column(name = "bc_publisher")
    private String publisher;

    @Column(name = "bc_author")
    private String author;

    @Column(name = "bc_isbn")
    private String isbn;

    @Column(name = "bc_qty")
    private Integer qty;

   
    public Book() {
    }

    // Parameterized constructor
    public Book(Integer id, String name, String publisher, String author, String isbn, Integer qty) {
        this.id = id;
        this.name = name;
        this.publisher = publisher;
        this.author = author;
        this.isbn = isbn;
        this.qty = qty;
    }

	
}
*****/




package com.cbit.springboot_mvc_miniproject.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "books_catalog")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bc_id")
    private Integer id;

    @Column(name = "bc_name")
    private String name;

    @Column(name = "bc_publisher")
    private String publisher;

    @Column(name = "bc_author")
    private String author;

    @Column(name = "bc_isbn")
    private String isbn;

    @Column(name = "bc_qty")
    private Integer qty;

    // ✅ Required by Hibernate
    public Book() {
    }

    // ✅ Used while saving (NO id)
    public Book(String name, String publisher, String author, String isbn, Integer qty) {
        this.name = name;
        this.publisher = publisher;
        this.author = author;
        this.isbn = isbn;
        this.qty = qty;
    }

    // Getters & Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public Integer getQty() { return qty; }
    public void setQty(Integer qty) { this.qty = qty; }
}







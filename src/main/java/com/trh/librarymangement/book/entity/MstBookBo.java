package com.trh.librarymangement.book.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "mst_book") 
public class MstBookBo {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long book_id;
    private String book_name;
    private String book_author;
    private int book_category;
    private String book_status;
    private String status;
    
	
	public Long getBook_id() {
		return book_id;
	}
	public void setBook_id(Long book_id) {
		this.book_id = book_id;
	}
	public String getBook_name() {
		return book_name;
	}
	public void setBook_name(String book_name) {
		this.book_name = book_name;
	}
	public String getBook_author() {
		return book_author;
	}
	public void setBook_author(String book_author) {
		this.book_author = book_author;
	}
	
	public String getBook_status() {
		return book_status;
	}
	public void setBook_status(String book_status) {
		this.book_status = book_status;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public int getBook_category() {
		return book_category;
	}
	public void setBook_category(int book_category) {
		this.book_category = book_category;
	}
	
    
    
}

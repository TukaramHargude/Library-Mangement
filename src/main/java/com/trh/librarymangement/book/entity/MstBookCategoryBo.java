package com.trh.librarymangement.book.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "mst_book_category") 
public class MstBookCategoryBo {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long book_category;
    private String book_category_name;
    private String status;
	public long getBook_category() {
		return book_category;
	}
	public void setBook_category(long book_category) {
		this.book_category = book_category;
	}
	public String getBook_category_name() {
		return book_category_name;
	}
	public void setBook_category_name(String book_category_name) {
		this.book_category_name = book_category_name;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
    
    
    
}

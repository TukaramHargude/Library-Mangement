package com.trh.librarymangement.book.entity;

import java.time.LocalDateTime;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "trn_book_history") 
public class TrnBookHistoryBo {

	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long trn_book_id;    

    private LocalDateTime  taken_on;
    private LocalDateTime  return_on;       
    private Long user_id;    
    private Long book_id;
    private int book_category;
    private LocalDateTime  book_recived_date;
    
   
	public long getTrn_book_id() {
		return trn_book_id;
	}
	public void setTrn_book_id(long trn_book_id) {
		this.trn_book_id = trn_book_id;
	}
	
	
	public Long getUser_id() {
		return user_id;
	}
	public void setUser_id(Long user_id) {
		this.user_id = user_id;
	}
	public Long getBook_id() {
		return book_id;
	}
	public void setBook_id(Long book_id) {
		this.book_id = book_id;
	}
	public int getBook_category() {
		return book_category;
	}
	public void setBook_category(int book_category) {
		this.book_category = book_category;
	}
	public LocalDateTime getTaken_on() {
		return taken_on;
	}
	public void setTaken_on(LocalDateTime taken_on) {
		this.taken_on = taken_on;
	}
	public LocalDateTime getReturn_on() {
		return return_on;
	}
	public void setReturn_on(LocalDateTime return_on) {
		this.return_on = return_on;
	}
	public LocalDateTime getBook_recived_date() {
		return book_recived_date;
	}
	public void setBook_recived_date(LocalDateTime book_recived_date) {
		this.book_recived_date = book_recived_date;
	}
	
	  
    
}

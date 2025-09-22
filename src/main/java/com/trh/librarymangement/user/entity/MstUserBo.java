package com.trh.librarymangement.user.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "mst_user") 
public class MstUserBo {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long user_id;
    private String user_name;
    private String user_email;
    private String user_password;
    private String user_mobile;
    private int role_id;
    private LocalDateTime  membership_start;
    private LocalDateTime  membership_end;    
    private String status;
    
    @Transient
    private int membership_month;
    
	public Long getUser_id() {
		return user_id;
	}
	public void setUser_id(Long user_id) {
		this.user_id = user_id;
	}
	public String getUser_name() {
		return user_name;
	}
	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}
	public String getUser_email() {
		return user_email;
	}
	public void setUser_email(String user_email) {
		this.user_email = user_email;
	}
	public String getUser_password() {
		return user_password;
	}
	public void setUser_password(String user_password) {
		this.user_password = user_password;
	}
	public String getUser_mobile() {
		return user_mobile;
	}
	public void setUser_mobile(String user_mobile) {
		this.user_mobile = user_mobile;
	}
	public int getRole_id() {
		return role_id;
	}
	public void setRole_id(int role_id) {
		this.role_id = role_id;
	}
	
	
	public LocalDateTime getMembership_start() {
		return membership_start;
	}
	public void setMembership_start(LocalDateTime membership_start) {
		this.membership_start = membership_start;
	}
	public LocalDateTime getMembership_end() {
		return membership_end;
	}
	public void setMembership_end(LocalDateTime membership_end) {
		this.membership_end = membership_end;
	}
	public int getMembership_month() {
		return membership_month;
	}
	public void setMembership_month(int membership_month) {
		this.membership_month = membership_month;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}  
    
}

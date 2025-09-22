package com.trh.librarymangement.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.trh.librarymangement.user.entity.MstUserBo;
import com.trh.librarymangement.user.services.UserServices;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired 
	private UserServices userServices;
	
	@PostMapping("/upadateUserMembership")
	public MstUserBo upadateUserMembership(@RequestBody MstUserBo bo) {	
		return userServices.upadateUserMembership(bo);
	}
	
	@PostMapping("/saveOrUpadeUserDtl")
	public MstUserBo saveOrUpadeUserDtl(@RequestBody MstUserBo bo) {	
		return userServices.saveOrUpadeUserDtl(bo);
	}
	
	@GetMapping("/getAllUserDtl")
	public List<MstUserBo> getAllUserDtl() {		
		return userServices.getAllUserDtl();
	}
	
	@GetMapping("/getUserDtlById/{user_id}")
	public MstUserBo getUserDtlById(@PathVariable Long user_id) {		
		return userServices.getUserDtlById(user_id);
	}
	
	@DeleteMapping("/deleteUserDtlById/{user_id}")
	public String deleteUserDtlById(@PathVariable Long user_id) {		
		userServices.deleteUserDtlById(user_id);
		 return "User details deleted successfully ...!";
	}
}

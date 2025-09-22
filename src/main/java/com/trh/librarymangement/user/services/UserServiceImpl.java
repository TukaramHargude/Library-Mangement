package com.trh.librarymangement.user.services;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.trh.librarymangement.user.entity.MstUserBo;
import com.trh.librarymangement.user.repository.MstUserRepo;

@Service
public class UserServiceImpl implements UserServices{
	
	@Autowired
	private MstUserRepo mstUserRepo;
	
	@Autowired
    private PasswordEncoder passwordEncoder;

	@Override
	public MstUserBo saveOrUpadeUserDtl(MstUserBo bo) {
		String encodedPassword = passwordEncoder.encode(bo.getUser_password());
		if (bo.getMembership_month()>0 && bo.getUser_id()==null) {
			bo.setMembership_start(LocalDateTime.now());				
			LocalDateTime newEndDate = LocalDateTime.now().plusMonths(bo.getMembership_month());
			bo.setMembership_end(newEndDate);
		}
		
		bo.setUser_password(encodedPassword);
		bo.setStatus("1");
		return mstUserRepo.save(bo);
	}

	@Override
	public List<MstUserBo> getAllUserDtl() {
		
		return mstUserRepo.findAll();
	}

	@Override
	public MstUserBo getUserDtlById(Long user_id) {
		
		return mstUserRepo.findById(user_id)
				.orElseThrow(() -> new RuntimeException("Uesr details not found with id: " + user_id));
	}

	@Override
	public void deleteUserDtlById(Long user_id) {
		
		mstUserRepo.deleteById(user_id);
	}

	@Override
	public MstUserBo upadateUserMembership(MstUserBo bo) {
		
		MstUserBo user = mstUserRepo.findById(bo.getUser_id())
				.orElseThrow(() -> new RuntimeException("Uesr details not found with id: " + bo.getUser_id()));
		
		int month=bo.getMembership_month();
		LocalDateTime endDate = (user.getMembership_end() == null) ? LocalDateTime.now() : user.getMembership_end();
		LocalDateTime newEndDate = endDate.plusMonths(month);
		user.setMembership_end(newEndDate);
	    
		return mstUserRepo.save(user);
	}

}

package com.trh.librarymangement.user.services;
import java.util.List;
import com.trh.librarymangement.user.entity.MstUserBo;

public interface UserServices {
	
	MstUserBo upadateUserMembership(MstUserBo bo);

	MstUserBo saveOrUpadeUserDtl(MstUserBo bo);

	List<MstUserBo> getAllUserDtl();

	MstUserBo getUserDtlById(Long user_id);

	void deleteUserDtlById(Long user_id);


}

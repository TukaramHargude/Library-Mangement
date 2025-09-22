package com.trh.librarymangement.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.trh.librarymangement.user.entity.MstUserBo;

@Repository
public interface MstUserRepo extends JpaRepository<MstUserBo, Long>{

}

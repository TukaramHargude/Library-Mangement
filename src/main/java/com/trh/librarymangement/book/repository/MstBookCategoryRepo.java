package com.trh.librarymangement.book.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.trh.librarymangement.book.entity.MstBookCategoryBo;

public interface MstBookCategoryRepo extends JpaRepository<MstBookCategoryBo, Long>{

}

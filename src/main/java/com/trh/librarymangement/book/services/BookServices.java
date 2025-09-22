package com.trh.librarymangement.book.services;

import java.util.List;
import java.util.Map;

import com.trh.librarymangement.book.entity.MstBookBo;
import com.trh.librarymangement.book.entity.MstBookCategoryBo;
import com.trh.librarymangement.book.entity.TrnBookHistoryBo;

public interface BookServices{

	MstBookBo saveOrUpadeBookDtl(MstBookBo bo) ;

	List<MstBookBo> getAllBookDtl();

	MstBookBo getBookDtlById(Long book_id);

	void deleteBookDtlById(Long book_id);
	
	List<MstBookBo> getAllBookDtlByFilter(MstBookBo bo);

	String userTakeBook(TrnBookHistoryBo bo);
	
	List<TrnBookHistoryBo> getUserBooks(Long user_id);

	String returnBook(TrnBookHistoryBo bo);

	MstBookCategoryBo saveOrUpadeBookCategory(MstBookCategoryBo bo);

	List<MstBookCategoryBo> getAllBookCategory();

	MstBookCategoryBo getBookCategoryById(Long book_category);

	void deleteBookCategoryById(Long book_category);

	List<Map<String, Object>> getMostReadeableCategoryBook();
}

package com.trh.librarymangement.book.services;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trh.librarymangement.book.entity.MstBookBo;
import com.trh.librarymangement.book.entity.MstBookCategoryBo;
import com.trh.librarymangement.book.entity.TrnBookHistoryBo;
import com.trh.librarymangement.book.repository.MstBookCategoryRepo;
import com.trh.librarymangement.book.repository.MstBookRepo;
import com.trh.librarymangement.book.repository.TrnBookHistoryRepo;
import com.trh.librarymangement.user.entity.MstUserBo;
import com.trh.librarymangement.user.repository.MstUserRepo;

@Service
public class BookServicesImpl implements BookServices{
	
	@Autowired
	private MstBookRepo mstBookRepo;
	
	@Autowired
	private TrnBookHistoryRepo trnBookHistoryRepo;
	
	@Autowired
	private MstUserRepo mstUserRepo;
	
	@Autowired
	private MstBookCategoryRepo mstBookCategoryRepo;
	
	
	@Override
	public MstBookBo saveOrUpadeBookDtl(MstBookBo bo) {
		bo.setStatus("1");
		return mstBookRepo.save(bo);
	}

	@Override
	public List<MstBookBo> getAllBookDtl() {
		return mstBookRepo.findAll();
	}

	@Override
	public MstBookBo getBookDtlById(Long book_id) {
		
		return mstBookRepo.findById(book_id)
	            .orElseThrow(() -> new RuntimeException("Book details not found with id: " + book_id));
	}

	@Override
	public void deleteBookDtlById(Long book_id) {
		
		 mstBookRepo.deleteById(book_id);
	}
	
	@Override
	public List<MstBookBo> getAllBookDtlByFilter(MstBookBo bo) {
	
		List<MstBookBo> books = mstBookRepo.getAllBookDtlByFilter(bo.getBook_name(),bo.getBook_category(),
											bo.getBook_author(),bo.getBook_status());
		return Optional.ofNullable(books)
				            .filter(b -> !b.isEmpty())
				            .orElseThrow(() -> new RuntimeException("Book details not found ...!"));
	}

	@Override
	public List<TrnBookHistoryBo> getUserBooks(Long user_id) {
		
		 MstUserBo user = mstUserRepo.findById(user_id)
					.orElseThrow(() -> new RuntimeException("Uesr details not found with id: " + user_id));
	     return trnBookHistoryRepo.findByUser(user_id);
	}

	@Override
	public String userTakeBook(TrnBookHistoryBo bo) {
		MstUserBo user = mstUserRepo.findById(bo.getUser_id())
				.orElseThrow(() -> new RuntimeException("Uesr details not found with id: " + bo.getUser_id()));
		
        if ( bo.getReturn_on().isAfter(user.getMembership_end())) {		  
		    return "Membership is expired on "+user.getMembership_end()+". Please re-new membership or change return date...!";
		}
       

        MstBookBo book = mstBookRepo.findById(bo.getBook_id())
	            .orElseThrow(() -> new RuntimeException("Book details not found with id: " + bo.getBook_id()));
        if(!book.getBook_status().equals("AVL")) return "Right now book is not availbel ...!";

        book.setBook_status("NAVL");
        mstBookRepo.save(book);
        bo.setUser_id(bo.getUser_id());
        bo.setBook_id(bo.getBook_id());
        bo.setBook_category(book.getBook_category());
        bo.setTaken_on( LocalDateTime.now());        
        bo.setReturn_on(bo.getReturn_on());
        trnBookHistoryRepo.save(bo);
        return "Book issued successfully";
	}

	@Override
	public String returnBook(TrnBookHistoryBo bo) {
		
		TrnBookHistoryBo trnBook = trnBookHistoryRepo.findById(bo.getTrn_book_id())
	            .orElseThrow(() -> new RuntimeException("Book issued details not found with id: " + bo.getTrn_book_id()));
		
		MstBookBo book = mstBookRepo.findById(bo.getBook_id())
	            .orElseThrow(() -> new RuntimeException("Book details not found with id: " + bo.getBook_id()));
				
		book.setBook_status("AVL");
		mstBookRepo.save(book);
		trnBook.setBook_recived_date( LocalDateTime.now());
		trnBookHistoryRepo.save(trnBook);
        return "Book returned successfully...!";		
	}
	
	@Override
	public MstBookCategoryBo saveOrUpadeBookCategory(MstBookCategoryBo bo) {
		bo.setStatus("1");
		return mstBookCategoryRepo.save(bo);
	}

	@Override
	public List<MstBookCategoryBo> getAllBookCategory() {
		return mstBookCategoryRepo.findAll();
	}

	@Override
	public MstBookCategoryBo getBookCategoryById(Long book_category) {
		
		return mstBookCategoryRepo.findById(book_category)
	            .orElseThrow(() -> new RuntimeException("Book category not found with id: " + book_category));
	}

	@Override
	public void deleteBookCategoryById(Long book_category) {
		mstBookCategoryRepo.deleteById(book_category);;
	}

	@Override
	public List<Map<String, Object>> getMostReadeableCategoryBook() {
		
		List<Map<String, Object>> resList = trnBookHistoryRepo.getMostReadeableCategoryBook();
		return resList;
	}

}

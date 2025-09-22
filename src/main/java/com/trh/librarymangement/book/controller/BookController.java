package com.trh.librarymangement.book.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.trh.librarymangement.book.entity.MstBookBo;
import com.trh.librarymangement.book.entity.MstBookCategoryBo;
import com.trh.librarymangement.book.entity.TrnBookHistoryBo;
import com.trh.librarymangement.book.services.BookServices;

@RestController
@RequestMapping("/book")
public class BookController {

	@Autowired 
	private BookServices bookServices;
	
	@PostMapping("/saveOrUpadeBookDtl")
	public MstBookBo saveOrUpadeBookDtl(@RequestBody MstBookBo bo) {	
		return bookServices.saveOrUpadeBookDtl(bo);
	}
	
	@GetMapping("/getAllBookDtl")
	public List<MstBookBo> getAllBookDtl() {		
		return bookServices.getAllBookDtl();
	}
	
	@GetMapping("/getBookDtlById/{book_id}")
	public MstBookBo getBookDtlById(@PathVariable Long book_id) {		
		return bookServices.getBookDtlById(book_id);
	}
	
	@DeleteMapping("/deleteBookDtlById/{book_id}")
	public String deleteBookDtlById(@PathVariable Long book_id) {		
		 bookServices.deleteBookDtlById(book_id);
		 return "Book details deleted successfully ...!";
	}
	
	@PostMapping("/getAllBookDtlByFilter")
	public List<MstBookBo> getAllBookDtlByFilter(@RequestBody MstBookBo bo) {		
		return bookServices.getAllBookDtlByFilter(bo);
	}
	
	@PostMapping("/takeBook")
    public String userTakeBook(@RequestBody TrnBookHistoryBo bo) {
        return bookServices.userTakeBook(bo);
    }
	
	@PostMapping("/returnBook")
    public String returnBook(@RequestBody TrnBookHistoryBo bo) {
        return bookServices.returnBook(bo);
    }
	
	@GetMapping("/getBookDtlByUser/{user_id}")
    public List<TrnBookHistoryBo> getUserBooks(@PathVariable Long user_id) {
        return bookServices.getUserBooks(user_id);
    }
	

	@GetMapping("/getMostReadeableCategoryBook")
	public List<Map<String, Object>>  getMostReadeableCategoryBook() {
        return bookServices.getMostReadeableCategoryBook();
    }
	
	
	@PostMapping("/saveOrUpadeBookCategory")
	public MstBookCategoryBo saveOrUpadeBookCategory(@RequestBody MstBookCategoryBo bo) {	
		return bookServices.saveOrUpadeBookCategory(bo);
	}
	
	@GetMapping("/getAllBookCategory")
	public List<MstBookCategoryBo> getAllBookCategory() {		
		return bookServices.getAllBookCategory();
	}
	
	@GetMapping("/getBookCategoryById/{book_category}")
	public MstBookCategoryBo getBookCategoryById(@PathVariable Long book_category) {		
		return bookServices.getBookCategoryById(book_category);
	}
	
	@DeleteMapping("/deleteBookCategoryById/{book_category}")
	public String deleteBookCategoryById(@PathVariable Long book_category) {		
		 bookServices.deleteBookCategoryById(book_category);
		 return "Book category deleted successfully ...!";
	}
}

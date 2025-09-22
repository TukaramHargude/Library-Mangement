package com.trh.librarymangement.book.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.trh.librarymangement.book.entity.MstBookBo;

@Repository
public interface MstBookRepo extends JpaRepository<MstBookBo, Long>{

	@Query(value="SELECT * FROM mst_book  b WHERE (:book_name IS NULL OR b.book_name = :book_name) AND (:book_status IS NULL OR b.book_status = :book_status)"
			+ " AND (:book_author IS NULL OR b.book_author = :book_author) AND (:book_category IS NULL OR b.book_category = :book_category)",nativeQuery = true)
	List<MstBookBo> getAllBookDtlByFilter(String book_name, int book_category, String book_author,String book_status);

}

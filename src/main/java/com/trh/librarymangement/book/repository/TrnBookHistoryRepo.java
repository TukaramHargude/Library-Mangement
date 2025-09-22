package com.trh.librarymangement.book.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.trh.librarymangement.book.entity.TrnBookHistoryBo;
@Repository
public interface TrnBookHistoryRepo extends JpaRepository<TrnBookHistoryBo, Long>{

	@Query("from TrnBookHistoryBo where user_id=:user_id order by taken_on desc")
	List<TrnBookHistoryBo> findByUser(Long user_id);

	@Query(value="SELECT trn.book_category,mst.book_category_name,COUNT(*) AS total_reads,\r\n"
			+ "ROUND(COUNT(*) * 100.0 / SUM(COUNT(*)) OVER (), 2) AS percentage\r\n"
			+ "FROM library_management.trn_book_history trn\r\n"
			+ "LEFT JOIN library_management.mst_book_category mst ON mst.book_category = trn.book_category\r\n"
			+ "GROUP BY trn.book_category, mst.book_category_name ORDER BY percentage DESC;",nativeQuery = true)
	List<Map<String, Object>> getMostReadeableCategoryBook();

}

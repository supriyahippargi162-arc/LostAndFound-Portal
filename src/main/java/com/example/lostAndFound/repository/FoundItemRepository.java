package com.example.lostAndFound.repository;

import com.example.lostAndFound.entity.FoundItem;
import org.antlr.v4.runtime.atn.SemanticContext;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FoundItemRepository extends JpaRepository<FoundItem,Long> {

   @Query("select s from FoundItem s where " +
           "(:keyword is null or lower(s.title) like lower(concat('%', :keyword, '%')) " +
           " or lower(s.description) like lower(concat('%', :keyword, '%'))) " +
           "and (:location is null or lower(s.campusLocation) = lower(:location)) " +
           "and (:category is null or lower(s.category) = lower(:category)) " +
           "and (:keyword is not null or :location is not null or :category is not null)")
   List<FoundItem> searchFoundItem(@Param("keyword") String keyword,
                                   @Param("location") String location,
                                   @Param("category") String category);
}

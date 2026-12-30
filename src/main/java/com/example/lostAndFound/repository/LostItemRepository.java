package com.example.lostAndFound.repository;

import com.example.lostAndFound.entity.LostItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LostItemRepository extends JpaRepository<LostItem,Long> {


    @Query("select s from LostItem s where "+
            "(:keyword is null or lower(s.title) like lower(concat('%', :keyword, '%')) " +
            " or lower(s.description) like lower(concat('%', :keyword, '%'))) " +
            "and (:location is null or lower(s.campusLocation) = lower(:location)) " +
            "and (:category is null or lower(s.category) = lower(:category)) " +
            "and (:keyword is not null or :location is not null or :category is not null)")
    List<LostItem> searchLostItem(@Param("keyword") String keyword,
                                  @Param("location") String location,
                                  @Param("category")String category);
}

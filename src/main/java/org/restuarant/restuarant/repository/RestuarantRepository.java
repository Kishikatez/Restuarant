package org.restuarant.restuarant.repository;

import lombok.extern.slf4j.Slf4j;
import org.restuarant.restuarant.entity.Restuarant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RestuarantRepository extends JpaRepository<Restuarant,Integer> {


   public List<Restuarant> findByIsOpen(Boolean isOpen);

   @Query(nativeQuery = true,
   value="SELECT * FROM restuarant WHERE is_open=?1 AND rating =?2")
   public List<Restuarant> findByIsOpenAndRating(@Param("isOpen") Boolean isOpen,@Param("rating") double rating);
}

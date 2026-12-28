package org.restuarant.restuarant.repository;

import lombok.extern.slf4j.Slf4j;
import org.restuarant.restuarant.entity.Restuarant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RestuarantRepository extends JpaRepository<Restuarant,Integer> {


   public List<Restuarant> findByIsOpen(Boolean isOpen);
}

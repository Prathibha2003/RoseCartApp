package com.rosecart.repository;

import com.rosecart.entity.Rose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RoseRepository extends JpaRepository<Rose, Long> {

    List<Rose> findByVariety(String variety);

    List<Rose> findByStockGreaterThan(int stock);

    List<Rose> findByNameContainingIgnoreCase(String name);
}
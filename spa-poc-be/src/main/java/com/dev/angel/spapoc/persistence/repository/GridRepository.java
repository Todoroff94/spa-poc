package com.dev.angel.spapoc.persistence.repository;

import com.dev.angel.spapoc.persistence.entity.CarSaleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GridRepository extends JpaRepository<CarSaleEntity, Long> {

}
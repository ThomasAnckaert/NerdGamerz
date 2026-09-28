package com.spring.NerdGamerz.data_access.repository;

import com.spring.NerdGamerz.data_access.entity.TraductionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TraductionRepository extends JpaRepository<TraductionEntity, Integer> {
}

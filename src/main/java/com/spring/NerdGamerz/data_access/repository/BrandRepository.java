package com.spring.NerdGamerz.data_access.repository;

import com.spring.NerdGamerz.data_access.entity.BrandEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BrandRepository extends JpaRepository<BrandEntity,Integer> {
}

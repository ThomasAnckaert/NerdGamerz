package com.spring.NerdGamerz.data_access.repository;

import com.spring.NerdGamerz.data_access.entity.PromocodeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PromocodeRepository extends JpaRepository<PromocodeEntity,Integer> {
    public PromocodeEntity findByCodeLabel(String label);
}

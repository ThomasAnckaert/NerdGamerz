package com.spring.NerdGamerz.data_access.repository;

import com.spring.NerdGamerz.data_access.entity.CategorieEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategorieRepository extends JpaRepository<CategorieEntity,Integer> {
}

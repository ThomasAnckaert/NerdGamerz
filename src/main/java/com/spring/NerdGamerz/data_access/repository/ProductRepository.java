package com.spring.NerdGamerz.data_access.repository;

import com.spring.NerdGamerz.data_access.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Integer> {
    public List<ProductEntity> findByCategorieId(Integer id);
    public List<ProductEntity> findByBrandId(Integer id);
}

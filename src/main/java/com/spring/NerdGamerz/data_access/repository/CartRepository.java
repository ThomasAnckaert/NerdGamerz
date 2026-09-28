package com.spring.NerdGamerz.data_access.repository;
import com.spring.NerdGamerz.data_access.entity.CartEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends JpaRepository<CartEntity,Integer> {
    CartEntity findByCustomerIdAndIsPaidFalse(Integer userId);
}

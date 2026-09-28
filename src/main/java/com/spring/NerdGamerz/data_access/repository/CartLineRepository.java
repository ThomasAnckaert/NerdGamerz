package com.spring.NerdGamerz.data_access.repository;
import com.spring.NerdGamerz.data_access.entity.CartLineEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartLineRepository extends JpaRepository<CartLineEntity,Integer> {
    public List<CartLineEntity> findByCartId(Integer id);
    public Optional<CartLineEntity> findByCartIdAndProductId(Integer cartId, Integer productId);
}

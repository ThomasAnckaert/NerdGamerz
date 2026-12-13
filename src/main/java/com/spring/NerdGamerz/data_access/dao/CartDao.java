package com.spring.NerdGamerz.data_access.dao;

import com.spring.NerdGamerz.data_access.entity.CartEntity;
import com.spring.NerdGamerz.data_access.repository.CartRepository;
import com.spring.NerdGamerz.data_access.utile.CartConverter;
import com.spring.NerdGamerz.model.Cart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class CartDao implements CartDataAccess{
    CartRepository repo;
    CartConverter cc;
    @Autowired
    public CartDao(CartRepository repo, CartConverter cc ) {
        this.repo = repo;
        this.cc = cc;
    }
    public List<Cart> getAllCarts(){return cc.returnModelList(repo.findAll());}

    public Cart addCart(Cart c){
        if(c.getId() != null){
            throw new IllegalArgumentException("A new cart must not contain an ID");
        }
        CartEntity ce = repo.save(cc.returnEntity(c));
        return cc.returnModel(ce);
    }

    public Cart editCart(Cart c){
        if(c.getId() == null){
            throw new IllegalArgumentException("There is no cart to update with this ID");
        }
        CartEntity ce = repo.save(cc.returnEntity(c));
        return cc.returnModel(ce);
    }

    public Cart getCurrentCart(Integer userId){
        if(userId == null){
            throw new IllegalArgumentException("There is no user with this ID");
        }
        return cc.returnModel(repo.findByCustomerIdAndIsPaidFalse(userId));
    }

    public void setPaidPrice(Double paidPrice){

    }

}

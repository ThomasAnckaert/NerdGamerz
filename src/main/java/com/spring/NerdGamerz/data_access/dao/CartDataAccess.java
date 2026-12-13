package com.spring.NerdGamerz.data_access.dao;

import com.spring.NerdGamerz.model.Cart;

import java.util.List;

public interface CartDataAccess {
    public List<Cart> getAllCarts();

    public Cart addCart(Cart c);

    public Cart editCart(Cart c);

    public Cart getCurrentCart(Integer userId);

}

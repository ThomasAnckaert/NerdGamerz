package com.spring.NerdGamerz.data_access.dao;

import com.spring.NerdGamerz.model.CartLine;

import java.util.List;

public interface CartLineDataAccess {
    public List<CartLine> getAllCartsLines();

    public CartLine addCartLine(CartLine c);

    public CartLine editCartLine(CartLine c);

    public CartLine findById(Integer id);

    public List<CartLine> findByCartId(Integer cartId);

    public CartLine findByCartIdAndProductId(Integer cartId, Integer productId);

    public void delete(Integer id);
}

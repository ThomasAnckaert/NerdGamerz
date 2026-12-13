package com.spring.NerdGamerz.data_access.utile;

import com.spring.NerdGamerz.data_access.entity.CartEntity;
import com.spring.NerdGamerz.model.Cart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CartConverter {
    private UserConverter ue;
    private PromocodeConverter pc;
    @Autowired
    public CartConverter(UserConverter ue, PromocodeConverter pc) {
        this.ue = ue; this.pc = pc;
    }

    public Cart returnModel(CartEntity ce){
        if(ce != null){
            return new Cart(ce.getId(), ue.returnModel(ce.getCustomer()), ce.isIs_paid(), pc.returnModel(ce.getPromocode()), ce.getPaidPrice());
        }
        return null;
    }

    public CartEntity returnEntity(Cart c){
        if(c != null){
            return new CartEntity(c.getId(), ue.returnEntity(c.getCustomer()), c.isPaid(), pc.returnEntity(c.getPromocode()), c.getPaidPrice());
        }
        return null;
    }

    public List<Cart> returnModelList(List<CartEntity> ce){
        if(ce!= null){
            List<Cart> carts = new ArrayList<>();
            for(CartEntity c : ce){
                carts.add(this.returnModel(c));
            }

            return carts;
        }
        return null;
    }

    public List<CartEntity> returnEntityList(List<Cart> ce){
        if(ce!= null){
            List<CartEntity> carts = new ArrayList<>();
            for(Cart c : ce){
                carts.add(this.returnEntity(c));
            }
            return carts;
        }
        return null;
    }
}
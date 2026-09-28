package com.spring.NerdGamerz.data_access.utile;

import com.spring.NerdGamerz.data_access.entity.CartLineEntity;
import com.spring.NerdGamerz.model.CartLine;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CartLineConverter {
    private ProductConverter pc;
    private CartConverter cc;

    public CartLineConverter(ProductConverter pc, CartConverter cc) {
        this.pc = pc;
        this.cc = cc;
    }

    public CartLine returnModel(CartLineEntity ce){
        if(ce != null){
            return new CartLine(ce.getId(), ce.getStock(), pc.returnModel(ce.getProduct()), cc.returnModel(ce.getCart()));
        }
        return null;
    }

    public CartLineEntity returnEntity(CartLine c){
        if(c != null){
            return new CartLineEntity(c.getId(), pc.returnEntity(c.getProduct()), cc.returnEntity(c.getCart()), c.getStock());
        }
        return null;
    }

    public List<CartLine> returnModelList(List<CartLineEntity> ce){
        if(ce!= null){
            List<CartLine> cartLines = new ArrayList<>();
            for(CartLineEntity c : ce){
                cartLines.add(this.returnModel(c));
            }

            return cartLines;
        }
        return null;
    }

    public List<CartLineEntity> returnEntityList(List<CartLine> ce){
        if(ce!= null){
            List<CartLineEntity> cartLines = new ArrayList<>();
            for(CartLine c : ce){
                cartLines.add(this.returnEntity(c));
            }
            return cartLines;
        }
        return null;
    }
}

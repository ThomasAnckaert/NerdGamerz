package com.spring.NerdGamerz.data_access.dao;
import com.spring.NerdGamerz.data_access.entity.CartLineEntity;
import com.spring.NerdGamerz.data_access.repository.CartLineRepository;
import com.spring.NerdGamerz.data_access.utile.CartLineConverter;
import com.spring.NerdGamerz.model.CartLine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CartLineDao implements CartLineDataAccess{
    CartLineRepository repo;
    CartLineConverter cc;
    @Autowired
    public CartLineDao(CartLineRepository repo, CartLineConverter cc ) {
        this.repo = repo;
        this.cc = cc;
    }
    public List<CartLine> getAllCartsLines(){return cc.returnModelList(repo.findAll());}

    public CartLine addCartLine(CartLine c){
        if(c.getId() != null){
            throw new IllegalArgumentException("A new cartline must not contain an ID");
        }
        CartLineEntity ce = repo.save(cc.returnEntity(c));
        return cc.returnModel(ce);
    }

    public CartLine editCartLine(CartLine c){
        if(c.getId() == null){
            throw new IllegalArgumentException("There is no cartline to update with this ID");
        }
        CartLineEntity ce = repo.save(cc.returnEntity(c));
        return cc.returnModel(ce);
    }

    public CartLine findById(Integer id){
        if(id == null){
            throw new IllegalArgumentException("There is no cartline with this ID");
        }
        Optional<CartLineEntity> ceo = repo.findById(id);
        if(ceo.isEmpty()){
            throw new EntityNotFoundException("There is no cartline with this ID");
        }
        return cc.returnModel(ceo.get());
    }

    public List<CartLine> findByCartId(Integer cartId){
        if(cartId == null){
            throw new IllegalArgumentException("There is no cart with this ID");
        }
        return cc.returnModelList(repo.findByCartId(cartId));
    }

    public CartLine findByCartIdAndProductId(Integer cartId, Integer productId){
        if(cartId == null || productId == null){
            throw new IllegalArgumentException("cartId and productId must have a value");
        }
        Optional<CartLineEntity> ceo = repo.findByCartIdAndProductId(cartId, productId);

        return ceo.isPresent() ? cc.returnModel(ceo.get()) : null;
    }

    public void delete(Integer id){
        if(id == null){
            throw new IllegalArgumentException("There is no cartLine with this ID");
        }
        repo.deleteById(id);
    }
}

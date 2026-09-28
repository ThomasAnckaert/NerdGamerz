package com.spring.NerdGamerz.data_access.utile;

import com.spring.NerdGamerz.data_access.entity.BrandEntity;
import com.spring.NerdGamerz.model.Brand;
import org.springframework.stereotype.Component;

@Component
public class BrandConverter {
    public Brand returnModel(BrandEntity be){
        if(be != null){
            return new Brand(be.getId(), be.getLabel());
        }
        return null;
    }

    public BrandEntity returnEntity(Brand b){
        if(b != null){
            return new BrandEntity(b.getId(), b.getLabel());
        }
        return null;
    }
}

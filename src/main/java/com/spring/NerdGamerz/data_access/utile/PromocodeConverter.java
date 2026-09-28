package com.spring.NerdGamerz.data_access.utile;

import com.spring.NerdGamerz.data_access.entity.PromocodeEntity;
import com.spring.NerdGamerz.model.Promocode;
import org.springframework.stereotype.Component;

@Component
public class PromocodeConverter {

    public Promocode returnModel(PromocodeEntity t){
        if(t != null){
            return new Promocode(t.getId(), t.getCode_label(), t.getPromotion());
        }
        return null;
    }

    public PromocodeEntity returnEntity(Promocode t){
        if(t != null){
            return new PromocodeEntity(t.getId(), t.getCodeLabel(), t.getPromotion());
        }
        return null;
    }
}

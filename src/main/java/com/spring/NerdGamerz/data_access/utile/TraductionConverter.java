package com.spring.NerdGamerz.data_access.utile;

import com.spring.NerdGamerz.data_access.entity.TraductionEntity;
import com.spring.NerdGamerz.model.Traduction;
import org.springframework.stereotype.Component;

@Component
public class TraductionConverter {
    public Traduction returnModel(TraductionEntity t){
        if(t != null){
            return new Traduction(t.getId(), t.getLabel_en(), t.getLabel_fr());
        }
        return null;
    }

    public TraductionEntity returnEntity(Traduction t){
        if(t != null){
            return new TraductionEntity(t.getId(), t.getLabelEn(), t.getLabelFr());
        }
        return null;
    }
}

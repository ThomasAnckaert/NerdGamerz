package com.spring.NerdGamerz.service;

import com.spring.NerdGamerz.data_access.dao.PromocodeDataAccess;
import com.spring.NerdGamerz.model.Promocode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PromocodeService {
    private PromocodeDataAccess pda;

    @Autowired
    public PromocodeService(PromocodeDataAccess pda) {
        this.pda = pda;
    }

    public Promocode findByLabel(String label){
        return pda.findByCodeLabel(label);
    }
}

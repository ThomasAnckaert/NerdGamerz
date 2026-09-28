package com.spring.NerdGamerz.data_access.dao;

import com.spring.NerdGamerz.model.Promocode;

public interface PromocodeDataAccess {
    public Promocode findByCodeLabel(String label);
}

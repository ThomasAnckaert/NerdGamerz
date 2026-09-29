package com.spring.NerdGamerz.data_access.dao;

import com.spring.NerdGamerz.data_access.repository.PromocodeRepository;
import com.spring.NerdGamerz.data_access.utile.PromocodeConverter;
import com.spring.NerdGamerz.model.Promocode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class PromocodeDao implements PromocodeDataAccess{
    private PromocodeConverter converter;
    private PromocodeRepository repo;

    @Autowired
    public PromocodeDao(PromocodeRepository repo, PromocodeConverter converter) {
        this.repo = repo;
        this.converter = converter;
    }

    public Promocode findByCodeLabel(String promocode){
        return converter.returnModel(repo.findByCodeLabel(promocode));
    }

}

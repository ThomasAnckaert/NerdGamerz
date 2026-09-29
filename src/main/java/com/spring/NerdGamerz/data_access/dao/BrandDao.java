package com.spring.NerdGamerz.data_access.dao;

import com.spring.NerdGamerz.data_access.repository.BrandRepository;
import com.spring.NerdGamerz.data_access.utile.BrandConverter;
import com.spring.NerdGamerz.model.Brand;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class BrandDao implements BrandDataAccess{
    BrandRepository repo;
    BrandConverter bc;
    @Autowired
    public BrandDao(BrandRepository repo, BrandConverter bc ) {
        this.repo = repo;
        this.bc = bc;
    }

    public Brand getBrandById(Integer id){
        return bc.returnModel(repo.findById(id).orElse(null));
    }
}

package com.spring.NerdGamerz.data_access.dao;

import com.spring.NerdGamerz.data_access.repository.TraductionRepository;
import com.spring.NerdGamerz.data_access.utile.TraductionConverter;
import com.spring.NerdGamerz.model.Traduction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class TraductionDao implements TraductionDataAccess{
    TraductionRepository repo;
    TraductionConverter pc;
    @Autowired
    public TraductionDao(TraductionRepository repo, TraductionConverter pc ) {
        this.repo = repo;
        this.pc = pc;
    }

    public Traduction getTraductionById(Integer id){
        return pc.returnModel(repo.findById(id).orElse(null));
    }
}

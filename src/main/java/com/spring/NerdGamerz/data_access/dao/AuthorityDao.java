package com.spring.NerdGamerz.data_access.dao;

import com.spring.NerdGamerz.data_access.repository.AuthorityRepository;
import com.spring.NerdGamerz.data_access.utile.AuthorityConverter;
import com.spring.NerdGamerz.model.Authority;

import java.util.List;

public class AuthorityDao implements AuthorityDataAccess{
    public AuthorityRepository ar;
    public AuthorityConverter ac;

    public AuthorityDao(AuthorityRepository ar, AuthorityConverter ac) {
        this.ar = ar;
        this.ac = ac;
    }
    public List<Authority> findAll(){
        return ac.entitiesToModels(ar.findAll());
    }

    public Authority findAuthorityById(Integer id){
        return ac.entityToModel(ar.findById(id).orElse(null));
    }
}

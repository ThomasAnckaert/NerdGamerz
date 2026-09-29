package com.spring.NerdGamerz.data_access.dao;
import com.spring.NerdGamerz.data_access.repository.CategorieRepository;
import com.spring.NerdGamerz.data_access.utile.CategorieConverter;
import com.spring.NerdGamerz.model.Categorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class CategorieDao implements CategorieDataAccess{
    CategorieRepository repo;
    CategorieConverter cc;
    @Autowired
    public CategorieDao(CategorieRepository repo, CategorieConverter cc ) {
        this.repo = repo;
        this.cc = cc;
    }

    public Categorie getCategorieById(Integer id){
        return cc.returnModel(repo.findById(id).orElse(null));
    }

    public List<Categorie> findAll(){
        return cc.returnModelList(repo.findAll());
    }
}

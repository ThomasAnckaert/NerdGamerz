package com.spring.NerdGamerz.service;

import com.spring.NerdGamerz.data_access.dao.CategorieDataAccess;
import com.spring.NerdGamerz.model.Categorie;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategorieService {
    private CategorieDataAccess cda;

    public CategorieService(CategorieDataAccess cda) {
        this.cda = cda;
    }

    public List<Categorie> getAllCategories(){
        return cda.findAll();
    }
}

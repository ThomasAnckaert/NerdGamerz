package com.spring.NerdGamerz.data_access.dao;

import com.spring.NerdGamerz.model.Categorie;

import java.util.List;

public interface CategorieDataAccess {
    public Categorie getCategorieById(Integer id);
    public List<Categorie> findAll();
}

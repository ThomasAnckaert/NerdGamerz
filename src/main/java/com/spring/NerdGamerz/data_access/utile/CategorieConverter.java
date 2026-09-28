package com.spring.NerdGamerz.data_access.utile;

import com.spring.NerdGamerz.data_access.entity.CategorieEntity;
import com.spring.NerdGamerz.model.Categorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CategorieConverter {
    private TraductionConverter tc;
    @Autowired
    public CategorieConverter(TraductionConverter tc){
        this.tc = tc;
    }

    public Categorie returnModel(CategorieEntity ce){
        if(ce != null){
            return new Categorie(ce.getId(), tc.returnModel(ce.getTraduction()));
        }
        return null;
    }

    public CategorieEntity returnEntity(Categorie c){
        if(c != null){
            return new CategorieEntity(c.getId(), tc.returnEntity(c.getTraduction()));
        }
        return null;
    }

    public List<Categorie> returnModelList(List<CategorieEntity> ce){
        if(ce!= null){
            List<Categorie> categories = new ArrayList<>();
            for(CategorieEntity c : ce){
                categories.add(this.returnModel(c));
            }

            return categories;
        }
        return null;
    }

    public List<CategorieEntity> returnEntityList(List<Categorie> ce){
        if(ce!= null){
            List<CategorieEntity> categorieEntities = new ArrayList<>();
            for(Categorie c : ce){
                categorieEntities.add(this.returnEntity(c));
            }
            return categorieEntities;
        }
        return null;
    }
}

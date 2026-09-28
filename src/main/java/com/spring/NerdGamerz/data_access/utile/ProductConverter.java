package com.spring.NerdGamerz.data_access.utile;

import com.spring.NerdGamerz.data_access.entity.ProductEntity;
import com.spring.NerdGamerz.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProductConverter {
    private BrandConverter bc;
    private CategorieConverter cc;
    private TraductionConverter tc;

    @Autowired
    public ProductConverter(BrandConverter bc, CategorieConverter cc, TraductionConverter tc) {
        this.bc = bc;
        this.cc = cc;
        this.tc = tc;
    }

    public Product returnModel(ProductEntity pe){
        if(pe != null){
            return new Product(pe.getId(), pe.getPrix(), pe.getStock(), bc.returnModel(pe.getBrand()), cc.returnModel(pe.getCategorie()), tc.returnModel(pe.getDescription()), tc.returnModel((pe.getTraduction())));
        }
        return null;
    }

    public ProductEntity returnEntity(Product p){
        if(p != null){
            return new ProductEntity(p.getId(), tc.returnEntity(p.getLabel()),p.getPrix(), p.getStock(), bc.returnEntity(p.getBrand()), tc.returnEntity(p.getDescription()),cc.returnEntity(p.getCategorie()));
        }
        return null;
    }

    public List<Product> returnModelList(List<ProductEntity> pe){
        if(pe!= null){
            List<Product> products = new ArrayList<>();
            for(ProductEntity p : pe){
                products.add(this.returnModel(p));
            }

            return products;
        }
        return null;
    }

    public List<ProductEntity> returnEntityList(List<Product> pe){
        if(pe!= null){
            List<ProductEntity> products = new ArrayList<>();
            for(Product p : pe){
                products.add(this.returnEntity(p));
            }
            return products;
        }
        return null;
    }
}

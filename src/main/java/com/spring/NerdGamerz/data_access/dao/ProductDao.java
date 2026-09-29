package com.spring.NerdGamerz.data_access.dao;

import com.spring.NerdGamerz.data_access.entity.ProductEntity;
import com.spring.NerdGamerz.data_access.repository.ProductRepository;
import com.spring.NerdGamerz.data_access.utile.ProductConverter;
import com.spring.NerdGamerz.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class ProductDao implements ProductDataAccess{
    ProductRepository repo;
    ProductConverter pc;
    @Autowired
    public ProductDao(ProductRepository repo, ProductConverter pc ) {
        this.repo = repo;
        this.pc = pc;
    }

    public List<Product> getAllProducts(){
        return pc.returnModelList(repo.findAll());
    }

    public Product findById(Integer id){
        return pc.returnModel(repo.findById(id).orElse(null));
    }

    public List<Product> findProductsByCategorieId(Integer id){
        return pc.returnModelList(repo.findByCategorieId(id));
    }

    public List<Product> findProductsByBrandId(Integer id){
        return pc.returnModelList(repo.findByBrandId(id));
    }

    public Product update(Product p){
        if(p.getId() == null){
            throw new IllegalArgumentException("product id not found");
        }
        ProductEntity pe = repo.save(pc.returnEntity(p));
        return pc.returnModel(pe);
    }
}

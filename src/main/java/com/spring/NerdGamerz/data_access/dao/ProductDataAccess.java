package com.spring.NerdGamerz.data_access.dao;

import com.spring.NerdGamerz.model.Product;

import java.util.List;

public interface ProductDataAccess {
    public List<Product> getAllProducts();
    public Product findById(Integer id);
    public List<Product> findProductsByCategorieId(Integer id);
    public List<Product> findProductsByBrandId(Integer id);
    public Product update(Product p);
}

package com.spring.NerdGamerz.service;

import com.spring.NerdGamerz.data_access.dao.ProductDao;
import com.spring.NerdGamerz.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    private ProductDao dao;
    @Autowired
    public ProductService(ProductDao dao) {
        this.dao = dao;
    }

    public List<Product> getAllProducts(){
        return dao.getAllProducts();
    }

    public List<Product> getAllProductsFromACategorieId(Integer id){
        return dao.findProductsByCategorieId(id);
    }

    public Product getProductById(Integer id){
        return dao.findById(id);
    }
}

package com.spring.NerdGamerz;

import com.spring.NerdGamerz.data_access.dao.ProductDao;
import com.spring.NerdGamerz.model.Product;
import com.spring.NerdGamerz.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductDao dao;

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService(dao);
    }

    @Test
    void getAllProductsTest() {

        Product product1 = new Product();
        Product product2 = new Product();

        List<Product> products =
                Arrays.asList(product1, product2);

        when(dao.getAllProducts())
                .thenReturn(products);

        List<Product> result =
                productService.getAllProducts();

        assertEquals(
                products,
                result
        );
    }

    @Test
    void getAllProductsFromACategorieIdTest() {

        Integer categoryId = 1;

        Product product1 = new Product();
        Product product2 = new Product();

        List<Product> products =
                Arrays.asList(product1, product2);

        when(dao.findProductsByCategorieId(categoryId))
                .thenReturn(products);

        List<Product> result =
                productService.getAllProductsFromACategorieId(categoryId);

        assertEquals(
                products,
                result
        );
    }

    @Test
    void getProductByIdTest() {

        Integer productId = 1;

        Product product = new Product();
        product.setId(productId);

        when(dao.findById(productId))
                .thenReturn(product);

        Product result =
                productService.getProductById(productId);

        assertEquals(
                product,
                result
        );
    }

    @Test
    void getProductByIdNotFoundTest() {

        Integer productId = 999;

        when(dao.findById(productId))
                .thenReturn(null);

        Product result =
                productService.getProductById(productId);

        assertEquals(
                null,
                result
        );
    }
}
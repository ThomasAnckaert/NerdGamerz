package com.spring.NerdGamerz.data_access.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cart_line")
public class CartLineEntity {
    @Column
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @JoinColumn(name="product_id")
    @ManyToOne
    private ProductEntity product;
    @JoinColumn(name="cart_id")
    @ManyToOne
    private CartEntity cart;
    @Column
    private int stock;
    @Column
    private Double prix;

    public CartLineEntity(Integer id, ProductEntity product, CartEntity cart, int stock) {
        this.id = id;
        this.product = product;
        this.cart = cart;
        this.stock = stock;
        this.prix = stock * product.getPrix();
    }

    public CartLineEntity() {
        this.id = null;
        this.product = null;
        this.cart = null;
        this.stock = 0;
        this.prix = null;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public ProductEntity getProduct() {
        return product;
    }

    public void setProduct(ProductEntity product) {
        this.product = product;
    }

    public CartEntity getCart() {
        return cart;
    }

    public void setCart(CartEntity cart) {
        this.cart = cart;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Double getPrix() {
        return prix;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }
}
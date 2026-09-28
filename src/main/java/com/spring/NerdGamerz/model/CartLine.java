package com.spring.NerdGamerz.model;

public class CartLine {
    private Integer id;
    private int stock;
    private Double totalPriceLine;
    private Product product;
    private Cart cart;

    public CartLine(Integer id, int stock, Product product, Cart cart) {
        this.id = id;
        this.stock = stock;
        this.totalPriceLine = stock * product.getPrix();
        this.product = product;
        this.cart = cart;
    }

    public CartLine() {
        this.id = null;
        this.stock = 0;
        this.totalPriceLine = null;
        this.product = null;
        this.cart = null;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Double getTotalPriceLine() {
        return totalPriceLine;
    }

    public void setTotalPriceLine(Double totalPriceLine) {
        this.totalPriceLine = totalPriceLine;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }
}

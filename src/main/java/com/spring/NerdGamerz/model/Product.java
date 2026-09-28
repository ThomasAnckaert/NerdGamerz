package com.spring.NerdGamerz.model;

public class Product {
    private Integer id;
    private Double prix;
    private Integer stock;
    private Brand brand;
    private Categorie categorie;
    private Traduction description;
    private Traduction label;

    public Product(Integer id, Double prix, Integer stock, Brand brand, Categorie categorie, Traduction description, Traduction label) {
        this.id = id;
        this.prix = prix;
        this.stock = stock;
        this.brand = brand;
        this.categorie = categorie;
        this.description = description;
        this.label = label;
    }

    public Product() {
        this.id = null;
        this.prix = null;
        this.stock = null;
        this.brand = null;
        this.categorie = null;
        this.description = null;
        this.label = null;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getPrix() {
        return prix;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    public Traduction getDescription() {
        return description;
    }

    public void setDescription(Traduction description) {
        this.description = description;
    }

    public Traduction getLabel() {
        return label;
    }

    public void setLabel(Traduction label) {
        this.label = label;
    }
}

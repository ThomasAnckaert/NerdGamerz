package com.spring.NerdGamerz.data_access.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "produits")
public class ProductEntity {
    @Column
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @JoinColumn(name="traduction_id")
    @OneToOne
    private TraductionEntity traduction;
    @Column
    private Double prix;
    @Column
    private Integer stock;
    @JoinColumn(name="brand_id")
    @ManyToOne
    private BrandEntity brand;
    @JoinColumn(name="description_id")
    @OneToOne
    private TraductionEntity description;
    @JoinColumn(name="categorie_id")
    @ManyToOne
    private CategorieEntity categorie;

    public ProductEntity(Integer id, TraductionEntity traduction, Double prix, Integer stock, BrandEntity brand, TraductionEntity description, CategorieEntity categorie) {
        this.id = id;
        this.traduction = traduction;
        this.prix = prix;
        this.stock = stock;
        this.brand = brand;
        this.description = description;
        this.categorie = categorie;
    }

    public ProductEntity() {
        this.id = null;
        this.traduction = null;
        this.prix = null;
        this.stock = null;
        this.brand = null;
        this.description = null;
        this.categorie = null;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public TraductionEntity getTraduction() {
        return traduction;
    }

    public void setTraduction(TraductionEntity traduction) {
        this.traduction = traduction;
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

    public BrandEntity getBrand() {
        return brand;
    }

    public void setBrand(BrandEntity brand) {
        this.brand = brand;
    }

    public TraductionEntity getDescription() {
        return description;
    }

    public void setDescription(TraductionEntity description) {
        this.description = description;
    }

    public CategorieEntity getCategorie() {
        return categorie;
    }

    public void setCategorie(CategorieEntity categorie) {
        this.categorie = categorie;
    }
}
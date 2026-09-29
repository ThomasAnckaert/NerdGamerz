package com.spring.NerdGamerz.data_access.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "categories")
public class CategorieEntity {
    @Column
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @JoinColumn(name="traduction_id")
    @OneToOne
    private TraductionEntity traduction;


    public CategorieEntity(Integer id, TraductionEntity traduction) {
        this.id = id;
        this.traduction = traduction;
    }

    public CategorieEntity() {
        this(null, null);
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
}

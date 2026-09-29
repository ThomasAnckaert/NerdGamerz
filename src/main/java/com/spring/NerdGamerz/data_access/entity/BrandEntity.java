package com.spring.NerdGamerz.data_access.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "brands")
public class BrandEntity {
    @Column
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column
    private String label;

    public BrandEntity(Integer id, String label) {
        this.id = id;
        this.label = label;
    }

    public BrandEntity() {
        this(null, null);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }
}

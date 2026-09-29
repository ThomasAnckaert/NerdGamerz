package com.spring.NerdGamerz.data_access.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "promocode")
public class PromocodeEntity {
    @Column
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(unique = true)
    private String codeLabel;
    @Column
    private Double promotion;

    public PromocodeEntity(Integer id, String codeLabel, Double promotion) {
        this.id = id;
        this.codeLabel = codeLabel;
        this.promotion = promotion;
    }

    public PromocodeEntity() {
        this.id = null;
        this.codeLabel = null;
        this.promotion = null;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCode_label() {
        return codeLabel;
    }

    public void setCode_label(String code_label) {
        this.codeLabel = code_label;
    }

    public Double getPromotion() {
        return promotion;
    }

    public void setPromotion(Double promotion) {
        this.promotion = promotion;
    }
}

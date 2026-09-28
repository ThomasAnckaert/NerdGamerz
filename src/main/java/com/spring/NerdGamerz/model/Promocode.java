package com.spring.NerdGamerz.model;

public class Promocode {
    private Integer id;
    private String codeLabel;
    private Double promotion;

    public Promocode(Integer id, String codeLabel, Double promotion) {
        this.id = id;
        this.codeLabel = codeLabel;
        this.promotion = promotion;
    }

    public Promocode() {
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

    public String getCodeLabel() {
        return codeLabel;
    }

    public void setCodeLabel(String codeLabel) {
        this.codeLabel = codeLabel;
    }

    public Double getPromotion() {
        return promotion;
    }

    public void setPromotion(Double promotion) {
        this.promotion = promotion;
    }
}

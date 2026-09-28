package com.spring.NerdGamerz.model;

public class Categorie {
    private Integer id;
    private Traduction traduction;

    public Categorie(Integer id, Traduction traduction) {
        this.id = id;
        this.traduction = traduction;
    }

    public Categorie(){this.id = null; this.traduction = null;}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Traduction getTraduction() {
        return traduction;
    }

    public void setTraduction(Traduction traduction) {
        this.traduction = traduction;
    }
}

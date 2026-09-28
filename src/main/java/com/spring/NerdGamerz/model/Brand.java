package com.spring.NerdGamerz.model;

public class Brand {
    private Integer id;
    private String label;

    public Brand(Integer id, String label) {
        this.id = id;
        this.label = label;
    }

    public Brand(){this.id = null; this.label = null;}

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

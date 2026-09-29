package com.spring.NerdGamerz.data_access.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "traductions")
public class TraductionEntity {
    @Column
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column
    private String label_en;
    @Column
    private String label_fr;

    public TraductionEntity(Integer id, String label_en, String label_fr) {
        this.id = id;
        this.label_en = label_en;
        this.label_fr = label_fr;
    }

    public TraductionEntity() {
        this(null, null, null);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLabel_en() {
        return label_en;
    }

    public void setLabel_en(String label_en) {
        this.label_en = label_en;
    }

    public String getLabel_fr() {
        return label_fr;
    }

    public void setLabel_fr(String label_fr) {
        this.label_fr = label_fr;
    }
}

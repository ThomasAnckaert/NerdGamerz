package com.spring.NerdGamerz.data_access.entity;
import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name="authorities")
public class AuthorityEntity implements Serializable {
    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column
    private String authority;

    public AuthorityEntity(Integer id, String authority) {
        this.id = id;
        this.authority = authority;
    }

    public AuthorityEntity() {
        this.id = null;
        this.authority = null;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAuthority() {
        return authority;
    }

    public void setAuthority(String authority) {
        this.authority = authority;
    }
}

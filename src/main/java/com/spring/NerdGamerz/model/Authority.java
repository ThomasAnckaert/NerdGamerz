package com.spring.NerdGamerz.model;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;

public class Authority implements GrantedAuthority {
    private Integer id;
    private String authority;

    public Authority(Integer id, String authority) {
        this.id = id;
        this.authority = authority;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @Override
    public @Nullable String getAuthority() {
        return authority;
    }

    public void setAuthority(String authority) {
        this.authority = authority;
    }
}

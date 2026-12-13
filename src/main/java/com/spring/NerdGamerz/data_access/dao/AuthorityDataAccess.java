package com.spring.NerdGamerz.data_access.dao;
import com.spring.NerdGamerz.model.Authority;
import java.util.List;

public interface AuthorityDataAccess {
    public List<Authority> findAll();
}

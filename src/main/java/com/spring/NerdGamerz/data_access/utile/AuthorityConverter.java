package com.spring.NerdGamerz.data_access.utile;

import com.spring.NerdGamerz.data_access.entity.AuthorityEntity;
import com.spring.NerdGamerz.model.Authority;

import java.util.ArrayList;
import java.util.List;

public class AuthorityConverter {
    public Authority entityToModel(AuthorityEntity ent){
        if(ent != null){
            return new Authority(ent.getId(),ent.getAuthority());
        }
        return null;
    }
    public AuthorityEntity modelToEntity(Authority mod){
        if(mod != null){
            return new AuthorityEntity(mod.getId(),mod.getAuthority());
        }
        return null;
    }
    public List<Authority> entitiesToModels(List<AuthorityEntity> ents){
        if(ents == null){
            return null;
        }
        List<Authority> list = new ArrayList<>();
        for(AuthorityEntity ent : ents){
            list.add(this.entityToModel(ent));
        }
        return list;
    }
    public List<AuthorityEntity>  modelsToEntities(List<Authority> mods){
        if(mods == null){
            return null;
        }
        List<AuthorityEntity> list = new ArrayList<>();
        for(Authority mod : mods){
            list.add(this.modelToEntity(mod));
        }
        return list;
    }
}

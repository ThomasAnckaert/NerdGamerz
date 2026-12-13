package com.spring.NerdGamerz.data_access.utile;

import com.spring.NerdGamerz.data_access.entity.AuthorityEntity;
import com.spring.NerdGamerz.data_access.entity.UserEntity;
import com.spring.NerdGamerz.model.Authority;
import com.spring.NerdGamerz.model.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserConverter {

    public User returnModel(UserEntity ue){
        if(ue != null){
            User u = new User(ue.getFirstname(), ue.getLastname(), ue.getPassword(), ue.getPhone(), ue.getDeliveryAddress(), ue.getId(), ue.getEmail());
            if(ue.getAuthority() != null){
                u.setAuthorities(List.of(new Authority(ue.getAuthority().getId(), ue.getAuthority().getAuthority())));
            }
            return u;
        }
        return null;
    }

    public UserEntity returnEntity(User user){
        if(user != null){
            UserEntity ue = new UserEntity(user.getId(), user.getEmail(), user.getDeliveryAddress(), user.getPhone(), user.getPassword(), user.getLastname(), user.getFirstname());
            if(user.getAuthoritiesList() != null && !user.getAuthoritiesList().isEmpty()){
                Authority a = user.getAuthoritiesList().get(0);
                ue.setAuthority(new AuthorityEntity(a.getId(), a.getAuthority()));
            }
            return ue;
        }
        return null;
    }

    public List<User> returnModelList(List<UserEntity> ue){
        if(ue!= null){
            List<User> users = new ArrayList<>();
            for(UserEntity u : ue){
                users.add(this.returnModel(u));
            }

            return users;
        }
        return null;
    }

    public List<UserEntity> returnEntityList(List<User> ue){
        if(ue!= null){
            List<UserEntity> users = new ArrayList<>();
            for(User u : ue){
                users.add(this.returnEntity(u));
            }
            return users;
        }
        return null;
    }
}
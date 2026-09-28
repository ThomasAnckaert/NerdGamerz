package com.spring.NerdGamerz.data_access.utile;

import com.spring.NerdGamerz.data_access.entity.UserEntity;
import com.spring.NerdGamerz.model.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserConverter {

    public User returnModel(UserEntity ue){
        if(ue != null){
            return new User(ue.getFirstname(), ue.getLastname(), ue.getPassword(), ue.getPhone(), ue.getDeliveryAddress(), ue.getId(), ue.getEmail());
        }
        return null;
    }

    public UserEntity returnEntity(User user){
        if(user != null){
            return new UserEntity(user.getId(), user.getEmail(), user.getDeliveryAddress(), user.getPhone(), user.getPassword(), user.getLastname(), user.getFirstname());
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
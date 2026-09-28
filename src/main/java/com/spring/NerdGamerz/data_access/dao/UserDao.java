package com.spring.NerdGamerz.data_access.dao;

import com.spring.NerdGamerz.data_access.entity.UserEntity;
import com.spring.NerdGamerz.data_access.repository.UserRepository;
import com.spring.NerdGamerz.data_access.utile.UserConverter;
import com.spring.NerdGamerz.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserDao implements UserDataAccess{
    private UserRepository repo;
    private UserConverter converter;
    @PersistenceContext
    private EntityManager em;

    @Autowired
    public UserDao(UserRepository repo, UserConverter converter ) {
        this.repo = repo;
        this.converter = converter;
    }

    public List<User> getAllUsers(){
        return converter.returnModelList(repo.findAll());
    }

    public User createUser(User user){
        if(user.getId() != null){
            throw new IllegalArgumentException("user has an id");
        }
        UserEntity ue = repo.save(converter.returnEntity(user));
        em.refresh(ue);
        return converter.returnModel(ue);
    }

    public User findByEmail(String username){
        List<User> users = converter.returnModelList(repo.findAll());
        for(User u : users){
            if(u.getUsername().equals(username)) return u;
        }
        return null;
    }

    public User findById(Integer id){
        if(id == null){
            throw new RuntimeException("User id must be a value");
        }
        Optional<UserEntity> ue = repo.findById(id);
        if(ue.isEmpty()){
            throw new RuntimeException("User not found");
        }
        return converter.returnModel(ue.get());
    }

    public User editUser(User u){
        if(u.getId() == null){
            throw new IllegalArgumentException("No user with this id");
        }
        UserEntity ue = repo.save(converter.returnEntity(u));
        return converter.returnModel(ue);
    }

    public void deleteUser(Integer userId){
        if(userId == null){
            throw new IllegalArgumentException("No user with this id");
        }
        repo.deleteById(userId);
    }
}
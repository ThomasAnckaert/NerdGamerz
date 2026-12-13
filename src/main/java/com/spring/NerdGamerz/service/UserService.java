package com.spring.NerdGamerz.service;

import com.spring.NerdGamerz.data_access.dao.UserDao;
import com.spring.NerdGamerz.model.EditProfileForm;
import com.spring.NerdGamerz.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    private UserDao dao;
    private PasswordEncoder encoder;

    public UserService(UserDao dao, PasswordEncoder encoder) {
        this.dao = dao;
        this.encoder = encoder;
    }

    public List<User> getAllProcessors(){
        return dao.getAllUsers();
    }

    public void createUser(User user) throws Exception{
        if(dao.findByEmail(user.getEmail()) != null) throw new Exception("This e-mail is already used by another account");
        try {
            if(user.everythingIsFine()){
                user.setPassword(encoder.encode(user.getPassword()));
                dao.createUser(user);
            } else {
                throw new Exception("An unexpected error happened");
            }
        } catch(Exception e){
            throw new Exception(e.getMessage());
        }
    }

    public void updateUser(User u, EditProfileForm epf) throws Exception {
        if(epf.everythingIsFine()){
            if(!epf.getEmail().equals(u.getEmail())){
                if(dao.findByEmail(epf.getEmail()) != null) throw new Exception("This e-mail is already used by another account");
            }
            u.setFirstname(epf.getFirstname());
            u.setLastname(epf.getLastname());
            u.setEmail(epf.getEmail());
            u.setPassword(encoder.encode(epf.getPassword()));
            u.setPhone(epf.getPhone());
            u.setDeliveryAddress(epf.getDeliveryAddress());
            dao.editUser(u);
        } else {
            throw new Exception("Un unexpected error happened");
        }
    }

    public User findByEmail(String email){
        return dao.findByEmail(email);
    }

    public List<User> findAll(){
        return dao.getAllUsers();
    }

}

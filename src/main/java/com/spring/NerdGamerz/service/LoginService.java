package com.spring.NerdGamerz.service;

import com.spring.NerdGamerz.data_access.dao.UserDao;
import com.spring.NerdGamerz.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class LoginService implements UserDetailsService {
    private UserDao dao;

    @Autowired
    public LoginService(UserDao dao){
        this.dao = dao;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = dao.findByEmail(username);
        if(user != null) {
            return user;
        }
        return null;
    }
}

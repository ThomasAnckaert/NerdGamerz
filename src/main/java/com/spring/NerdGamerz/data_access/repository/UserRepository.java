package com.spring.NerdGamerz.data_access.repository;

import com.spring.NerdGamerz.data_access.entity.UserEntity;
import com.spring.NerdGamerz.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<UserEntity,Integer> {
    public List<User> findByEmail (String username);
}

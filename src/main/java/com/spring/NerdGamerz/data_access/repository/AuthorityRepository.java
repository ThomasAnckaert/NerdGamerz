package com.spring.NerdGamerz.data_access.repository;
import com.spring.NerdGamerz.data_access.entity.AuthorityEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorityRepository extends JpaRepository<AuthorityEntity,Integer> {
}

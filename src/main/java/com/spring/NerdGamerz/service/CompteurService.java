package com.spring.NerdGamerz.service;

import org.springframework.stereotype.Service;

@Service
public class CompteurService {

    public int increment(int nb){
        return nb + 1 ;
    }

}

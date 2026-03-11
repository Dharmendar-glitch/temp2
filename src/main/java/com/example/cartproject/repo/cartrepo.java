package com.example.cartproject.repo;

import com.example.cartproject.model.cartmodel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface cartrepo extends JpaRepository<cartmodel,Integer> {

}

package com.example.cartproject.service;

import com.example.cartproject.model.cartmodel;
import com.example.cartproject.repo.cartrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class cartservice {

    @Autowired
    private cartrepo list;

    // add
    public void add(cartmodel item) {
        list.save(item);
    }

    // get all
    public List<cartmodel> getall() {
        return list.findAll();
    }

    // get by id
    public cartmodel getid(int id) {
        return list.findById(id).orElseThrow(() -> new RuntimeException("not found"));
    }

    // update
    public cartmodel update(int id, cartmodel products) {

        cartmodel existing = list.findById(id)
                .orElseThrow(() -> new RuntimeException("not found"));

        existing.setRollno(products.getRollno());
        existing.setClassname(products.getClassname()); // added
        existing.setPhoneno(products.getPhoneno());
        existing.setAddress(products.getAddress());

        return list.save(existing);
    }
}
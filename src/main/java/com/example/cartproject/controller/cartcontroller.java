package com.example.cartproject.controller;

import com.example.cartproject.model.cartmodel;
import com.example.cartproject.service.cartservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
public class cartcontroller {
    @Autowired
    cartservice cartservice;

    @PostMapping("/add")
    String adding(@RequestBody cartmodel products){

        cartservice.add(products);
        return "add succesfully";
     }
    @PutMapping("/update/{id}")
    public ResponseEntity<cartmodel> update(@PathVariable int id, @RequestBody cartmodel products) {
        try {
            cartmodel updated = cartservice.update(id, products);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

      @GetMapping("/student/{id}")
     public ResponseEntity<cartmodel> getById(@PathVariable int id) {
         try {
             return ResponseEntity.ok(cartservice.getid(id));
         } catch (RuntimeException e) {
             return ResponseEntity.notFound().build();
         }
     }


    @GetMapping("/all")
    List<cartmodel> getting(){
       return cartservice.getall();
    }

}

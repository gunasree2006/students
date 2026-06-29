package org.example.students.controller;

import org.example.students.entity.v_entity;
import org.example.students.service.v_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
public class v_controller {
    @Autowired
    private v_service ser;

    public v_entity add(@RequestBody v_entity v){
        return ser.storedata(v);
    }
    @PostMapping("/add")
    @GetMapping("/getall")
    public List<v_entity> get(){
        return ser.getall();
    }

}

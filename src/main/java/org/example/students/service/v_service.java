package org.example.students.service;

import org.example.students.entity.v_entity;
import org.example.students.repo.v_repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class v_service {
    @Autowired
    private v_repo repo;
    private Object List;

    public v_entity storedata(v_entity v){
        if(v.getAge()>0){
            return repo.save(v);
        }
        return null;
    }
    public List<v_entity> getall(){
        return  repo.findAll();
    }
}

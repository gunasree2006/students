package org.example.students.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.example.students.entity.v_entity;

public interface v_repo extends JpaRepository<v_entity,Integer> {

}

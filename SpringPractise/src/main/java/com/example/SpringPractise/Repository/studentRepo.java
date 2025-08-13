package com.example.SpringPractise.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SpringPractise.Model.Demo;

@Repository
public interface studentRepo extends JpaRepository<Demo,Integer> {
    
}

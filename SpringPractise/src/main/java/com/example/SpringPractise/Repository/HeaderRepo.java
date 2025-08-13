package com.example.SpringPractise.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SpringPractise.Model.Header;

public interface HeaderRepo extends JpaRepository<Header,Long> {

    
}
package com.example.SpringPractise.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SpringPractise.Model.User;

public interface UserRepo extends JpaRepository<User,Long>{
    
}

package com.example.SpringPractise.Repository;

import com.example.SpringPractise.Model.Details;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DetailsRepo extends JpaRepository<Details, Long> {
    List<Details> findByHeaderId(Long headerId);
}               





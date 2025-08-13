package com.example.SpringPractise.DTO;

import java.util.List;

import lombok.Data;

@Data
public class HeaderRequest {
    private String user;
    private String title;
    private List<String> descriptions; 
}
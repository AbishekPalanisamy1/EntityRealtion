package com.example.SpringPractise.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringPractise.DTO.HeaderRequest;
import com.example.SpringPractise.Model.Header;
import com.example.SpringPractise.Service.FullDataService;

@RestController
@RequestMapping("/api")
public class FullController {

    @Autowired
    FullDataService fullDataService;
    
    @PostMapping("/data")
    public ResponseEntity<?> saveCompleteData(@RequestBody HeaderRequest request) {
        try {
            Header savedData = fullDataService.saveCompleteData(request);
            return ResponseEntity.ok(savedData);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error saving complete data: " + e.getMessage());
        }
    }
    @PutMapping("/data/{headerId}")
public ResponseEntity<?> updateCompleteData(
        @PathVariable Long headerId,
        @RequestBody HeaderRequest request) {
    try {
        Header updatedHeader = fullDataService.updateCompleteData(headerId, request);
        return ResponseEntity.ok(updatedHeader);
    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error updating complete data: " + e.getMessage());
    }
}

}

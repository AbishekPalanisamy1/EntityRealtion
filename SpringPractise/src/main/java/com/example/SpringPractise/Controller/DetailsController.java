package com.example.SpringPractise.Controller;

import com.example.SpringPractise.Model.Details;
import com.example.SpringPractise.Service.DetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/details")
public class DetailsController {

    @Autowired
    private DetailsService detailsService;

    @PostMapping("/header/{headerId}")
    public List<Details> createDetail(@PathVariable Long headerId, @RequestBody List<String> descriptions) {
        return detailsService.createDetail(descriptions, headerId);
    }

    @GetMapping
    public List<Details> getAllDetails() {
        return detailsService.getAllDetails();
    }

    @GetMapping("/header/{headerId}")
    public List<Details> getDetailsByHeaderId(@PathVariable Long headerId) {
        return detailsService.getDetailsByHeaderId(headerId);
    }

    @GetMapping("/{id}")
    public Details getDetailById(@PathVariable Long id) {
        return detailsService.getDetailById(id);
    }

    @PutMapping("/{headerId}")
    public ResponseEntity<List<Details>> updateDetails(
            @PathVariable Long headerId,
            @RequestBody List<String> descriptions) {

        List<Details> updatedDetails = detailsService.updateDetailsForHeader(headerId, descriptions);
        return ResponseEntity.ok(updatedDetails);
    }
}

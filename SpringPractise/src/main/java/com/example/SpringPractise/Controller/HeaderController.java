package com.example.SpringPractise.Controller;

import com.example.SpringPractise.Model.Header;
import com.example.SpringPractise.Service.HeaderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/headers")
public class HeaderController {

    @Autowired
    private HeaderService headerService;

    @PostMapping("/user/{userId}")
    public Header createHeader(@PathVariable Long userId, @RequestBody Header header) {
        return headerService.createHeader(header, userId);
    }

    @GetMapping
    public List<Header> getAllHeaders() {
        return headerService.getAllHeaders();
    }

    @GetMapping("/{id}")
    public Header getHeader(@PathVariable Long id) {
        return headerService.getHeaderWithDetails(id);
    }

    @PutMapping("/{id}")
    public Header updateHeader(@PathVariable Long id, @RequestBody Header header) {
        return headerService.updateHeader(id, header);
    }
    
}
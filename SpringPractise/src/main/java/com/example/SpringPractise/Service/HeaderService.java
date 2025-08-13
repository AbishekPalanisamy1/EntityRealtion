package com.example.SpringPractise.Service;

import com.example.SpringPractise.Model.Header;
import com.example.SpringPractise.Model.User;
import com.example.SpringPractise.Repository.HeaderRepo;
import com.example.SpringPractise.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HeaderService {

    @Autowired
    private HeaderRepo headerRepository;

    @Autowired
    private UserRepo userRepository;

    public Header createHeader(Header header, Long userId) {
        User user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            header.setUser(user);
            return headerRepository.save(header);
        }
        return null;
    }
    public Header updateHeader(Long id, Header headerDetails) {
        Optional<Header> header = headerRepository.findById(id);
        if (header.isPresent()) {
            Header existingHeader = header.get();
            existingHeader.setTitle(headerDetails.getTitle());
            return headerRepository.save(existingHeader);
        }
        return null;
    }

    public List<Header> getAllHeaders() {
        return headerRepository.findAll();
    }
     public Header getHeaderWithDetails(Long id) {
        return headerRepository.findById(id)
                .orElse(null);
    }

   
}
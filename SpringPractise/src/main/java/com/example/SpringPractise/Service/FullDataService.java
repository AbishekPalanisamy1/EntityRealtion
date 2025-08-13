package com.example.SpringPractise.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SpringPractise.DTO.HeaderRequest;
import com.example.SpringPractise.Model.Details;
import com.example.SpringPractise.Model.Header;
import com.example.SpringPractise.Model.User;
import com.example.SpringPractise.Repository.DetailsRepo;
import com.example.SpringPractise.Repository.HeaderRepo;
import com.example.SpringPractise.Repository.UserRepo;

@Service
public class FullDataService {

    @Autowired
    HeaderRepo headerRepository;

     @Autowired
    private UserRepo userRepository;
    
    @Autowired
    private DetailsRepo detailsRepository;

public Header saveCompleteData(HeaderRequest request) {
    User user = new User();
    user.setName(request.getUser());
    user = userRepository.save(user);

    Header header = new Header();
    header.setTitle(request.getTitle());
    header.setUser(user);
    Header savedHeader = headerRepository.save(header);

    List<Details> detailList = new ArrayList<>();
    if (request.getDescriptions() != null && !request.getDescriptions().isEmpty()) {
        for (String desc : request.getDescriptions()) {
            Details detail = new Details();
            detail.setDescription(desc);
            detail.setHeader(savedHeader);
            detailList.add(detailsRepository.save(detail));
        }
    }

    // detail.setDet(request.getDet()); // set det
    // detail.setHeader(savedHeader);

savedHeader.setDetails(detailList);

    return savedHeader;

}
public Header updateCompleteData(Long headerId, HeaderRequest request) {
    Header header = headerRepository.findById(headerId)
            .orElseThrow(() -> new RuntimeException("Header not found with id: " + headerId));

    if (request.getTitle() != null) {
        header.setTitle(request.getTitle());
    }

    if (request.getUser() != null && header.getUser() != null) {
        header.getUser().setName(request.getUser());
        userRepository.save(header.getUser());
    }

    List<Details> existingDetails = detailsRepository.findByHeaderId(headerId);

    if (request.getDescriptions() != null && !request.getDescriptions().isEmpty()) {
        for (int i = 0; i < request.getDescriptions().size(); i++) {
            String newDesc = request.getDescriptions().get(i);
            if (i < existingDetails.size()) {
                existingDetails.get(i).setDescription(newDesc);
                detailsRepository.save(existingDetails.get(i));
            } else {
                Details newDetail = new Details();
                newDetail.setDescription(newDesc);
                newDetail.setHeader(header);
                detailsRepository.save(newDetail);
            }
        }
    }

    return headerRepository.save(header);
}


    
}

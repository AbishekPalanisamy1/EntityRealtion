package com.example.SpringPractise.Service;

import com.example.SpringPractise.Model.Details;
import com.example.SpringPractise.Model.Header;
import com.example.SpringPractise.Repository.DetailsRepo;
import com.example.SpringPractise.Repository.HeaderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DetailsService {

    @Autowired
    private DetailsRepo detailsRepository;

    @Autowired
    private HeaderRepo headerRepository;

    public List<Details> createDetail(List<String> descriptions, Long headerId) {
        Header header = headerRepository.findById(headerId).orElse(null);
        if (header == null) {
            throw new RuntimeException("Header not found with id: " + headerId);
        }

        List<Details> detailsList = new ArrayList<>();
        for (String desc : descriptions) {
            Details detail = new Details();
            detail.setDescription(desc);
            detail.setHeader(header);
            detailsList.add(detailsRepository.save(detail));
        }
        return detailsList;
    }

    public Details getDetailById(Long id) {
        return detailsRepository.findById(id).orElse(null);
    }

    
    // public Details updateDetail(Long id, Details detailDetails) {
    //     Optional<Details> detail = detailsRepository.findById(id);
    //     if (detail.isPresent()) {
    //         Details existingDetail = detail.get();
    //         existingDetail.setDescription(detailDetails.getDescription());
    //         return detailsRepository.save(existingDetail);
    //     }
    //     return null;
    // }

    public List<Details> updateDetailsForHeader(Long headerId, List<String> descriptions) {
        Header header = headerRepository.findById(headerId)
                .orElseThrow(() -> new RuntimeException("Header not found with id: " + headerId));

        List<Details> existingDetails = detailsRepository.findByHeaderId(headerId);

        for (int i = 0; i < existingDetails.size() && i < descriptions.size(); i++) {
            existingDetails.get(i).setDescription(descriptions.get(i));
        }

        if (descriptions.size() > existingDetails.size()) {
            for (int i = existingDetails.size(); i < descriptions.size(); i++) {
                Details newDetail = new Details();
                newDetail.setDescription(descriptions.get(i));
                newDetail.setHeader(header);
                existingDetails.add(newDetail);
            }
        }

        return detailsRepository.saveAll(existingDetails);
    }

    public List<Details> getAllDetails() {
        return detailsRepository.findAll();
    }

    public List<Details> getDetailsByHeaderId(Long headerId) {
        return detailsRepository.findByHeaderId(headerId);
    }
}

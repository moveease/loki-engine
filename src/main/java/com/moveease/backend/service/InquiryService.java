package com.moveease.backend.service;

import com.moveease.backend.dto.InquiryRequest;
import com.moveease.backend.exception.ResourceNotFoundException;
import com.moveease.backend.model.Inquiry;
import com.moveease.backend.repository.InquiryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InquiryService {

    private final InquiryRepository inquiryRepository;

    public InquiryService(InquiryRepository inquiryRepository) {
        this.inquiryRepository = inquiryRepository;
    }

    public Inquiry createInquiry(InquiryRequest request) {
        Inquiry inquiry = new Inquiry();
        inquiry.setFullName(request.getFullName().trim());
        inquiry.setEmail(request.getEmail().trim());
        inquiry.setPhone(request.getPhone().trim());
        inquiry.setServiceType(request.getServiceType());
        inquiry.setFromLocation(request.getFromLocation());
        inquiry.setToLocation(request.getToLocation());
        inquiry.setMoveDate(request.getMoveDate());
        inquiry.setMessage(request.getMessage());
        return inquiryRepository.save(inquiry);
    }

    public List<Inquiry> getAllInquiries() {
        return inquiryRepository.findAll();
    }

    public Inquiry getInquiry(Long id) {
        return inquiryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inquiry not found with id " + id));
    }
}

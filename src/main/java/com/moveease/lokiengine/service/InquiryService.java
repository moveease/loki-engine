package com.moveease.lokiengine.service;

import com.moveease.lokiengine.dto.InquiryRequest;
import com.moveease.lokiengine.exception.ResourceNotFoundException;
import com.moveease.lokiengine.model.Inquiry;
import com.moveease.lokiengine.model.InquiryStatus;
import com.moveease.lokiengine.model.Quote;
import com.moveease.lokiengine.repository.InquiryRepository;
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
    public List<Inquiry> getInquiriesByEmail(String email) {
        return inquiryRepository.findByEmail(email);
    }

    public Inquiry updateStatus(Long inquiryId, InquiryStatus status) {

        Inquiry inquiry = inquiryRepository.findById(inquiryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inquiry not found"));

        inquiry.setStatus(status);

        return inquiryRepository.save(inquiry);
    }
    public Inquiry updateQuote(Long inquiryId, Quote quote) {

        Inquiry inquiry = inquiryRepository.findById(inquiryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inquiry not found"));

        inquiry.setQuote(quote);

        return inquiryRepository.save(inquiry);
    }

}

package com.moveease.lokiengine.dto;
import com.moveease.lokiengine.model.InquiryStatus;
public class UpdateInquiryStatusRequest {
    private InquiryStatus status;

    public InquiryStatus getStatus() {
        return status;
    }

    public void setStatus(InquiryStatus status) {
        this.status = status;
    }
}

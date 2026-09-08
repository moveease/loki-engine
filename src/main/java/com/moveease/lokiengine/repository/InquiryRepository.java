package com.moveease.lokiengine.repository;

import com.moveease.lokiengine.model.Inquiry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.moveease.lokiengine.model.User;
import java.util.Optional;
public interface InquiryRepository extends JpaRepository<Inquiry, Long> {
    List<Inquiry> findByEmail(String email);
}

package com.moveease.backend.service;

import com.moveease.backend.model.ServiceItem;
import com.moveease.backend.repository.ServiceItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceCatalogService {

    private final ServiceItemRepository serviceItemRepository;

    public ServiceCatalogService(ServiceItemRepository serviceItemRepository) {
        this.serviceItemRepository = serviceItemRepository;
    }

    public List<ServiceItem> getAllServices() {
        return serviceItemRepository.findAllByOrderByDisplayOrderAsc();
    }
}

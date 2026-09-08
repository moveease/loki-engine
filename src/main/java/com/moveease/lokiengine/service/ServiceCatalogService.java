package com.moveease.lokiengine.service;

import com.moveease.lokiengine.model.ServiceItem;
import com.moveease.lokiengine.repository.ServiceItemRepository;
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

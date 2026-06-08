package com.deliveryops.service;

import com.deliveryops.dto.DtoMapper;
import com.deliveryops.dto.StoreRequest;
import com.deliveryops.dto.StoreResponse;
import com.deliveryops.entity.Store;
import com.deliveryops.exception.ResourceNotFoundException;
import com.deliveryops.repository.StoreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StoreService {

    private final StoreRepository storeRepository;

    public List<StoreResponse> findAll() {
        return storeRepository.findAll().stream()
                .map(DtoMapper::toStoreResponse)
                .collect(Collectors.toList());
    }

    public StoreResponse findById(Long id) {
        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Store not found"));
        return DtoMapper.toStoreResponse(store);
    }

    public StoreResponse create(StoreRequest request) {
        Store store = new Store();
        store.setName(request.getName());
        store.setAddress(request.getAddress());
        store.setCity(request.getCity());
        return DtoMapper.toStoreResponse(storeRepository.save(store));
    }

    public StoreResponse update(Long id, StoreRequest request) {
        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Store not found"));
        store.setName(request.getName());
        store.setAddress(request.getAddress());
        store.setCity(request.getCity());
        return DtoMapper.toStoreResponse(storeRepository.save(store));
    }

    public void delete(Long id) {
        if (!storeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Store not found");
        }
        storeRepository.deleteById(id);
    }
}

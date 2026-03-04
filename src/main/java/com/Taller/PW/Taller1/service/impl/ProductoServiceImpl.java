package com.Taller.PW.Taller1.service.impl;

import com.Taller.PW.Taller1.dto.ProductoResponse;
import com.Taller.PW.Taller1.dto.CreateProductoRequest;
import com.Taller.PW.Taller1.dto.UpdateProductoRequest;
import com.Taller.PW.Taller1.entity.Producto;
import com.Taller.PW.Taller1.exception.ResourceNotFoundException;
import com.Taller.PW.Taller1.repository.ProductoRepository;
import com.Taller.PW.Taller1.service.ProductoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.List;
@Service
@Transactional
public class ProductoServiceImpl implements ProductoService {
    private final ProductoRepository repository;
    public ProductoServiceImpl(ProductoRepository repository) {
        this.repository = repository;
    }
    @Override
    public ProductoResponse create(CreateProductoRequest request) {
        Producto a = new Activity();
        a.setTitle(request.getTitle());
        a.setDescription(request.getDescription());
        a.setStatus(request.getStatus());
        a.setPriority(request.getPriority());
        a.setDueDate(request.getDueDate());
        Producto saved = repository.save(a);
        return toResponse(saved);
    }
    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponse> list() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }
    @Override
    @Transactional(readOnly = true)
    public ProductoResponse getById(Long id) {
        Producto a = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto " + id + " not found"));
        return toResponse(a);
    }
    @Override
    public ProductoResponse update(Long id, UpdateProductoRequest request) {
        Producto a = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto " + id + " not found"));
        a.setName(request.getName());
        a.setDescription(request.getDescription());
        if (request.getStatus() != null) {
            a.setStatus(request.getStatus());
            if (request.getStatus() != ProductoStatus.DONE) {
                a.setCompletedAt(null);
            }
        }
        if (request.getPriority() != null) {
            a.setPriority(request.getPriority());
        }
        a.setDueDate(request.getDueDate());
        return toResponse(repository.save(a));
    }
    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Producto " + id + " not found");
        }
        repository.deleteById(id);
    }
    @Override
    public ProductoResponse markDone(Long id) {
        Producto a = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto " + id + " not found"));
        a.setStatus(ProductoStatus.DONE);
        a.setCompletedAt(Instant.now());
        return toResponse(repository.save(a));
    }
    @Override
    public ProductoResponse changeStatus(Long id, String status) {
        Producto a = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto " + id + " not found"));
        ProductoStatus newStatus;
        try {
            newStatus = ProductoStatus.valueOf(status);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid status: " + status);
        }
        a.setStatus(newStatus);
        if (newStatus == ProductoStatus.DONE) {
            if (a.getCompletedAt() == null) a.setCompletedAt(Instant.now());
        } else {
            a.setCompletedAt(null);
        }
        return toResponse(repository.save(a));
    }
    private ProductoResponse toResponse(Producto a) {
        ProductoResponse r = new ProductoResponse();
        r.setId(a.getId());
        r.setName(a.getName());
        r.setDescription(a.getDescription());
        r.setPrice(a.getPrice);
        r.getStock(a.getStock)
        r.setDueDate(a.getDueDate());
        return r;
    }
}
package com.Taller.PW.Taller1.service;

import com.Taller.PW.Taller1.dto.ProductoResponse;
import com.Taller.PW.Taller1.dto.CreateProductoRequest;
import com.Taller.PW.Taller1.dto.UpdateProductoRequest;
import java.util.List;

public interface ProductoService {
    ProductoResponse create(CreateProductoRequest request);

    List<ProductoResponse> list();

    ProductoResponse getById(Long id);

    ProductoResponse update(Long id, UpdateProductoRequest request);

    void delete(Long id);

    ProductoResponse markDone(Long id);

    ProductoResponse changeStatus(Long id, String status);
}
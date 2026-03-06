package com.Taller.PW.Taller1.controller;

import com.Taller.PW.Taller1.dto.ProductoResponse;
import com.Taller.PW.Taller1.dto.CreateProductoRequest;
import com.Taller.PW.Taller1.dto.UpdateProductoRequest;
import com.Taller.PW.Taller1.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService service;
    public ProductoController(ProductoService service) {
        this.service = service;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductoResponse create(@Valid @RequestBody CreateProductoRequest request) {
        return service.create(request);
    }
    @GetMapping
    public List<ProductoResponse> list() {
        return service.list();
    }
    @GetMapping("/{id}")
    public ProductoResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }
    @PutMapping("/{id}")
    public ProductoResponse update(@PathVariable Long id, @Valid @RequestBody UpdateProductoRequest request){
        return service.update(id, request);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
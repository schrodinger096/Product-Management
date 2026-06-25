package com.product.crud.controller;

import com.product.crud.dto.ApiResponse;
import com.product.crud.dto.ProductDTO;
import com.product.crud.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping("/save")
    public ApiResponse<ProductDTO> create(@RequestBody ProductDTO dto) {
        return new ApiResponse<>("Product Created", service.createProduct(dto));
    }

    @GetMapping
    public ApiResponse<List<ProductDTO>> getAll() {
        return new ApiResponse<>("All Products", service.getAllProducts());
    }

    @GetMapping("/{id}")
    public ApiResponse<ProductDTO> getById(@PathVariable Long id) {
        return new ApiResponse<>("Product Found", service.getProductById(id));
    }

    @PutMapping("/{id}")
    public ApiResponse<ProductDTO> update(@PathVariable Long id, @RequestBody ProductDTO dto) {
        return new ApiResponse<>("Product Updated", service.updateProduct(id, dto));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id) {
        service.deleteProduct(id);
        return new ApiResponse<>("Deleted Successfully", "OK");
    }
}
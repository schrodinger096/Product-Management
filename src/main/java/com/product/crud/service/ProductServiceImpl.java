package com.product.crud.service;

import com.product.crud.dto.ProductDTO;
import com.product.crud.entity.Product;
import com.product.crud.repository.ProductRepository;
import com.product.crud.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProductDTO createProduct(ProductDTO dto) {
        Product product = new Product();
        product.setProductName(dto.getProductName());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
        product.setCategory(dto.getCategory());

        Product saved = repository.save(product);
        dto.setProductId(saved.getProductId());
        return dto;
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        return repository.findAll().stream().map(p -> {
            ProductDTO dto = new ProductDTO();
            dto.setProductId(p.getProductId());
            dto.setProductName(p.getProductName());
            dto.setPrice(p.getPrice());
            dto.setQuantity(p.getQuantity());
            dto.setCategory(p.getCategory());
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public ProductDTO getProductById(Long id) {
        Product p = repository.findById(id).orElseThrow();
        ProductDTO dto = new ProductDTO();
        dto.setProductId(p.getProductId());
        dto.setProductName(p.getProductName());
        dto.setPrice(p.getPrice());
        dto.setQuantity(p.getQuantity());
        dto.setCategory(p.getCategory());
        return dto;
    }

    @Override
    public ProductDTO updateProduct(Long id, ProductDTO dto) {
        Product p = repository.findById(id).orElseThrow();

        p.setProductName(dto.getProductName());
        p.setPrice(dto.getPrice());
        p.setQuantity(dto.getQuantity());
        p.setCategory(dto.getCategory());

        repository.save(p);
        return dto;
    }

    @Override
    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }
}
package com.shopsphere.service;

import com.shopsphere.entity.Product;
import com.shopsphere.exception.ProductNotFoundException;
import com.shopsphere.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product findById(UUID id) {
        Optional<Product> product = productRepository.findById(id);
        return product.orElseThrow(() -> new ProductNotFoundException("Unfortunately the product " + id + " is not available. Request you to go for other products"));
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product createProduct(Product product) {
        product.setId(UUID.randomUUID());
        return productRepository.save(product);
    }

    public Product updateProduct(UUID id, Product product) {
        Product selectedProduct = findById(id);

        selectedProduct.setName(product.getName());
        selectedProduct.setYear(product.getYear());
        selectedProduct.setPrice(product.getPrice());
        selectedProduct.setModel(product.getModel());
        return productRepository.save(selectedProduct);
    }

    public String removeProduct(UUID id){
        Product selectedProduct = findById(id);
        String productName = selectedProduct.getName();
        productRepository.delete(selectedProduct);
        return "Your product "+productName+" has been successfully deleted";
    }
}

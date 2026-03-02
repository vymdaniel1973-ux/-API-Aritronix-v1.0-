package com.tecnologia.aritronix.service;

import com.tecnologia.aritronix.model.Product;
import com.tecnologia.aritronix.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> listarTodos() {
        return productRepository.findAll();
    }

    public Product guardar(Product product) {
        return productRepository.save(product);
    }

    public void eliminar(Long id) {
        productRepository.deleteById(id);
    }

    public Product obtenerPorId(Long id) {
        return productRepository.findById(id).orElse(null);
    }
}
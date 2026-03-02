package com.tecnologia.aritronix.controller;

import com.tecnologia.aritronix.model.Product;
import com.tecnologia.aritronix.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin("*")
public class ProductAPIController {
    
    @Autowired
    private ProductService productoService;
    
    // GET todos los productos
    @GetMapping
    public List<Product> listar() {
        return productoService.listarTodos();
    }
    
    // GET producto por ID
    @GetMapping("/{id}")
    public Product obtenerPorId(@PathVariable Long id) {
        return productoService.obtenerPorId(id);
    }
    
    // POST crear producto
    @PostMapping
    public Product crear(@RequestBody Product producto) {
        return productoService.guardar(producto);
    }
    
    // PUT actualizar producto
    @PutMapping("/{id}")
    public Product actualizar(@PathVariable Long id, @RequestBody Product producto) {
        producto.setId(id);
        return productoService.guardar(producto);
    }
    
    // DELETE eliminar producto
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
    }
}
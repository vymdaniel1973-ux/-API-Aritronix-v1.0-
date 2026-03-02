package com.tecnologia.aritronix.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data

public class Product {
   
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // ID único del producto
    
    private String nombre; // Nombre del producto
    private Integer precio; // Precio en pesos
    private String imagen;  // Nombre del archivo de imagen
    private String descripcion; // Descripción del producto
    private String categoria;  // Categoría: audifonos, mouse, teclados
}

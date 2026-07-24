package com.TechAndes.E_commerce.dto;

import java.math.BigDecimal;

import lombok.Data;

// ========================================================================
// PUNTO DE EXPOSICIÓN (SUSTENTACIÓN):
// ¿Por qué usamos DTOs y no Entidades?
// 1. Para no exponer datos sensibles de la base de datos al exterior.
// 2. Para evitar problemas de "Recursividad Infinita" (StackOverflowError) 
//    al convertir a JSON las relaciones bidireccionales (ej. Cliente <-> Pedido).
// 3. Para separar cómo estructuramos los datos en la BD vs. cómo los necesita la App Móvil/Web.
// ========================================================================

@Data
public class ProductoDTO {
    private Long id;
    private String nombre;
    private BigDecimal precio;
    private Integer stock;
    private Long categoriaId;
    private String categoriaNombre;
}

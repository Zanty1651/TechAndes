package com.TechAndes.E_commerce.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class LineaPedidoDTO {
    private Long id;
    private Long productoId;
    private String productoNombre;
    private Integer cantidad;
    private BigDecimal precioUnitario;
}

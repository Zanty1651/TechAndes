package com.TechAndes.E_commerce.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PedidoDTO {
    private Long id;
    
    @NotNull(message = "El ID del cliente es obligatorio")
    private Long clienteId;
    
    private LocalDateTime fechaCreacion;
    private String estado;
    private BigDecimal total;
    
    @NotEmpty(message = "El pedido debe tener al menos una línea")
    @Valid // Propaga la validación hacia adentro de la lista
    private List<LineaPedidoDTO> lineas;
}

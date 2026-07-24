package com.TechAndes.E_commerce.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class PedidoDTO {
    private Long id;
    private Long clienteId;
    private LocalDateTime fechaCreacion;
    private String estado;
    private BigDecimal total;
    private List<LineaPedidoDTO> lineas;
}

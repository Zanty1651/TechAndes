package com.TechAndes.E_commerce.mapper;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.TechAndes.E_commerce.dto.LineaPedidoDTO;
import com.TechAndes.E_commerce.dto.PedidoDTO;
import com.TechAndes.E_commerce.entity.LineaPedido;
import com.TechAndes.E_commerce.entity.Pedido;

@Component
public class PedidoMapper {

    public PedidoDTO toDTO(Pedido entity) {
        if (entity == null) return null;
        PedidoDTO dto = new PedidoDTO();
        dto.setId(entity.getId());
        dto.setFechaCreacion(entity.getFechaCreacion());
        dto.setEstado(entity.getEstado());
        dto.setTotal(entity.getTotal());
        
        if (entity.getCliente() != null) {
            dto.setClienteId(entity.getCliente().getId());
        }

        if (entity.getLineasPedido() != null) {
            dto.setLineas(entity.getLineasPedido().stream()
                    .map(this::toLineaDTO)
                    .collect(Collectors.toList()));
        }
        return dto;
    }

    private LineaPedidoDTO toLineaDTO(LineaPedido entity) {
        LineaPedidoDTO dto = new LineaPedidoDTO();
        dto.setId(entity.getId());
        dto.setCantidad(entity.getCantidad());
        dto.setPrecioUnitario(entity.getPrecioUnitario());
        
        if (entity.getProducto() != null) {
            dto.setProductoId(entity.getProducto().getId());
            dto.setProductoNombre(entity.getProducto().getNombre());
        }
        return dto;
    }
}

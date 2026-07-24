package com.TechAndes.E_commerce.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.TechAndes.E_commerce.dto.LineaPedidoDTO;
import com.TechAndes.E_commerce.dto.PedidoDTO;
import com.TechAndes.E_commerce.entity.Cliente;
import com.TechAndes.E_commerce.entity.LineaPedido;
import com.TechAndes.E_commerce.entity.Pedido;
import com.TechAndes.E_commerce.entity.Producto;
import com.TechAndes.E_commerce.exception.BadRequestException;
import com.TechAndes.E_commerce.exception.ResourceNotFoundException;
import com.TechAndes.E_commerce.mapper.PedidoMapper;
import com.TechAndes.E_commerce.repository.ClienteRepository;
import com.TechAndes.E_commerce.repository.PedidoRepository;
import com.TechAndes.E_commerce.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

/**
 * Servicio que gestiona la lógica de negocio para los Pedidos.
 * Se encarga de la orquestación entre repositorios, validación de stock
 * y cálculos de precios.
 */

@Service
@RequiredArgsConstructor
public class PedidoService {

        /**
     * Crea un nuevo pedido procesando sus líneas, validando stock disponible
     * y calculando el total a pagar. Resta automáticamente el stock del inventario.
     *
     * @param pedidoDTO objeto con los datos del cliente y los productos a comprar
     * @return el pedido guardado con su ID generado y total calculado
     * @throws ResourceNotFoundException si el cliente o algún producto no existe
     * @throws BadRequestException si el pedido no tiene líneas o el stock es insuficiente
     */

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;
    private final PedidoMapper pedidoMapper;

    @Transactional(readOnly = true)
    public List<PedidoDTO> findAll() {
        return pedidoRepository.findAll().stream()
                .map(pedidoMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PedidoDTO findById(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con ID: " + id));
        return pedidoMapper.toDTO(pedido);
    }


    // ========================================================================
    // PUNTO DE EXPOSICIÓN (SUSTENTACIÓN):
    // Usamos @Transactional para garantizar las propiedades ACID de la Base de Datos.
    // Si estamos guardando 5 productos y en el 4to ocurre un error (ej. falta de stock),
    // Spring Boot hará un "Rollback" automático y NO guardará nada del pedido.
    // Esto evita inconsistencias graves (como cobrar sin tener inventario).
    // ========================================================================

    @Transactional
    public PedidoDTO create(PedidoDTO pedidoDTO) {
        
        // 1. Validar que el cliente exista

        Cliente cliente = clienteRepository.findById(pedidoDTO.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + pedidoDTO.getClienteId()));

        if (pedidoDTO.getLineas() == null || pedidoDTO.getLineas().isEmpty()) {
            throw new BadRequestException("El pedido debe tener al menos una línea (un producto).");
        }

        // 2. Inicializar el Pedido
        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setEstado("PENDIENTE");
        pedido.setLineasPedido(new ArrayList<>());
        
        BigDecimal total = BigDecimal.ZERO;

        // 3. Procesar cada línea de pedido
        for (LineaPedidoDTO lineaDTO : pedidoDTO.getLineas()) {

            // ... validación de stock ...
            // ========================================================================
            // PUNTO DE EXPOSICIÓN (SUSTENTACIÓN):
            // Al hacer setStock(), JPA detecta automáticamente que la entidad cambió 
            // (esto se llama 'Dirty Checking'). Al terminar el @Transactional, JPA 
            // lanza el UPDATE en la BD automáticamente sin que tengamos que hacer .save().
            // ========================================================================

            Producto producto = productoRepository.findById(lineaDTO.getProductoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con ID: " + lineaDTO.getProductoId()));

            // Validar stock disponible
            if (producto.getStock() < lineaDTO.getCantidad()) {
                throw new BadRequestException("Stock insuficiente para el producto: " + producto.getNombre());
            }

            // Descontar stock (JPA actualizará la base de datos mágicamente al hacer commit de la transacción)
            producto.setStock(producto.getStock() - lineaDTO.getCantidad());

            // Crear la línea y asociarla
            LineaPedido linea = new LineaPedido();
            linea.setPedido(pedido);
            linea.setProducto(producto);
            linea.setCantidad(lineaDTO.getCantidad());

            // ========================================================================
            // PUNTO DE EXPOSICIÓN (SUSTENTACIÓN):
            // Congelamos el precio en la Línea de Pedido. Así, si el producto sube 
            // de precio mañana, el historial de este pedido mantendrá el precio exacto 
            // al que el cliente lo compró hoy.
            // ========================================================================
            
            linea.setPrecioUnitario(producto.getPrecio());

            // Calcular el subtotal y sumarlo al total general del pedido
            BigDecimal subtotal = producto.getPrecio().multiply(BigDecimal.valueOf(lineaDTO.getCantidad()));
            total = total.add(subtotal);

            pedido.getLineasPedido().add(linea);
        }

        pedido.setTotal(total);

        // 4. Guardar todo en cascada
        Pedido savedPedido = pedidoRepository.save(pedido);
        return pedidoMapper.toDTO(savedPedido);
    }
}

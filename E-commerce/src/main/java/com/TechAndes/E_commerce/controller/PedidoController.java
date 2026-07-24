package com.TechAndes.E_commerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.TechAndes.E_commerce.dto.PedidoDTO;
import com.TechAndes.E_commerce.service.PedidoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST que expone los endpoints para la gestión de Pedidos.
 * Proporciona acceso a través de la ruta base "/api/pedidos".
 */

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {


        /**
     * Endpoint para crear un nuevo pedido en el sistema.
     * Requiere que el cuerpo de la petición cumpla con las validaciones de {@link PedidoDTO}.
     *
     * @param pedidoDTO el cuerpo de la petición en formato JSON
     * @return una respuesta HTTP 201 (Created) con el pedido creado
     */
    
    private final PedidoService pedidoService;

    @GetMapping
    public ResponseEntity<List<PedidoDTO>> getAll() {
        return ResponseEntity.ok(pedidoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.findById(id));
    }

    // ========================================================================
    // PUNTO DE EXPOSICIÓN (SUSTENTACIÓN):
    // Aquí usamos @Valid para que Spring verifique que el JSON entrante cumple 
    // con las reglas de Jakarta Validation de nuestro DTO (@NotBlank, @NotNull) 
    // ANTES de entrar al método.
    // Además, devolvemos HttpStatus.CREATED (201), que es la mejor práctica REST 
    // cuando se crea un nuevo recurso.
    // ========================================================================

   @PostMapping
    public ResponseEntity<PedidoDTO> create(@Valid @RequestBody PedidoDTO pedidoDTO) {
        PedidoDTO created = pedidoService.create(pedidoDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
}

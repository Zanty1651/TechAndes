package com.TechAndes.E_commerce.service;

import com.TechAndes.E_commerce.dto.ClienteDTO;
import com.TechAndes.E_commerce.entity.Cliente;
import com.TechAndes.E_commerce.exception.BadRequestException;
import com.TechAndes.E_commerce.exception.ResourceNotFoundException;
import com.TechAndes.E_commerce.mapper.ClienteMapper;
import com.TechAndes.E_commerce.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    @Transactional(readOnly = true)
    public List<ClienteDTO> findAll() {
        return clienteRepository.findAll().stream()
                .map(clienteMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ClienteDTO findById(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + id));
        return clienteMapper.toDTO(cliente);
    }

    @Transactional
    public ClienteDTO save(ClienteDTO clienteDTO) {
        // Regla de negocio: Validar email duplicado
        if (clienteDTO.getEmail() != null && clienteRepository.existsByEmail(clienteDTO.getEmail())) {
            throw new BadRequestException("Ya existe un cliente registrado con el correo: " + clienteDTO.getEmail());
        }
        
        Cliente cliente = clienteMapper.toEntity(clienteDTO);
        Cliente savedCliente = clienteRepository.save(cliente);
        return clienteMapper.toDTO(savedCliente);
    }
}

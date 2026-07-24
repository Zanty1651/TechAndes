package com.TechAndes.E_commerce.mapper;

import org.springframework.stereotype.Component;

import com.TechAndes.E_commerce.dto.ClienteDTO;
import com.TechAndes.E_commerce.entity.Cliente;

@Component
public class ClienteMapper {
    
    public ClienteDTO toDTO(Cliente entity) {
        if (entity == null) return null;
        ClienteDTO dto = new ClienteDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setApellido(entity.getApellido());
        dto.setEmail(entity.getEmail());
        dto.setTelefono(entity.getTelefono());
        dto.setDireccion(entity.getDireccion());
        return dto;
    }

    public Cliente toEntity(ClienteDTO dto) {
        if (dto == null) return null;
        Cliente entity = new Cliente();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setApellido(dto.getApellido());
        entity.setEmail(dto.getEmail());
        entity.setTelefono(dto.getTelefono());
        entity.setDireccion(dto.getDireccion());
        return entity;
    }
}

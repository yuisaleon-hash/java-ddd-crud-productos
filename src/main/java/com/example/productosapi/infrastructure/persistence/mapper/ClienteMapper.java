package com.example.productosapi.infrastructure.persistence.mapper;

import com.example.productosapi.domain.model.Cliente;
import com.example.productosapi.infrastructure.persistence.entity.ClienteEntity;

public class ClienteMapper {

    public static Cliente toDomain(ClienteEntity entity) {
        if (entity == null) return null;
        return new Cliente(
                entity.getId(),
                entity.getNombre(),
                entity.getApellido(),
                entity.getEmail(),
                entity.getTelefono(),
                entity.getFechaRegistro()
        );
    }

    public static ClienteEntity toEntity(Cliente domain) {
        if (domain == null) return null;
        ClienteEntity entity = new ClienteEntity();
        entity.setId(domain.getId());
        entity.setNombre(domain.getNombre());
        entity.setApellido(domain.getApellido());
        entity.setEmail(domain.getEmail());
        entity.setTelefono(domain.getTelefono());
        entity.setFechaRegistro(domain.getFechaRegistro());
        return entity;
    }
}
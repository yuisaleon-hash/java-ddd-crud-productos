package com.example.productosapi.domain.service;

import com.example.productosapi.domain.exception.ClienteNotFoundException;
import com.example.productosapi.domain.model.Cliente;
import com.example.productosapi.domain.repository.ClienteRepository;

public class ClienteDomainService {

    private final ClienteRepository clienteRepository;

    public ClienteDomainService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public void validarEmailUnico(String email) {
        if (clienteRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Ya existe un cliente con el email: " + email);
        }
    }

    public Cliente obtenerClienteOFallar(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException(id));
    }
}
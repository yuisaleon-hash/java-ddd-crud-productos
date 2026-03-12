package com.example.productosapi.application.usecase;
import com.example.productosapi.domain.model.Cliente;      // ← falta este
import com.example.productosapi.domain.repository.ClienteRepository;

import java.util.List;

public class ClienteListUseCase {

    private final ClienteRepository clienteRepository;

    public ClienteListUseCase(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> execute() {
        return clienteRepository.findAll();
    }
}
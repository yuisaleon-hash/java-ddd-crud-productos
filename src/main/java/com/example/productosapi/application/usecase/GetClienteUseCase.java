package com.example.productosapi.application.usecase;
import com.example.productosapi.domain.repository.ClienteRepository;
import com.example.productosapi.domain.model.Cliente;
import com.example.productosapi.domain.service.ClienteDomainService;

public class GetClienteUseCase {

    private final ClienteDomainService clienteDomainService;

    public GetClienteUseCase(ClienteDomainService clienteDomainService) {
        this.clienteDomainService = clienteDomainService;
    }

    public Cliente execute(Long id) {
        return clienteDomainService.obtenerClienteOFallar(id);
    }
}
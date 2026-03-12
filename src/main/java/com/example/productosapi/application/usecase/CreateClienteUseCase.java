package com.example.productosapi.application.usecase;

import com.example.productosapi.domain.model.Cliente;
import com.example.productosapi.domain.repository.ClienteRepository;
import com.example.productosapi.domain.service.ClienteDomainService;

import java.time.LocalDateTime;

public class CreateClienteUseCase {

    private final ClienteRepository clienteRepository;
    private final ClienteDomainService clienteDomainService;

    public CreateClienteUseCase(ClienteRepository clienteRepository,
                                ClienteDomainService clienteDomainService) {
        this.clienteRepository = clienteRepository;
        this.clienteDomainService = clienteDomainService;
    }

    public Cliente execute(String nombre, String apellido, String email, String telefono) {
        clienteDomainService.validarEmailUnico(email);

        Cliente cliente = new Cliente();
        cliente.setNombre(nombre);
        cliente.setApellido(apellido);
        cliente.setEmail(email);
        cliente.setTelefono(telefono);
        cliente.setFechaRegistro(LocalDateTime.now());

        return clienteRepository.save(cliente);
    }
}
package com.example.productosapi.application.usecase;
import com.example.productosapi.domain.repository.ClienteRepository;
import com.example.productosapi.domain.model.Cliente;
import com.example.productosapi.domain.service.ClienteDomainService;

public class UpdateClienteUseCase {

    private final ClienteRepository clienteRepository;
    private final ClienteDomainService clienteDomainService;

    public UpdateClienteUseCase(ClienteRepository clienteRepository,
                                ClienteDomainService clienteDomainService) {
        this.clienteRepository = clienteRepository;
        this.clienteDomainService = clienteDomainService;
    }

    public Cliente execute(Long id, String nombre, String apellido,
                           String email, String telefono) {
        Cliente cliente = clienteDomainService.obtenerClienteOFallar(id);

        if (!cliente.getEmail().equals(email)) {
            clienteDomainService.validarEmailUnico(email);
        }

        cliente.setNombre(nombre);
        cliente.setApellido(apellido);
        cliente.setEmail(email);
        cliente.setTelefono(telefono);

        return clienteRepository.save(cliente);
    }
}
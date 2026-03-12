package com.example.productosapi.application.usecase;
import com.example.productosapi.domain.repository.ClienteRepository;
import com.example.productosapi.domain.model.Cliente;
import com.example.productosapi.domain.service.ClienteDomainService;

public class DeleteClienteUseCase {

    private final ClienteRepository clienteRepository;
    private final ClienteDomainService clienteDomainService;

    public DeleteClienteUseCase(ClienteRepository clienteRepository,
                                ClienteDomainService clienteDomainService) {
        this.clienteRepository = clienteRepository;
        this.clienteDomainService = clienteDomainService;
    }

    public void execute(Long id) {
        clienteDomainService.obtenerClienteOFallar(id);
        clienteRepository.deleteById(id);
    }
}

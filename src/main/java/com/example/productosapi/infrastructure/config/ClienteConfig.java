package com.example.productosapi.infrastructure.config;

import com.example.productosapi.application.usecase.*;
import com.example.productosapi.domain.repository.ClienteRepository;
import com.example.productosapi.domain.service.ClienteDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ClienteConfig {

    @Bean
    public ClienteDomainService clienteDomainService(ClienteRepository clienteRepository) {
        return new ClienteDomainService(clienteRepository);
    }

    @Bean
    public CreateClienteUseCase createClienteUseCase(ClienteRepository clienteRepository,
                                                     ClienteDomainService clienteDomainService) {
        return new CreateClienteUseCase(clienteRepository, clienteDomainService);
    }

    @Bean
    public GetClienteUseCase getClienteUseCase(ClienteDomainService clienteDomainService) {
        return new GetClienteUseCase(clienteDomainService);
    }

    @Bean
    public UpdateClienteUseCase updateClienteUseCase(ClienteRepository clienteRepository,
                                                     ClienteDomainService clienteDomainService) {
        return new UpdateClienteUseCase(clienteRepository, clienteDomainService);
    }

    @Bean
    public DeleteClienteUseCase deleteClienteUseCase(ClienteRepository clienteRepository,
                                                     ClienteDomainService clienteDomainService) {
        return new DeleteClienteUseCase(clienteRepository, clienteDomainService);
    }

    @Bean
    public ClienteListUseCase clienteListUseCase(ClienteRepository clienteRepository) {
        return new ClienteListUseCase(clienteRepository);
    }
}
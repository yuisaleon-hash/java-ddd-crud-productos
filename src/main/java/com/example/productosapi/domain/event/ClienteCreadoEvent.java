package com.example.productosapi.domain.model;
import com.example.productosapi.domain.repository.ClienteRepository;
import java.time.LocalDateTime;

public class ClienteCreadoEvent {

    private final Long clienteId;
    private final String email;
    private final LocalDateTime ocurridoEn;

    public ClienteCreadoEvent(Long clienteId, String email) {
        this.clienteId = clienteId;
        this.email = email;
        this.ocurridoEn = LocalDateTime.now();
    }

    public Long getClienteId() { return clienteId; }
    public String getEmail() { return email; }
    public LocalDateTime getOcurridoEn() { return ocurridoEn; }
}
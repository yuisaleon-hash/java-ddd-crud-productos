package com.example.productosapi.domain.repository;
import com.example.productosapi.domain.model.Cliente;
import java.util.List;
import java.util.Optional;
public interface ClienteRepository {

    Cliente save(Cliente cliente);
    Optional<Cliente> findById(Long id);
    List<Cliente> findAll();
    void deleteById(Long id);
    boolean existsByEmail(String email);
}
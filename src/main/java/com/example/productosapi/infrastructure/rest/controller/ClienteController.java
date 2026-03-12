package com.example.productosapi.infrastructure.rest.controller;
import com.example.productosapi.application.usecase.*;
import com.example.productosapi.domain.model.Cliente;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final CreateClienteUseCase createClienteUseCase;
    private final GetClienteUseCase getClienteUseCase;
    private final UpdateClienteUseCase updateClienteUseCase;
    private final DeleteClienteUseCase deleteClienteUseCase;
    private final ClienteListUseCase clienteListUseCase;

    public ClienteController(CreateClienteUseCase createClienteUseCase,
                             GetClienteUseCase getClienteUseCase,
                             UpdateClienteUseCase updateClienteUseCase,
                             DeleteClienteUseCase deleteClienteUseCase,
                             ClienteListUseCase clienteListUseCase) {
        this.createClienteUseCase = createClienteUseCase;
        this.getClienteUseCase = getClienteUseCase;
        this.updateClienteUseCase = updateClienteUseCase;
        this.deleteClienteUseCase = deleteClienteUseCase;
        this.clienteListUseCase = clienteListUseCase;
    }

    @PostMapping
    public ResponseEntity<Cliente> crear(@RequestBody ClienteRequest request) {
        Cliente cliente = createClienteUseCase.execute(
                request.getNombre(), request.getApellido(),
                request.getEmail(), request.getTelefono()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(cliente);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(getClienteUseCase.execute(id));
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> listar() {
        return ResponseEntity.ok(clienteListUseCase.execute());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Long id,
                                              @RequestBody ClienteRequest request) {
        Cliente cliente = updateClienteUseCase.execute(
                id, request.getNombre(), request.getApellido(),
                request.getEmail(), request.getTelefono()
        );
        return ResponseEntity.ok(cliente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        deleteClienteUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }

    public static class ClienteRequest {
        private String nombre;
        private String apellido;
        private String email;
        private String telefono;

        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public String getApellido() { return apellido; }
        public void setApellido(String apellido) { this.apellido = apellido; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getTelefono() { return telefono; }
        public void setTelefono(String telefono) { this.telefono = telefono; }
    }
}
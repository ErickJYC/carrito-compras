package ec.edu.ups.carrito.controllers;

import ec.edu.ups.carrito.dto.ClienteDTORequest;
import ec.edu.ups.carrito.dto.ClienteDTOResponse;
import ec.edu.ups.carrito.services.ClienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cliente")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    // Registrar cliente
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ClienteDTOResponse> save(
            @RequestBody ClienteDTORequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.save(request));
    }

    // Buscar cliente por identificacion
    @GetMapping("/{identificacion}")
    public ResponseEntity<ClienteDTOResponse> findById(
            @PathVariable String identificacion) {

        return ResponseEntity.ok(service.findById(identificacion));
    }

    // Listar todos los clientes
    @GetMapping
    public ResponseEntity<List<ClienteDTOResponse>> findAll() {

        return ResponseEntity.ok(service.findAll());
    }

    // Buscar por nombres o apellidos
    @GetMapping("/buscar")
    public ResponseEntity<List<ClienteDTOResponse>> findByNombre(
            @RequestParam String texto) {

        return ResponseEntity.ok(service.findByNombre(texto));
    }

    // Actualizar cliente
    @PutMapping("/{identificacion}")
    public ResponseEntity<Void> update(
            @PathVariable String identificacion,
            @RequestBody ClienteDTORequest request) {

        service.update(identificacion, request);

        return ResponseEntity.noContent().build();
    }
}
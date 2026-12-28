package ec.edu.ups.carrito.controllers;

import ec.edu.ups.carrito.dto.*;
import ec.edu.ups.carrito.services.CarritoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/carrito")
public class CarritoController {

    private final CarritoService service;

    public CarritoController(CarritoService service) {
        this.service = service;
    }

    // Crear carrito
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CarritoDTOResponse> save(
            @RequestBody CarritoDTORequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.save(request));
    }

    // Buscar carrito por ID
    @GetMapping("/{id}")
    public ResponseEntity<CarritoDTOResponse> findById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(service.findById(id));
    }

    // Listar todos los carritos
    @GetMapping
    public ResponseEntity<List<CarritoDTOResponse>> findAll() {

        return ResponseEntity.ok(service.findAll());
    }

    // Consultar carritos de un cliente
    @GetMapping("/cliente/{identificacion}")
    public ResponseEntity<List<CarritoDTOResponse>> findByCliente(
            @PathVariable String identificacion) {

        return ResponseEntity.ok(
                service.findByCliente(identificacion));
    }

    // Agregar producto a un carrito
    @PostMapping("/{carritoId}/productos")
    public ResponseEntity<DetalleCarritoDTOResponse> addProduct(
            @PathVariable Integer carritoId,
            @RequestBody DetalleCarritoDTORequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.addProduct(carritoId, request));
    }

    // Actualizar cantidad de un producto
    @PutMapping("/{carritoId}/productos/{productoCodigo}")
    public ResponseEntity<Void> updateCantidad(
            @PathVariable Integer carritoId,
            @PathVariable String productoCodigo,
            @RequestBody ActualizarCantidadDTORequest request) {

        service.updateCantidad(carritoId, productoCodigo, request);

        return ResponseEntity.noContent().build();
    }

    // Consultar productos de un carrito
    @GetMapping("/{carritoId}/productos")
    public ResponseEntity<List<DetalleCarritoDTOResponse>> findProductos(
            @PathVariable Integer carritoId) {

        return ResponseEntity.ok(
                service.findProductos(carritoId));
    }
}
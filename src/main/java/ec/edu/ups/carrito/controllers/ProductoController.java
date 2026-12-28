package ec.edu.ups.carrito.controllers;

import ec.edu.ups.carrito.dto.ProductoDTORequest;
import ec.edu.ups.carrito.dto.ProductoDTOResponse;
import ec.edu.ups.carrito.services.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/producto")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    // Registrar producto
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ProductoDTOResponse> save(
            @RequestBody ProductoDTORequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.save(request));
    }

    // Buscar producto por codigo
    @GetMapping("/{codigo}")
    public ResponseEntity<ProductoDTOResponse> findById(
            @PathVariable String codigo) {

        return ResponseEntity.ok(service.findById(codigo));
    }

    // Listar todos los productos
    @GetMapping
    public ResponseEntity<List<ProductoDTOResponse>> findAll() {

        return ResponseEntity.ok(service.findAll());
    }

    // Buscar productos por nombre
    @GetMapping("/buscar")
    public ResponseEntity<List<ProductoDTOResponse>> findByNombre(
            @RequestParam String nombre) {

        return ResponseEntity.ok(service.findByNombre(nombre));
    }

    // Buscar productos por rango de precios
    @GetMapping("/precio")
    public ResponseEntity<List<ProductoDTOResponse>> findByPrecio(
            @RequestParam Double minimo,
            @RequestParam Double maximo) {

        return ResponseEntity.ok(
                service.findByPrecio(minimo, maximo));
    }

    // Actualizar producto
    @PutMapping("/{codigo}")
    public ResponseEntity<Void> update(
            @PathVariable String codigo,
            @RequestBody ProductoDTORequest request) {

        service.update(codigo, request);

        return ResponseEntity.noContent().build();
    }
}
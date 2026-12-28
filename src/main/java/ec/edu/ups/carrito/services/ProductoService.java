package ec.edu.ups.carrito.services;

import ec.edu.ups.carrito.dto.ProductoDTORequest;
import ec.edu.ups.carrito.dto.ProductoDTOResponse;
import ec.edu.ups.carrito.exceptions.NotFoundException;
import ec.edu.ups.carrito.models.Producto;
import ec.edu.ups.carrito.repositories.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    // Registrar producto
    public ProductoDTOResponse save(ProductoDTORequest request) {

        if (repository.existsById(request.codigo())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Producto ya registrado");
        }

        Producto producto = new Producto();

        producto.setCodigo(request.codigo());
        producto.setNombre(request.nombre());
        producto.setDescripcion(request.descripcion());
        producto.setPrecio(request.precio());
        producto.setCantidadDisponible(request.cantidadDisponible());

        producto = repository.save(producto);

        return toDTO(producto);
    }

    // Buscar por codigo
    public ProductoDTOResponse findById(String codigo) {

        Producto producto = repository.findById(codigo)
                .orElseThrow(() -> new NotFoundException(
                        "Producto no encontrado"));

        return toDTO(producto);
    }

    // Listar todos los productos
    public List<ProductoDTOResponse> findAll() {

        return repository.findAll()
                .stream()
                .map(producto -> toDTO(producto))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // Buscar por coincidencia de nombre
    public List<ProductoDTOResponse> findByNombre(String nombre) {

        return repository.findByNombreContainingIgnoreCase(nombre)
                .stream()
                .map(producto -> toDTO(producto))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // Buscar por rango de precios
    public List<ProductoDTOResponse> findByPrecio(
            Double minimo, Double maximo) {

        return repository.findByPrecioBetween(minimo, maximo)
                .stream()
                .map(producto -> toDTO(producto))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // Actualizar producto
    public void update(String codigo, ProductoDTORequest request) {

        Producto producto = repository.findById(codigo)
                .orElseThrow(() -> new NotFoundException(
                        "Producto no encontrado"));

        producto.setNombre(request.nombre());
        producto.setDescripcion(request.descripcion());
        producto.setPrecio(request.precio());
        producto.setCantidadDisponible(request.cantidadDisponible());

        repository.save(producto);
    }

    // Transformar entidad a DTO
    private ProductoDTOResponse toDTO(Producto producto) {

        return new ProductoDTOResponse(
                producto.getCodigo(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getCantidadDisponible());
    }
}
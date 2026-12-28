package ec.edu.ups.carrito.services;

import ec.edu.ups.carrito.dto.*;
import ec.edu.ups.carrito.exceptions.NotFoundException;
import ec.edu.ups.carrito.models.*;
import ec.edu.ups.carrito.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarritoService {

    private final CarritoRepository carritoRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;
    private final DetalleCarritoRepository detalleRepository;

    public CarritoService(
            CarritoRepository carritoRepository,
            ClienteRepository clienteRepository,
            ProductoRepository productoRepository,
            DetalleCarritoRepository detalleRepository) {

        this.carritoRepository = carritoRepository;
        this.clienteRepository = clienteRepository;
        this.productoRepository = productoRepository;
        this.detalleRepository = detalleRepository;
    }

    // Crear carrito
    public CarritoDTOResponse save(CarritoDTORequest request) {

        Cliente cliente = clienteRepository
                .findById(request.clienteIdentificacion())
                .orElseThrow(() -> new NotFoundException(
                        "Cliente no encontrado"));

        Carrito carrito = new Carrito();

        carrito.setCliente(cliente);

        carrito = carritoRepository.save(carrito);

        return toDTO(carrito);
    }

    // Buscar carrito por ID
    public CarritoDTOResponse findById(Integer id) {

        Carrito carrito = carritoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(
                        "Carrito no encontrado"));

        return toDTO(carrito);
    }

    // Listar todos los carritos
    public List<CarritoDTOResponse> findAll() {

        return carritoRepository.findAll()
                .stream()
                .map(carrito -> toDTO(carrito))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // Buscar carritos de un cliente
    public List<CarritoDTOResponse> findByCliente(
            String identificacion) {

        if (!clienteRepository.existsById(identificacion)) {
            throw new NotFoundException("Cliente no encontrado");
        }

        return carritoRepository
                .findByClienteIdentificacion(identificacion)
                .stream()
                .map(carrito -> toDTO(carrito))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // Agregar producto al carrito
    public DetalleCarritoDTOResponse addProduct(
            Integer carritoId, DetalleCarritoDTORequest request) {

        Carrito carrito = carritoRepository.findById(carritoId)
                .orElseThrow(() -> new NotFoundException(
                        "Carrito no encontrado"));

        Producto producto = productoRepository
                .findById(request.productoCodigo())
                .orElseThrow(() -> new NotFoundException(
                        "Producto no encontrado"));

        if (detalleRepository
                .findByCarritoIdAndProductoCodigo(
                        carritoId, request.productoCodigo())
                .isPresent()) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El producto ya pertenece al carrito");
        }

        DetalleCarrito detalle = new DetalleCarrito();

        detalle.setCarrito(carrito);
        detalle.setProducto(producto);
        detalle.setCantidad(request.cantidad());

        detalle = detalleRepository.save(detalle);

        return toDetalleDTO(detalle);
    }

    // Actualizar cantidad de un producto
    public void updateCantidad(
            Integer carritoId,
            String productoCodigo,
            ActualizarCantidadDTORequest request) {

        DetalleCarrito detalle = detalleRepository
                .findByCarritoIdAndProductoCodigo(
                        carritoId, productoCodigo)
                .orElseThrow(() -> new NotFoundException(
                        "Detalle del carrito no encontrado"));

        detalle.setCantidad(request.cantidad());

        detalleRepository.save(detalle);
    }

    // Consultar productos de un carrito
    public List<DetalleCarritoDTOResponse> findProductos(
            Integer carritoId) {

        if (!carritoRepository.existsById(carritoId)) {
            throw new NotFoundException("Carrito no encontrado");
        }

        return detalleRepository.findByCarritoId(carritoId)
                .stream()
                .map(detalle -> toDetalleDTO(detalle))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // Transformar carrito a DTO
    private CarritoDTOResponse toDTO(Carrito carrito) {

        Cliente cliente = carrito.getCliente();

        ClienteDTOResponse clienteDTO = new ClienteDTOResponse(
                cliente.getIdentificacion(),
                cliente.getNombres(),
                cliente.getApellidos(),
                cliente.getCorreo(),
                cliente.getDireccion(),
                cliente.getTelefono());

        return new CarritoDTOResponse(
                carrito.getId(),
                carrito.getFechaCreacion(),
                clienteDTO);
    }

    // Transformar detalle a DTO
    private DetalleCarritoDTOResponse toDetalleDTO(
            DetalleCarrito detalle) {

        return new DetalleCarritoDTOResponse(
                detalle.getProducto().getCodigo(),
                detalle.getProducto().getNombre(),
                detalle.getProducto().getPrecio(),
                detalle.getCantidad());
    }
}
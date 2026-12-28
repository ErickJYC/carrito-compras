package ec.edu.ups.carrito.services;

import ec.edu.ups.carrito.dto.ClienteDTORequest;
import ec.edu.ups.carrito.dto.ClienteDTOResponse;
import ec.edu.ups.carrito.exceptions.NotFoundException;
import ec.edu.ups.carrito.models.Cliente;
import ec.edu.ups.carrito.repositories.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    // Registrar cliente
    public ClienteDTOResponse save(ClienteDTORequest request) {

        if (repository.existsById(request.identificacion())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Cliente ya registrado");
        }

        Cliente cliente = new Cliente();

        cliente.setIdentificacion(request.identificacion());
        cliente.setNombres(request.nombres());
        cliente.setApellidos(request.apellidos());
        cliente.setCorreo(request.correo());
        cliente.setDireccion(request.direccion());
        cliente.setTelefono(request.telefono());

        cliente = repository.save(cliente);

        return toDTO(cliente);
    }

    // Buscar por identificacion
    public ClienteDTOResponse findById(String identificacion) {

        Cliente cliente = repository.findById(identificacion)
                .orElseThrow(() -> new NotFoundException(
                        "Cliente no encontrado"));

        return toDTO(cliente);
    }

    // Listar todos los clientes
    public List<ClienteDTOResponse> findAll() {

        return repository.findAll()
                .stream()
                .map(cliente -> toDTO(cliente))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // Buscar por nombres o apellidos
    public List<ClienteDTOResponse> findByNombre(String texto) {

        return repository
                .findByNombresContainingIgnoreCaseOrApellidosContainingIgnoreCase(
                        texto, texto)
                .stream()
                .map(cliente -> toDTO(cliente))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // Actualizar cliente
    public void update(String identificacion, ClienteDTORequest request) {

        Cliente cliente = repository.findById(identificacion)
                .orElseThrow(() -> new NotFoundException(
                        "Cliente no encontrado"));

        cliente.setNombres(request.nombres());
        cliente.setApellidos(request.apellidos());
        cliente.setCorreo(request.correo());
        cliente.setDireccion(request.direccion());
        cliente.setTelefono(request.telefono());

        repository.save(cliente);
    }

    // Transformar entidad a DTO
    private ClienteDTOResponse toDTO(Cliente cliente) {

        return new ClienteDTOResponse(
                cliente.getIdentificacion(),
                cliente.getNombres(),
                cliente.getApellidos(),
                cliente.getCorreo(),
                cliente.getDireccion(),
                cliente.getTelefono());
    }
}
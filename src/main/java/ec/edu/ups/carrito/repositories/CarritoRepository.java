package ec.edu.ups.carrito.repositories;

import ec.edu.ups.carrito.models.Carrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarritoRepository
        extends JpaRepository<Carrito, Integer> {

    List<Carrito> findByClienteIdentificacion(String identificacion);
}
package ec.edu.ups.carrito.repositories;

import ec.edu.ups.carrito.models.DetalleCarrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DetalleCarritoRepository
        extends JpaRepository<DetalleCarrito, Integer> {

    List<DetalleCarrito> findByCarritoId(Integer carritoId);

    Optional<DetalleCarrito> findByCarritoIdAndProductoCodigo(
            Integer carritoId, String productoCodigo);
}
package ec.edu.ups.carrito.dto;

public record ProductoDTORequest(
        String codigo,
        String nombre,
        String descripcion,
        Double precio,
        Integer cantidadDisponible) {
}
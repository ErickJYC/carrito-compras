package ec.edu.ups.carrito.dto;

public record ProductoDTOResponse(
        String codigo,
        String nombre,
        String descripcion,
        Double precio,
        Integer cantidadDisponible) {
}
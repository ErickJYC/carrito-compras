package ec.edu.ups.carrito.dto;

public record DetalleCarritoDTOResponse(
        String codigo,
        String nombre,
        Double precioUnitario,
        Integer cantidad) {
}
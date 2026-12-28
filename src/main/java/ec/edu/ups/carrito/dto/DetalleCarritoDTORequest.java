package ec.edu.ups.carrito.dto;

public record DetalleCarritoDTORequest(
        String productoCodigo,
        Integer cantidad) {
}
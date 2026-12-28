package ec.edu.ups.carrito.dto;

import java.time.LocalDateTime;

public record CarritoDTOResponse(
        Integer id,
        LocalDateTime fechaCreacion,
        ClienteDTOResponse cliente) {
}
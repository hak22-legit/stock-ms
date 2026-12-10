package kh.edu.istad.restfulapi.dto;

import java.math.BigDecimal;

public record ProductResponse(
    Integer id,
    String name,
    String description,
    BigDecimal price,
    Integer quantity,
    Boolean isAvailable
) {
}

package cat.itacademy.s04.s02.n01.fruit.model.dto;

import lombok.Getter;

import java.time.LocalDateTime;

public record ErrorResponse(int status, String message, LocalDateTime timestamp) {
}

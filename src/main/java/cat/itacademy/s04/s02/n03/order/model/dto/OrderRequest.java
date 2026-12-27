package cat.itacademy.s04.s02.n03.order.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

public record OrderRequest(
        @NotBlank String clientName,
        @NotNull LocalDate deliveryDate,
        @NotEmpty List<@Valid FruitOrderRequest> items) {}

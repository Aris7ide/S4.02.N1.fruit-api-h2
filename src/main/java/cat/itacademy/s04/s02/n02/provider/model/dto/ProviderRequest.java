package cat.itacademy.s04.s02.n02.provider.model.dto;

import jakarta.validation.constraints.NotBlank;

public record ProviderRequest(@NotBlank String name,@NotBlank String country) {
}

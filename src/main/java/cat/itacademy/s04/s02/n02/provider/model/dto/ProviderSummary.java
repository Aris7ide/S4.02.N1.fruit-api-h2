package cat.itacademy.s04.s02.n02.provider.model.dto;

import lombok.Getter;
import lombok.Setter;

public record ProviderSummary(int id, String name, String country, int fruits) {
}

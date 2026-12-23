package cat.itacademy.s04.s02.n02.provider.repository;

import cat.itacademy.s04.s02.n02.provider.model.Provider;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProviderRepository extends JpaRepository<Provider, Integer> {
}

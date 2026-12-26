package cat.itacademy.s04.s02.n02.provider.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class ProvNotEmpty extends RuntimeException {
  public ProvNotEmpty(int id) {
    super("Provider with id " + id + " contains fruits");
  }
}

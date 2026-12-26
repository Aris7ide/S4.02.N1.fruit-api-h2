package cat.itacademy.s04.s02.n02.provider.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ProvNotFoundException extends RuntimeException {
    public ProvNotFoundException(int id) {
        super("Provider with id " + id + " not found");
    }
}

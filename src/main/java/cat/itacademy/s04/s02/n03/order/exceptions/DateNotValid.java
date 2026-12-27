package cat.itacademy.s04.s02.n03.order.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class DateNotValid extends RuntimeException {
    public DateNotValid(String message) {
        super(message);
    }
}

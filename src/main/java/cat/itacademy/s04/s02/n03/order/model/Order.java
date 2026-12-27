package cat.itacademy.s04.s02.n03.order.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.List;

@Document("orders")
@Getter
@Setter
public class Order {

    @Id
    private String id;
    private String clientName;
    private LocalDate deliveryDate;
    private List<FruitOrder> items;

    public Order() {}

    public Order(String clientName, LocalDate deliveryDate, List<FruitOrder> items) {
        this.clientName = clientName;
        this.deliveryDate = deliveryDate;
        this.items = items;
    }
}

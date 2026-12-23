package cat.itacademy.s04.s02.n02.provider.model;

import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Providers")
@Setter
@Getter
public class Provider {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String name;

    @NotBlank
    @Column(nullable = false)
    private String country;

    @OneToMany(mappedBy = "provider")
    private List<Fruit> fruits = new ArrayList<>();

    public Provider() {}

    public Provider(String name, String country) {
        this.name = name;
        this.country = country;
    }




}

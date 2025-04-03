package school.sorokin.n1problem.db;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Связь "один ко многим" с платежами
    @OneToMany(fetch = FetchType.EAGER)
    @JoinColumn(name = "client_id")
    private List<Payment> payments = new ArrayList<>();

}

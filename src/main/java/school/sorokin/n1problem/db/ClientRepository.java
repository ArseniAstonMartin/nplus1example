package school.sorokin.n1problem.db;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long>, CustomClientRepository {

    @Query("select c from Client c join fetch c.payments")
    List<Client> findAllWithPayments();

    @Query("select c from Client c")
    @EntityGraph("clients_with_payments")
    List<Client> findAllWithPaymentsWithGraph();

}

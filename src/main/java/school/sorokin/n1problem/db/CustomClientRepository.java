package school.sorokin.n1problem.db;

import java.util.List;

public interface CustomClientRepository {
    public List<Client> findAllClientWithPayments();
}

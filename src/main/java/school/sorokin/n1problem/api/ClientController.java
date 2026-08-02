package school.sorokin.n1problem.api;

import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import school.sorokin.n1problem.db.Client;
import school.sorokin.n1problem.db.ClientRepository;
import school.sorokin.n1problem.db.CustomClientRepository;
import school.sorokin.n1problem.db.Payment;

import java.util.List;

@AllArgsConstructor
@RestController
public class ClientController {

    private static final Logger log = LoggerFactory.getLogger(ClientController.class);

    private final ClientRepository clientRepository;
    private final CustomClientRepository customClientRepository;

    @GetMapping("/clients")
    public List<ClientDto> getAllClients() {
        log.info("Called method getAllClients()");
        // Получаем всех клиентов
//        List<Client> clients = customClientRepository.findAllClientWithGraph();
        List<Client> clients = clientRepository.findAllClientWithPayments();

        var dtoList = clients.stream()
                .map(this::mapClientToDto)
                .toList();

        log.info("Method getAllClients() returning result");
        return dtoList;
    }

    private ClientDto mapClientToDto(Client client) {
        log.info("Mapping client to dto: clientId={}", client.getId());
        return new ClientDto(
                client.getId(),
                client.getName(),
                client.getPayments()
                        .stream()
                        .map(this::mapPaymentToDto)
                        .toList()
        );
    }

    private PaymentDto mapPaymentToDto(Payment payment) {
        return new PaymentDto(
                payment.getId(),
                payment.getAmount(),
                payment.getClientId()
        );
    }
}


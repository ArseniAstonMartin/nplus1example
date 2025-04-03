package school.sorokin.n1problem.api;

import java.util.List;

public record ClientDto(
        Long id,
        String name,
        List<PaymentDto> payments
) {
}

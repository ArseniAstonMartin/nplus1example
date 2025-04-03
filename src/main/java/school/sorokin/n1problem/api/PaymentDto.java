package school.sorokin.n1problem.api;

public record PaymentDto(
        Long id,
        Double amount,
        Long clientId
) {
}

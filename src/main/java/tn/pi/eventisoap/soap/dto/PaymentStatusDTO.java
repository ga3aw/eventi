
package tn.pi.eventisoap.soap.dto;

import java.math.BigDecimal;

public record PaymentStatusDTO(
        Long bookingId,
        String paymentReference,
        String status,
        BigDecimal amount,
        String currency,
        String message
) {}

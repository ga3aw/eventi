
package tn.pi.eventisoap.soap.dto;

public record PaymentInitiationDTO(
        Long bookingId,
        String paymentReference,
        String status,
        String message
) {}

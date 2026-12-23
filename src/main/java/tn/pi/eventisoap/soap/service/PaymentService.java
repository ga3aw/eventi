
package tn.pi.eventisoap.soap.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.pi.eventisoap.model.Booking;
import tn.pi.eventisoap.model.BookingStatus;
import tn.pi.eventisoap.BookingRepository;
import tn.pi.eventisoap.soap.dto.PaymentInitiationDTO;
import tn.pi.eventisoap.soap.dto.PaymentStatusDTO;

@Service
public class PaymentService {

    private final BookingRepository bookingRepository;

    public PaymentService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public PaymentInitiationDTO processPayment(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Booking not found: " + bookingId));

        if (booking.getStatus() == BookingStatus.PAID) {
            return new PaymentInitiationDTO(
                    bookingId,
                    booking.getTransactionId(),
                    "PAID",
                    "Booking is already paid"
            );
        }

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            return new PaymentInitiationDTO(
                    bookingId,
                    null,
                    "CANCELLED",
                    "Cannot pay for a cancelled booking"
            );
        }

        // Temporary simulated payment
        String transactionId =
                "SIM-" + bookingId + "-" + System.currentTimeMillis();

        booking.setStatus(BookingStatus.PAID);
        booking.setTransactionId(transactionId);

        bookingRepository.save(booking);

        return new PaymentInitiationDTO(
                bookingId,
                transactionId,
                "PAID",
                "Simulated payment successful"
        );
    }

    public PaymentStatusDTO getPaymentStatus(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Booking not found: " + bookingId));

        return new PaymentStatusDTO(
                booking.getId(),
                booking.getTransactionId(),
                booking.getStatus().name(),
                booking.getTotalAmount(),
                "TND",
                "Payment status retrieved successfully"
        );
    }
}

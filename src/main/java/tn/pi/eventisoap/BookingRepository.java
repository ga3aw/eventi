package tn.pi.eventisoap;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.pi.eventisoap.model.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findAllByOrderByCreatedAtDesc();

    List<Booking> findByCustomerEmailIgnoreCaseOrderByCreatedAtDesc(String email);

    Optional<Booking> findByPaymentReference(String paymentReference);
}
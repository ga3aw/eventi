package tn.pi.eventisoap.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank private String title;

    @Column(length = 1000)
    private String description;

    @NotBlank private String category;
    @NotBlank private String venue;
    @NotBlank private String city;
    private String country;

    @DecimalMin("-90") @DecimalMax("90")   private double latitude;
    @DecimalMin("-180") @DecimalMax("180") private double longitude;

    @NotNull @Future private LocalDateTime startsAt;

    @NotNull @DecimalMin("0.0") private BigDecimal price;

    @Min(1) private int capacity;
    private int availableSeats;
}

package dev.parcelforge.parcel.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class Parcel {

    private final UUID id;
    private final TrackingNumber trackingNumber;
    private final String recipientName;
    private final String destination;
    private final BigDecimal weightKg;
    private final Instant createdAt;

    private ParcelStatus status;
    private Instant updatedAt;
    private long version;

    private Parcel(
            UUID id,
            TrackingNumber trackingNumber,
            String recipientName,
            String destination,
            BigDecimal weightKg,
            ParcelStatus status,
            Instant createdAt,
            Instant updatedAt,
            long version
    ) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.trackingNumber = Objects.requireNonNull(
                trackingNumber, "trackingNumber must not be null"
        );
        this.recipientName = requireText(recipientName, "recipientName");
        this.destination = requireText(destination, "destination");
        this.weightKg = requirePositive(weightKg);
        this.status = Objects.requireNonNull(status, "status must not be null");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt must not be null");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt must not be null");
        this.version = version;
    }

    public static Parcel create(
            String recipientName,
            String destination,
            BigDecimal weightKg
    ) {
        Instant now = Instant.now();
        return new Parcel(
                UUID.randomUUID(),
                TrackingNumber.generate(),
                recipientName,
                destination,
                weightKg,
                ParcelStatus.CREATED,
                now,
                now,
                0
        );
    }

    public void transitionTo(ParcelStatus next) {
        Objects.requireNonNull(next, "next status must not be null");

        if (!status.canTransitTo(next)) {
            throw new InvalidStatusTransitionException(status, next);
        }

        this.status = next;
        this.updatedAt = Instant.now();
        this.version++;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value.trim();
    }

    private static BigDecimal requirePositive(BigDecimal value) {
        if (value == null || value.signum() <= 0) {
            throw new IllegalArgumentException("weightKg must be positive");
        }
        return value;
    }

    public UUID id() {
        return id;
    }

    public TrackingNumber trackingNumber() {
        return trackingNumber;
    }

    public String recipientName() {
        return recipientName;
    }

    public String destination() {
        return destination;
    }

    public BigDecimal weightKg() {
        return weightKg;
    }

    public ParcelStatus status() {
        return status;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public Instant updatedAt() {
        return updatedAt;
    }

    public long version() {
        return version;
    }
}

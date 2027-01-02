package dev.parcelforge.tracking.domain;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

import dev.parcelforge.parcel.domain.ParcelStatus;
import dev.parcelforge.parcel.domain.TrackingNumber;

public record ShipmentEvent(
        UUID id,
        TrackingNumber trackingNumber,
        ParcelStatus status,
        Instant occurredAt,
        String note
) {

    public ShipmentEvent {
        Objects.requireNonNull(id, "id must not be null");
        Objects.requireNonNull(trackingNumber, "trackingNumber must not be null");
        Objects.requireNonNull(status, "status must not be null");
        Objects.requireNonNull(occurredAt, "occurredAt must not be null");
        note = note == null ? "" : note.trim();
    }

    public static ShipmentEvent record(
            TrackingNumber trackingNumber,
            ParcelStatus status,
            String note
    ) {
        return new ShipmentEvent(
                UUID.randomUUID(),
                trackingNumber,
                status,
                Instant.now(),
                note
        );
    }
}

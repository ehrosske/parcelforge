package dev.parcelforge.parcel.domain;

public enum ParcelStatus {
    CREATED,
    IN_TRANSIT,
    DELIVERED;

    public boolean canTransitTo(ParcelStatus next) {
        return switch (this) {
            case CREATED -> next == IN_TRANSIT;
            case IN_TRANSIT -> next == DELIVERED;
            case DELIVERED -> false;
        };
    }
}

package dev.parcelforge.parcel.domain;

public class InvalidStatusTransitionException extends RuntimeException {
    public InvalidStatusTransitionException(ParcelStatus from, ParcelStatus to) {
        super("Cannot transition parcel from " + from + " to " + to);
    }
}

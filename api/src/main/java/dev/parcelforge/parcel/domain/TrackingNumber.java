package dev.parcelforge.parcel.domain;

import java.security.SecureRandom;
import java.util.Objects;
import java.util.regex.Pattern;

public record TrackingNumber (String value) {
    
    private static final Pattern FORMAT = Pattern.compile("^PF-[A-Z0-9]{10}$");
    private static final String ALPHABET = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    public TrackingNumber {
        Objects.requireNonNull(value, "tracking number must not be null");
        if (!FORMAT.matcher(value).matches()) {
            throw new IllegalArgumentException(
                "tracking number must look like PF-ABCDEFGH12"
            );
        }
    }

    public static TrackingNumber generate() {
        StringBuilder result = new StringBuilder("PF-");
        for (int i = 0; i < 10; i++) {
            result.append(ALPHABET.charAt(RANDOM.nextInt(ALPHABET.length())));
        }
        return new TrackingNumber(result.toString());
    }

}

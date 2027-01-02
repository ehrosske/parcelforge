package dev.parcelforge.parcel.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ParcelTest {

    @Test
    void newParcelStartsAsCreated() {
        Parcel parcel = Parcel.create(
                "Ada Lovelace",
                "Paris, France",
                new BigDecimal("2.5")
        );

        assertThat(parcel.status()).isEqualTo(ParcelStatus.CREATED);
        assertThat(parcel.trackingNumber().value()).startsWith("PF-");
    }

    @Test
    void createdParcelCanMoveToInTransit() {
        Parcel parcel = Parcel.create(
                "Ada Lovelace",
                "Paris, France",
                new BigDecimal("2.5")
        );

        parcel.transitionTo(ParcelStatus.IN_TRANSIT);

        assertThat(parcel.status()).isEqualTo(ParcelStatus.IN_TRANSIT);
    }

    @Test
    void deliveredParcelCannotMoveAgain() {
        Parcel parcel = Parcel.create(
                "Ada Lovelace",
                "Paris, France",
                new BigDecimal("2.5")
        );

        parcel.transitionTo(ParcelStatus.IN_TRANSIT);
        parcel.transitionTo(ParcelStatus.DELIVERED);

        assertThatThrownBy(() -> parcel.transitionTo(ParcelStatus.IN_TRANSIT))
                .isInstanceOf(InvalidStatusTransitionException.class)
                .hasMessageContaining("DELIVERED");
    }

    @Test
    void parcelCannotBeCreatedWithBlankRecipient() {
        assertThatThrownBy(() -> Parcel.create(
                " ",
                "Paris, France",
                new BigDecimal("2.5")
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("recipientName");
    }
}

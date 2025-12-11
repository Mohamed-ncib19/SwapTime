package com.example.swaptime.data.model;

import androidx.room.Embedded;

/**
 * Data model combining an Offer (help request) with the User who sent it (the
 * helper)
 * Used to display help requests with helper information in the Manage Offers
 * screen
 */
public class OfferWithUser {

    @Embedded
    public Offer offer;

    @Embedded(prefix = "helper_")
    public User helper;

    public OfferWithUser() {
        // Room requires empty constructor
    }
}

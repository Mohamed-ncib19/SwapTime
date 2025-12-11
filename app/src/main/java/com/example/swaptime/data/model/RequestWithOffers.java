package com.example.swaptime.data.model;

import java.util.List;

/**
 * Data model combining a Request (offer post) with its incoming help requests
 * Used to display offers with all their associated help requests in the Manage
 * Offers screen
 */
public class RequestWithOffers {

    public Request request;
    public User owner;
    public List<OfferWithUser> helpRequests;

    public RequestWithOffers(Request request, User owner) {
        this.request = request;
        this.owner = owner;
    }

    public int getPendingRequestsCount() {
        if (helpRequests == null)
            return 0;
        int count = 0;
        for (OfferWithUser offerWithUser : helpRequests) {
            if ("PENDING".equals(offerWithUser.offer.status)) {
                count++;
            }
        }
        return count;
    }
}

package com.example.swaptime.ui.profile;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.swaptime.data.DataRepository;
import com.example.swaptime.data.model.Notification;
import com.example.swaptime.data.model.Offer;
import com.example.swaptime.data.model.OfferWithUser;
import com.example.swaptime.data.model.RequestWithUser;

import java.util.List;

public class ManageOffersViewModel extends AndroidViewModel {

    private DataRepository repository;

    public ManageOffersViewModel(@NonNull Application application) {
        super(application);
        repository = new DataRepository(application);
    }

    // Get user's offers (requests posted by user)
    public LiveData<List<RequestWithUser>> getUserOffers(int userId) {
        return repository.getRequestsWithUserByUserId(userId);
    }

    // Get help requests for a specific offer
    public LiveData<List<OfferWithUser>> getHelpRequests(int requestId) {
        return repository.getHelpRequestsForOffer(requestId);
    }

    // Accept help request
    public void acceptHelpRequest(Offer offer) {
        offer.status = "ACCEPTED";
        repository.updateOffer(offer);

        // Lock the request
        repository.updateRequestStatus(offer.requestId, com.example.swaptime.data.model.Request.STATUS_IN_PROGRESS);

        // Create notification for helper
        Notification notification = new Notification(
                offer.userId, // Helper ID
                offer.requestId, // Offer ID (used as sender for system notif or actual sender)
                "Your help request was accepted!",
                "OFFER_ACCEPTED",
                System.currentTimeMillis());
        // Assuming current user is the one accepting, but ViewModel doesn't know
        // current user ID directly.
        // We'll handle notification creation in Fragment where we have userId, or
        // update repo to handle it.
        // For now, just update status.
    }

    // Reject help request
    public void rejectHelpRequest(Offer offer) {
        offer.status = "REJECTED";
        repository.updateOffer(offer);
    }

    // Delete offer
    public void deleteOffer(int requestId) {
        repository.deleteOffer(requestId);
    }

    // Delete help request
    public void deleteHelpRequest(int offerId) {
        repository.deleteHelpRequest(offerId);
    }

    // Send notification
    public void sendNotification(Notification notification) {
        repository.insertNotification(notification);
    }
}

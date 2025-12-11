package com.example.swaptime.ui.dashboard;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.swaptime.data.DataRepository;
import com.example.swaptime.data.model.RequestWithUser;

import java.util.List;

public class DashboardViewModel extends AndroidViewModel {

    private DataRepository repository;
    private LiveData<List<RequestWithUser>> allRequests;

    public DashboardViewModel(@NonNull Application application) {
        super(application);
        repository = new DataRepository(application);
        allRequests = repository.getAllRequestsWithUser();
    }

    public LiveData<List<RequestWithUser>> getAllRequests() {
        return allRequests;
    }

    public LiveData<List<RequestWithUser>> getRequestsByCategory(String category) {
        return repository.getRequestsWithUserByCategory(category);
    }

    // Get offers excluding current user (for dashboard feed)
    public LiveData<List<RequestWithUser>> getAllOffersExcludingUser(int userId) {
        return repository.getAllOffersExcludingUser(userId);
    }

    public LiveData<List<RequestWithUser>> getOffersByCategoryExcludingUser(String category, int userId) {
        return repository.getOffersByCategoryExcludingUser(category, userId);
    }

    public LiveData<com.example.swaptime.data.model.User> getUser(int userId) {
        return repository.getUserById(userId);
    }

    public void saveRequest(int userId, int requestId) {
        repository.saveRequest(userId, requestId);
    }

    public void sendNotification(com.example.swaptime.data.model.Notification notification) {
        repository.insertNotification(notification);
    }

    public void sendMessage(com.example.swaptime.data.model.Message message) {
        repository.insertMessage(message);
    }

    public void insertOffer(com.example.swaptime.data.model.Offer offer) {
        repository.insertOffer(offer);
    }

    public LiveData<List<Integer>> getOfferedRequestIds(int userId) {
        return repository.getOfferedRequestIds(userId);
    }

    public LiveData<com.example.swaptime.data.model.Offer> getOffer(int userId, int requestId) {
        return repository.getOfferByUserAndRequest(userId, requestId);
    }

    public void updateOffer(com.example.swaptime.data.model.Offer offer) {
        repository.updateOffer(offer);
    }
}

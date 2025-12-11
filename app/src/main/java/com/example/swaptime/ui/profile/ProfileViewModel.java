package com.example.swaptime.ui.profile;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.swaptime.data.DataRepository;
import com.example.swaptime.data.model.RequestWithUser;
import com.example.swaptime.data.model.User;

import java.util.List;

public class ProfileViewModel extends AndroidViewModel {

    private DataRepository repository;

    public ProfileViewModel(@NonNull Application application) {
        super(application);
        repository = new DataRepository(application);
    }

    public LiveData<User> getUser(int userId) {
        return repository.getUserById(userId);
    }

    public LiveData<List<RequestWithUser>> getRequestsByUser(int userId) {
        return repository.getRequestsWithUserByUserId(userId);
    }

    public LiveData<List<RequestWithUser>> getSavedRequests(int userId) {
        return repository.getSavedRequestsWithUser(userId);
    }

    public LiveData<List<RequestWithUser>> getSentRequests(int userId) {
        return repository.getSentRequestsWithUser(userId);
    }

    public void updateUser(User user) {
        repository.updateUser(user);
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

    public void insertOffer(com.example.swaptime.data.model.Offer offer) {
        repository.insertOffer(offer);
    }
}

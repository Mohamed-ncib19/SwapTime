package com.example.swaptime.ui.notifications;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.swaptime.data.DataRepository;
import com.example.swaptime.data.model.Notification;

import java.util.List;

public class NotificationsViewModel extends AndroidViewModel {

    private DataRepository repository;

    public NotificationsViewModel(@NonNull Application application) {
        super(application);
        repository = new DataRepository(application);
    }

    public LiveData<List<Notification>> getNotifications(int userId) {
        return repository.getNotificationsForUser(userId);
    }
}

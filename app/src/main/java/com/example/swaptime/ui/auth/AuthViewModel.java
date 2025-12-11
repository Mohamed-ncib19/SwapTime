package com.example.swaptime.ui.auth;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.swaptime.data.DataRepository;
import com.example.swaptime.data.model.User;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AuthViewModel extends AndroidViewModel {

    private DataRepository repository;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    private final MutableLiveData<User> userLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> errorLiveData = new MutableLiveData<>();

    public AuthViewModel(@NonNull Application application) {
        super(application);
        repository = new DataRepository(application);
    }

    public LiveData<User> getUser() {
        return userLiveData;
    }

    public LiveData<String> getError() {
        return errorLiveData;
    }

    public void login(String email, String password) {
        executorService.execute(() -> {
            User user = repository.login(email, password);
            if (user != null) {
                userLiveData.postValue(user);
            } else {
                errorLiveData.postValue("Invalid email or password");
            }
        });
    }

    public void register(String name, String email, String password, String skills) {
        executorService.execute(() -> {
            User existingUser = repository.getUserByEmail(email);
            if (existingUser == null) {
                User newUser = new User(name, email, password);
                newUser.skills = skills;
                repository.insertUser(newUser);
                // Fetch the user again to get the ID
                User createdUser = repository.getUserByEmail(email);
                userLiveData.postValue(createdUser);
            } else {
                errorLiveData.postValue("Email already exists");
            }
        });
    }
}

package com.example.swaptime.ui.request;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.swaptime.data.DataRepository;
import com.example.swaptime.data.model.Request;

public class CreateRequestViewModel extends AndroidViewModel {

    private DataRepository repository;
    private final MutableLiveData<Boolean> successLiveData = new MutableLiveData<>();

    public CreateRequestViewModel(@NonNull Application application) {
        super(application);
        repository = new DataRepository(application);
    }

    public LiveData<Boolean> getSuccess() {
        return successLiveData;
    }

    public void createRequest(int userId, String title, String category, String description) {
        Request request = new Request(userId, title, description, category, System.currentTimeMillis());
        repository.insertRequest(request);
        successLiveData.postValue(true);
    }
}

package com.example.swaptime.ui.chat;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.swaptime.data.DataRepository;
import com.example.swaptime.data.model.Message;
import com.example.swaptime.data.model.Request;

import java.util.List;

public class ChatViewModel extends AndroidViewModel {

    private DataRepository repository;

    public ChatViewModel(@NonNull Application application) {
        super(application);
        repository = new DataRepository(application);
    }

    public LiveData<List<Message>> getMessages(int requestId) {
        return repository.getMessagesForRequest(requestId);
    }

    public void sendMessage(int requestId, int senderId, int receiverId, String content, String attachmentUri,
            String attachmentType) {
        Message message = new Message(requestId, senderId, receiverId, content);
        message.attachmentUri = attachmentUri;
        message.attachmentType = attachmentType;
        repository.insertMessage(message);
    }

    public void completeTask(int requestId, int currentUserId) {
        repository.confirmTaskCompletion(requestId, currentUserId);
    }

    public LiveData<Request> getRequest(int requestId) {
        // We need a method to get request by ID live data
        // For now using the DAO access via repo if available, or adding it
        // Check RequestDao.getRequestById
        return com.example.swaptime.data.AppDatabase.getDatabase(getApplication()).requestDao()
                .getRequestById(requestId);
    }
}

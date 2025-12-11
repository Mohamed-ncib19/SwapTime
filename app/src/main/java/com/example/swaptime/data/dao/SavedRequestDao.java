package com.example.swaptime.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.swaptime.data.model.SavedRequest;

import java.util.List;

@Dao
public interface SavedRequestDao {
    @Insert
    void insert(SavedRequest savedRequest);

    @Query("DELETE FROM saved_requests WHERE user_id = :userId AND request_id = :requestId")
    void delete(int userId, int requestId);

    @Query("SELECT * FROM saved_requests WHERE user_id = :userId ORDER BY saved_at DESC")
    LiveData<List<SavedRequest>> getSavedRequests(int userId);

    @Query("SELECT EXISTS(SELECT 1 FROM saved_requests WHERE user_id = :userId AND request_id = :requestId)")
    boolean isSaved(int userId, int requestId);

    @Query("SELECT EXISTS(SELECT 1 FROM saved_requests WHERE user_id = :userId AND request_id = :requestId)")
    LiveData<Boolean> isSavedLive(int userId, int requestId);
}

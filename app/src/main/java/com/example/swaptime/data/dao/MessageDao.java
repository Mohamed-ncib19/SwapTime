package com.example.swaptime.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.swaptime.data.model.Message;

import java.util.List;

@Dao
public interface MessageDao {
    @Insert
    void insert(Message message);

    @Query("SELECT * FROM messages WHERE request_id = :requestId ORDER BY timestamp DESC")
    LiveData<List<Message>> getMessagesForRequest(int requestId);

    @Query("SELECT * FROM messages WHERE (sender_id = :userId1 AND receiver_id = :userId2) OR (sender_id = :userId2 AND receiver_id = :userId1) ORDER BY timestamp DESC")
    LiveData<List<Message>> getMessagesBetweenUsers(int userId1, int userId2);

    @Query("SELECT * FROM messages WHERE receiver_id = :userId AND is_read = 0")
    LiveData<List<Message>> getUnreadMessages(int userId);

    @Query("UPDATE messages SET is_read = 1 WHERE id_message = :messageId")
    void markAsRead(int messageId);
}

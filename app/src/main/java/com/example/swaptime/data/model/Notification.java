package com.example.swaptime.data.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "notifications", foreignKeys = {
        @ForeignKey(entity = User.class, parentColumns = "id_user", childColumns = "user_id", onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = User.class, parentColumns = "id_user", childColumns = "sender_id", onDelete = ForeignKey.CASCADE)
}, indices = { @Index("user_id"), @Index("sender_id") })
public class Notification {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "user_id")
    public int userId; // Receiver

    @ColumnInfo(name = "sender_id")
    public int senderId; // Triggered by

    public String message;

    public String type; // "REQUEST", "SYSTEM"

    public long timestamp;

    @ColumnInfo(name = "is_read")
    public boolean isRead;

    public Notification(int userId, int senderId, String message, String type, long timestamp) {
        this.userId = userId;
        this.senderId = senderId;
        this.message = message;
        this.type = type;
        this.timestamp = timestamp;
        this.isRead = false;
    }
}

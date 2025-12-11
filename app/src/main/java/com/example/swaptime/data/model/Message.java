package com.example.swaptime.data.model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;
import androidx.room.Index;

@Entity(tableName = "messages", foreignKeys = {
        @ForeignKey(entity = User.class, parentColumns = "id_user", childColumns = "sender_id", onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = User.class, parentColumns = "id_user", childColumns = "receiver_id", onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = Request.class, parentColumns = "id_demande", childColumns = "request_id", onDelete = ForeignKey.CASCADE)
}, indices = {
        @Index("sender_id"),
        @Index("receiver_id"),
        @Index("request_id")
})
public class Message {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_message")
    public int id;

    @ColumnInfo(name = "request_id")
    public int requestId;

    @ColumnInfo(name = "sender_id")
    public int senderId;

    @ColumnInfo(name = "receiver_id")
    public int receiverId;

    @ColumnInfo(name = "message")
    public String message;

    @ColumnInfo(name = "timestamp")
    public long timestamp;

    @ColumnInfo(name = "is_read")
    public boolean isRead;

    @ColumnInfo(name = "attachment_uri")
    public String attachmentUri;

    @ColumnInfo(name = "attachment_type")
    public String attachmentType; // "IMAGE", "FILE", "LOCATION"

    public Message(int requestId, int senderId, int receiverId, String message) {
        this.requestId = requestId;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.message = message;
        this.timestamp = System.currentTimeMillis();
        this.isRead = false;
    }
}

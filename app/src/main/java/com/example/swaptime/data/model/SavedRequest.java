package com.example.swaptime.data.model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;
import androidx.room.Index;

@Entity(tableName = "saved_requests", foreignKeys = {
        @ForeignKey(entity = User.class, parentColumns = "id_user", childColumns = "user_id", onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = Request.class, parentColumns = "id_demande", childColumns = "request_id", onDelete = ForeignKey.CASCADE)
}, indices = {
        @Index(value = { "user_id", "request_id" }, unique = true),
        @Index("request_id")
})
public class SavedRequest {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    public int id;

    @ColumnInfo(name = "user_id")
    public int userId;

    @ColumnInfo(name = "request_id")
    public int requestId;

    @ColumnInfo(name = "saved_at")
    public long savedAt;

    public SavedRequest(int userId, int requestId) {
        this.userId = userId;
        this.requestId = requestId;
        this.savedAt = System.currentTimeMillis();
    }
}

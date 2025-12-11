package com.example.swaptime.data.model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;

@Entity(tableName = "offres", foreignKeys = {
        @ForeignKey(entity = Request.class, parentColumns = "id_demande", childColumns = "id_demande", onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = User.class, parentColumns = "id_user", childColumns = "id_user", onDelete = ForeignKey.CASCADE)
})
public class Offer {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_offre")
    public int id;

    @ColumnInfo(name = "id_demande")
    public int requestId;

    @ColumnInfo(name = "id_user")
    public int userId;

    @ColumnInfo(name = "message")
    public String message;

    @ColumnInfo(name = "description")
    public String description;

    @ColumnInfo(name = "date_offre")
    public long timestamp;

    @ColumnInfo(name = "is_completed_by_requester")
    public boolean isCompletedByRequester;

    @ColumnInfo(name = "is_completed_by_helper")
    public boolean isCompletedByHelper;

    @ColumnInfo(name = "status")
    public String status; // PENDING, ACCEPTED, REJECTED

    public Offer(int requestId, int userId, String message, long timestamp) {
        this.requestId = requestId;
        this.userId = userId;
        this.message = message;
        this.description = "";
        this.timestamp = timestamp;
        this.status = "PENDING";
    }

    @androidx.room.Ignore
    public Offer(int requestId, int userId, String message, String description, long timestamp) {
        this.requestId = requestId;
        this.userId = userId;
        this.message = message;
        this.description = description;
        this.timestamp = timestamp;
        this.status = "PENDING";
    }
}

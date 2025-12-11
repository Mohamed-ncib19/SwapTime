package com.example.swaptime.data.model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;

@Entity(tableName = "demandes", foreignKeys = @ForeignKey(entity = User.class, parentColumns = "id_user", childColumns = "id_user", onDelete = ForeignKey.CASCADE))
public class Request {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_demande")
    public int id;

    @ColumnInfo(name = "id_user")
    public int userId;

    @ColumnInfo(name = "titre")
    public String title;

    @ColumnInfo(name = "description")
    public String description;

    @ColumnInfo(name = "categorie")
    public String category;

    @ColumnInfo(name = "date_pub")
    public long timestamp;

    public Request(int userId, String title, String description, String category, long timestamp) {
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.category = category;
        this.timestamp = timestamp;
        this.status = "OPEN";
    }

    public static final String STATUS_OPEN = "OPEN";
    public static final String STATUS_IN_PROGRESS = "IN_PROGRESS";
    public static final String STATUS_COMPLETED = "COMPLETED";

    @ColumnInfo(name = "status")
    public String status;
}

package com.example.swaptime.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;

@Entity(tableName = "utilisateurs")
public class User {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_user")
    public int id;

    @ColumnInfo(name = "nom")
    public String name;

    @ColumnInfo(name = "email")
    public String email;

    @ColumnInfo(name = "mot_de_passe")
    public String password;

    @ColumnInfo(name = "bio")
    public String bio;

    @ColumnInfo(name = "skills")
    public String skills;

    @ColumnInfo(name = "profile_picture")
    public String profilePicture;

    @ColumnInfo(name = "rating")
    public float rating;

    @ColumnInfo(name = "join_date")
    public long joinDate;

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.bio = "";
        this.skills = "";
        this.profilePicture = "";
        this.rating = 0.0f;
        this.joinDate = System.currentTimeMillis();
    }
}

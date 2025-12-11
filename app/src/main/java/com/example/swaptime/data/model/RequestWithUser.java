package com.example.swaptime.data.model;

import androidx.room.Embedded;

public class RequestWithUser {
    @Embedded
    public Request request;

    @Embedded(prefix = "user_")
    public User user;
}

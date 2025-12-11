package com.example.swaptime.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.swaptime.data.model.User;

@Dao
public interface UserDao {
    @Insert
    void insert(User user);

    @Update
    void update(User user);

    @Query("SELECT * FROM utilisateurs WHERE email = :email LIMIT 1")
    User getUserByEmail(String email);

    @Query("SELECT * FROM utilisateurs WHERE email = :email AND mot_de_passe = :password LIMIT 1")
    User login(String email, String password);

    @Query("SELECT * FROM utilisateurs WHERE id_user = :userId LIMIT 1")
    LiveData<User> getUserById(int userId);
}

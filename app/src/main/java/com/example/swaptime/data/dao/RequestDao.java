package com.example.swaptime.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.swaptime.data.model.Request;
import com.example.swaptime.data.model.RequestWithUser;

import java.util.List;

@Dao
public interface RequestDao {
    @Insert
    void insert(Request request);

    @androidx.room.Update
    void update(Request request);

    @Query("UPDATE demandes SET status = :status WHERE id_demande = :requestId")
    void updateStatus(int requestId, String status);

    @Query("SELECT * FROM demandes WHERE id_demande = :requestId LIMIT 1")
    LiveData<Request> getRequestById(int requestId);

    @Query("SELECT * FROM demandes WHERE id_demande = :requestId LIMIT 1")
    Request getRequestByIdSync(int requestId);

    @Query("SELECT * FROM demandes ORDER BY date_pub DESC")
    LiveData<List<Request>> getAllRequests();

    @Query("SELECT * FROM demandes WHERE id_user = :userId ORDER BY date_pub DESC")
    LiveData<List<Request>> getRequestsByUser(int userId);

    @Query("SELECT * FROM demandes WHERE categorie = :category ORDER BY date_pub DESC")
    LiveData<List<Request>> getRequestsByCategory(String category);

    @Query("SELECT demandes.*, " +
            "utilisateurs.id_user as user_id_user, " +
            "utilisateurs.nom as user_nom, " +
            "utilisateurs.email as user_email, " +
            "utilisateurs.mot_de_passe as user_mot_de_passe, " +
            "utilisateurs.bio as user_bio, " +
            "utilisateurs.skills as user_skills, " +
            "utilisateurs.profile_picture as user_profile_picture, " +
            "utilisateurs.rating as user_rating, " +
            "utilisateurs.join_date as user_join_date " +
            "FROM demandes " +
            "INNER JOIN utilisateurs ON demandes.id_user = utilisateurs.id_user " +
            "ORDER BY demandes.date_pub DESC")
    LiveData<List<RequestWithUser>> getAllRequestsWithUser();

    @Query("SELECT demandes.*, " +
            "utilisateurs.id_user as user_id_user, " +
            "utilisateurs.nom as user_nom, " +
            "utilisateurs.email as user_email, " +
            "utilisateurs.mot_de_passe as user_mot_de_passe, " +
            "utilisateurs.bio as user_bio, " +
            "utilisateurs.skills as user_skills, " +
            "utilisateurs.profile_picture as user_profile_picture, " +
            "utilisateurs.rating as user_rating, " +
            "utilisateurs.join_date as user_join_date " +
            "FROM demandes " +
            "INNER JOIN utilisateurs ON demandes.id_user = utilisateurs.id_user " +
            "WHERE demandes.categorie = :category " +
            "ORDER BY demandes.date_pub DESC")
    LiveData<List<RequestWithUser>> getRequestsWithUserByCategory(String category);

    // Get all offers excluding the current user's offers (for dashboard feed)
    @Query("SELECT demandes.*, " +
            "utilisateurs.id_user as user_id_user, " +
            "utilisateurs.nom as user_nom, " +
            "utilisateurs.email as user_email, " +
            "utilisateurs.mot_de_passe as user_mot_de_passe, " +
            "utilisateurs.bio as user_bio, " +
            "utilisateurs.skills as user_skills, " +
            "utilisateurs.profile_picture as user_profile_picture, " +
            "utilisateurs.rating as user_rating, " +
            "utilisateurs.join_date as user_join_date " +
            "FROM demandes " +
            "INNER JOIN utilisateurs ON demandes.id_user = utilisateurs.id_user " +
            "INNER JOIN saved_requests ON demandes.id_demande = saved_requests.request_id " +
            "WHERE saved_requests.user_id = :userId " +
            "ORDER BY saved_requests.saved_at DESC")
    LiveData<List<RequestWithUser>> getSavedRequestsWithUser(int userId);

    @Query("SELECT DISTINCT demandes.*, " +
            "utilisateurs.id_user as user_id_user, " +
            "utilisateurs.nom as user_nom, " +
            "utilisateurs.email as user_email, " +
            "utilisateurs.mot_de_passe as user_mot_de_passe, " +
            "utilisateurs.bio as user_bio, " +
            "utilisateurs.skills as user_skills, " +
            "utilisateurs.profile_picture as user_profile_picture, " +
            "utilisateurs.rating as user_rating, " +
            "utilisateurs.join_date as user_join_date " +
            "FROM demandes " +
            "INNER JOIN utilisateurs ON demandes.id_user = utilisateurs.id_user " +
            "INNER JOIN messages ON demandes.id_demande = messages.request_id " +
            "WHERE messages.sender_id = :userId " +
            "ORDER BY messages.timestamp DESC")
    LiveData<List<RequestWithUser>> getSentRequestsWithUser(int userId);

    @Query("SELECT demandes.*, " +
            "utilisateurs.id_user as user_id_user, " +
            "utilisateurs.nom as user_nom, " +
            "utilisateurs.email as user_email, " +
            "utilisateurs.mot_de_passe as user_mot_de_passe, " +
            "utilisateurs.bio as user_bio, " +
            "utilisateurs.skills as user_skills, " +
            "utilisateurs.profile_picture as user_profile_picture, " +
            "utilisateurs.rating as user_rating, " +
            "utilisateurs.join_date as user_join_date " +
            "FROM demandes " +
            "INNER JOIN utilisateurs ON demandes.id_user = utilisateurs.id_user " +
            "WHERE demandes.id_user = :userId " +
            "ORDER BY demandes.date_pub DESC")
    LiveData<List<RequestWithUser>> getRequestsWithUserByUserId(int userId);

    @Query("SELECT demandes.*, " +
            "utilisateurs.id_user as user_id_user, " +
            "utilisateurs.nom as user_nom, " +
            "utilisateurs.email as user_email, " +
            "utilisateurs.mot_de_passe as user_mot_de_passe, " +
            "utilisateurs.bio as user_bio, " +
            "utilisateurs.skills as user_skills, " +
            "utilisateurs.profile_picture as user_profile_picture, " +
            "utilisateurs.rating as user_rating, " +
            "utilisateurs.join_date as user_join_date " +
            "FROM demandes " +
            "INNER JOIN utilisateurs ON demandes.id_user = utilisateurs.id_user " +
            "WHERE demandes.id_user != :excludeUserId " +
            "ORDER BY demandes.date_pub DESC")
    LiveData<List<RequestWithUser>> getAllOffersExcludingUser(int excludeUserId);

    @Query("SELECT demandes.*, " +
            "utilisateurs.id_user as user_id_user, " +
            "utilisateurs.nom as user_nom, " +
            "utilisateurs.email as user_email, " +
            "utilisateurs.mot_de_passe as user_mot_de_passe, " +
            "utilisateurs.bio as user_bio, " +
            "utilisateurs.skills as user_skills, " +
            "utilisateurs.profile_picture as user_profile_picture, " +
            "utilisateurs.rating as user_rating, " +
            "utilisateurs.join_date as user_join_date " +
            "FROM demandes " +
            "INNER JOIN utilisateurs ON demandes.id_user = utilisateurs.id_user " +
            "WHERE demandes.categorie = :category AND demandes.id_user != :excludeUserId " +
            "ORDER BY demandes.date_pub DESC")
    LiveData<List<RequestWithUser>> getOffersByCategoryExcludingUser(String category, int excludeUserId);

    @Query("DELETE FROM demandes WHERE id_demande = :requestId")
    void deleteOffer(int requestId);
}

package com.example.swaptime.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.swaptime.data.model.Offer;

import java.util.List;

@Dao
public interface OfferDao {
    @Insert
    void insert(Offer offer);

    @Query("SELECT * FROM offres WHERE id_demande = :requestId ORDER BY date_offre DESC")
    LiveData<List<Offer>> getOffersForRequest(int requestId);

    @Query("SELECT * FROM offres WHERE id_user = :userId ORDER BY date_offre DESC")
    LiveData<List<Offer>> getOffersByUser(int userId);

    @Query("SELECT id_demande FROM offres WHERE id_user = :userId")
    LiveData<List<Integer>> getOfferedRequestIds(int userId);

    @Query("SELECT * FROM offres WHERE id_user = :userId AND id_demande = :requestId LIMIT 1")
    LiveData<Offer> getOfferByUserAndRequest(int userId, int requestId);

    @Query("SELECT * FROM offres WHERE id_demande = :requestId AND status = 'ACCEPTED' LIMIT 1")
    Offer getAcceptedOffer(int requestId);

    @Query("SELECT * FROM offres WHERE id_offre = :offerId LIMIT 1")
    LiveData<Offer> getOfferById(int offerId);

    @Query("SELECT o.* FROM offres o INNER JOIN demandes d ON o.id_demande = d.id_demande WHERE d.id_user = :userId ORDER BY o.date_offre DESC")
    LiveData<List<Offer>> getOffersForUserRequests(int userId);

    @androidx.room.Update
    void update(Offer offer);

    // Get all help requests for a specific offer with helper info
    @Query("SELECT offres.*, " +
            "utilisateurs.id_user as helper_id_user, " +
            "utilisateurs.nom as helper_nom, " +
            "utilisateurs.email as helper_email, " +
            "utilisateurs.mot_de_passe as helper_mot_de_passe, " +
            "utilisateurs.bio as helper_bio, " +
            "utilisateurs.skills as helper_skills, " +
            "utilisateurs.profile_picture as helper_profile_picture, " +
            "utilisateurs.rating as helper_rating, " +
            "utilisateurs.join_date as helper_join_date " +
            "FROM offres " +
            "INNER JOIN utilisateurs ON offres.id_user = utilisateurs.id_user " +
            "WHERE offres.id_demande = :requestId " +
            "ORDER BY offres.date_offre DESC")
    LiveData<List<com.example.swaptime.data.model.OfferWithUser>> getHelpRequestsWithUserForOffer(int requestId);

    // Delete specific help request
    @Query("DELETE FROM offres WHERE id_offre = :offerId")
    void deleteHelpRequest(int offerId);
}

package com.example.swaptime.data;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.swaptime.data.dao.MessageDao;
import com.example.swaptime.data.dao.OfferDao;
import com.example.swaptime.data.dao.RequestDao;
import com.example.swaptime.data.dao.SavedRequestDao;
import com.example.swaptime.data.dao.UserDao;
import com.example.swaptime.data.model.Message;
import com.example.swaptime.data.model.Offer;
import com.example.swaptime.data.model.Request;
import com.example.swaptime.data.model.RequestWithUser;
import com.example.swaptime.data.model.SavedRequest;
import com.example.swaptime.data.model.User;

import java.util.List;

public class DataRepository {

    private UserDao userDao;
    private RequestDao requestDao;
    private OfferDao offerDao;
    private MessageDao messageDao;
    private SavedRequestDao savedRequestDao;
    private LiveData<List<Request>> allRequests;
    private LiveData<List<RequestWithUser>> allRequestsWithUser;

    public DataRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        userDao = db.userDao();
        requestDao = db.requestDao();
        offerDao = db.offerDao();
        messageDao = db.messageDao();
        savedRequestDao = db.savedRequestDao();
        allRequests = requestDao.getAllRequests();
        allRequestsWithUser = requestDao.getAllRequestsWithUser();
    }

    // User Operations
    public void insertUser(User user) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            userDao.insert(user);
        });
    }

    public void updateUser(User user) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            userDao.update(user);
        });
    }

    @androidx.annotation.WorkerThread
    public User login(String email, String password) {
        // Note: This should be run on a background thread
        return userDao.login(email, password);
    }

    @androidx.annotation.WorkerThread
    public User getUserByEmail(String email) {
        return userDao.getUserByEmail(email);
    }

    public LiveData<User> getUserById(int userId) {
        return userDao.getUserById(userId);
    }

    // Request Operations
    public void insertRequest(Request request) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            requestDao.insert(request);
        });
    }

    public void updateRequestStatus(int requestId, String status) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            requestDao.updateStatus(requestId, status);
        });
    }

    public LiveData<List<Request>> getAllRequests() {
        return allRequests;
    }

    public LiveData<List<RequestWithUser>> getAllRequestsWithUser() {
        return allRequestsWithUser;
    }

    public LiveData<List<RequestWithUser>> getRequestsWithUserByCategory(String category) {
        return requestDao.getRequestsWithUserByCategory(category);
    }

    public LiveData<List<RequestWithUser>> getRequestsWithUserByUserId(int userId) {
        return requestDao.getRequestsWithUserByUserId(userId);
    }

    public LiveData<List<RequestWithUser>> getSavedRequestsWithUser(int userId) {
        return requestDao.getSavedRequestsWithUser(userId);
    }

    public LiveData<List<RequestWithUser>> getSentRequestsWithUser(int userId) {
        return requestDao.getSentRequestsWithUser(userId);
    }

    public LiveData<List<Request>> getRequestsByUser(int userId) {
        return requestDao.getRequestsByUser(userId);
    }

    // Get all offers excluding current user (for dashboard feed)
    public LiveData<List<RequestWithUser>> getAllOffersExcludingUser(int userId) {
        return requestDao.getAllOffersExcludingUser(userId);
    }

    public LiveData<List<RequestWithUser>> getOffersByCategoryExcludingUser(String category, int userId) {
        return requestDao.getOffersByCategoryExcludingUser(category, userId);
    }

    public void insertOffer(Offer offer) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            offerDao.insert(offer);
        });
    }

    public LiveData<List<Offer>> getOffersForRequest(int requestId) {
        return offerDao.getOffersForRequest(requestId);
    }

    public LiveData<List<Integer>> getOfferedRequestIds(int userId) {
        return offerDao.getOfferedRequestIds(userId);
    }

    public LiveData<Offer> getOfferByUserAndRequest(int userId, int requestId) {
        return offerDao.getOfferByUserAndRequest(userId, requestId);
    }

    public void updateOffer(Offer offer) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            offerDao.update(offer);
        });
    }

    public LiveData<Offer> getOfferById(int offerId) {
        return offerDao.getOfferById(offerId);
    }

    public LiveData<List<Offer>> getOffersForUserRequests(int userId) {
        return offerDao.getOffersForUserRequests(userId);
    }

    // Message Operations
    public void insertMessage(Message message) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            messageDao.insert(message);
        });
    }

    public LiveData<List<Message>> getMessagesForRequest(int requestId) {
        return messageDao.getMessagesForRequest(requestId);
    }

    public LiveData<List<Message>> getMessagesBetweenUsers(int userId1, int userId2) {
        return messageDao.getMessagesBetweenUsers(userId1, userId2);
    }

    public LiveData<List<Message>> getUnreadMessages(int userId) {
        return messageDao.getUnreadMessages(userId);
    }

    // Saved Request Operations
    public void saveRequest(int userId, int requestId) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            savedRequestDao.insert(new SavedRequest(userId, requestId));
        });
    }

    public void unsaveRequest(int userId, int requestId) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            savedRequestDao.delete(userId, requestId);
        });
    }

    public LiveData<List<SavedRequest>> getSavedRequests(int userId) {
        return savedRequestDao.getSavedRequests(userId);
    }

    public LiveData<Boolean> isRequestSaved(int userId, int requestId) {
        return savedRequestDao.isSavedLive(userId, requestId);
    }

    // Notification Operations
    public void insertNotification(com.example.swaptime.data.model.Notification notification) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            AppDatabase.getDatabase(null).notificationDao().insert(notification);
        });
    }

    public LiveData<List<com.example.swaptime.data.model.Notification>> getNotificationsForUser(int userId) {
        return AppDatabase.getDatabase(null).notificationDao().getNotificationsForUser(userId);
    }

    // Offer Management
    public LiveData<List<com.example.swaptime.data.model.OfferWithUser>> getHelpRequestsForOffer(int requestId) {
        return offerDao.getHelpRequestsWithUserForOffer(requestId);
    }

    public void deleteOffer(int requestId) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            requestDao.deleteOffer(requestId);
        });
    }

    public void deleteHelpRequest(int offerId) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            offerDao.deleteHelpRequest(offerId);
        });
    }

    public void confirmTaskCompletion(int requestId, int userId) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            Offer acceptedOffer = offerDao.getAcceptedOffer(requestId);
            if (acceptedOffer != null) {
                boolean isChanged = false;
                // Check if user is helper
                if (acceptedOffer.userId == userId) {
                    if (!acceptedOffer.isCompletedByHelper) {
                        acceptedOffer.isCompletedByHelper = true;
                        isChanged = true;
                    }
                } else {
                    // Check if user is requester (owner)
                    Request request = requestDao.getRequestByIdSync(requestId);
                    if (request != null && request.userId == userId) {
                        if (!acceptedOffer.isCompletedByRequester) {
                            acceptedOffer.isCompletedByRequester = true;
                            isChanged = true;
                        }
                    }
                }

                if (isChanged) {
                    offerDao.update(acceptedOffer);
                    // Check if both confirmed
                    if (acceptedOffer.isCompletedByHelper && acceptedOffer.isCompletedByRequester) {
                        requestDao.updateStatus(requestId, Request.STATUS_COMPLETED);
                        // TODO: Notification logic for task completion
                    }
                }
            }
        });
    }
}

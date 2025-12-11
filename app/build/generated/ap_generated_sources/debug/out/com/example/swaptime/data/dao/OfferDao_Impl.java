package com.example.swaptime.data.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.swaptime.data.model.Offer;
import com.example.swaptime.data.model.OfferWithUser;
import com.example.swaptime.data.model.User;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

@SuppressWarnings({"unchecked", "deprecation"})
public final class OfferDao_Impl implements OfferDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Offer> __insertionAdapterOfOffer;

  private final EntityDeletionOrUpdateAdapter<Offer> __updateAdapterOfOffer;

  private final SharedSQLiteStatement __preparedStmtOfDeleteHelpRequest;

  public OfferDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfOffer = new EntityInsertionAdapter<Offer>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `offres` (`id_offre`,`id_demande`,`id_user`,`message`,`description`,`date_offre`,`is_completed_by_requester`,`is_completed_by_helper`,`status`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Offer entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.requestId);
        statement.bindLong(3, entity.userId);
        if (entity.message == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.message);
        }
        if (entity.description == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.description);
        }
        statement.bindLong(6, entity.timestamp);
        final int _tmp = entity.isCompletedByRequester ? 1 : 0;
        statement.bindLong(7, _tmp);
        final int _tmp_1 = entity.isCompletedByHelper ? 1 : 0;
        statement.bindLong(8, _tmp_1);
        if (entity.status == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.status);
        }
      }
    };
    this.__updateAdapterOfOffer = new EntityDeletionOrUpdateAdapter<Offer>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `offres` SET `id_offre` = ?,`id_demande` = ?,`id_user` = ?,`message` = ?,`description` = ?,`date_offre` = ?,`is_completed_by_requester` = ?,`is_completed_by_helper` = ?,`status` = ? WHERE `id_offre` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Offer entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.requestId);
        statement.bindLong(3, entity.userId);
        if (entity.message == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.message);
        }
        if (entity.description == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.description);
        }
        statement.bindLong(6, entity.timestamp);
        final int _tmp = entity.isCompletedByRequester ? 1 : 0;
        statement.bindLong(7, _tmp);
        final int _tmp_1 = entity.isCompletedByHelper ? 1 : 0;
        statement.bindLong(8, _tmp_1);
        if (entity.status == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.status);
        }
        statement.bindLong(10, entity.id);
      }
    };
    this.__preparedStmtOfDeleteHelpRequest = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM offres WHERE id_offre = ?";
        return _query;
      }
    };
  }

  @Override
  public void insert(final Offer offer) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfOffer.insert(offer);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final Offer offer) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfOffer.handle(offer);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteHelpRequest(final int offerId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteHelpRequest.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, offerId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDeleteHelpRequest.release(_stmt);
    }
  }

  @Override
  public LiveData<List<Offer>> getOffersForRequest(final int requestId) {
    final String _sql = "SELECT * FROM offres WHERE id_demande = ? ORDER BY date_offre DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, requestId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"offres"}, false, new Callable<List<Offer>>() {
      @Override
      @Nullable
      public List<Offer> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_offre");
          final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_offre");
          final int _cursorIndexOfIsCompletedByRequester = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed_by_requester");
          final int _cursorIndexOfIsCompletedByHelper = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed_by_helper");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Offer> _result = new ArrayList<Offer>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Offer _item;
            final int _tmpRequestId;
            _tmpRequestId = _cursor.getInt(_cursorIndexOfRequestId);
            final int _tmpUserId;
            _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
            final String _tmpMessage;
            if (_cursor.isNull(_cursorIndexOfMessage)) {
              _tmpMessage = null;
            } else {
              _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new Offer(_tmpRequestId,_tmpUserId,_tmpMessage,_tmpTimestamp);
            _item.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _item.description = null;
            } else {
              _item.description = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompletedByRequester);
            _item.isCompletedByRequester = _tmp != 0;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsCompletedByHelper);
            _item.isCompletedByHelper = _tmp_1 != 0;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _item.status = null;
            } else {
              _item.status = _cursor.getString(_cursorIndexOfStatus);
            }
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<Offer>> getOffersByUser(final int userId) {
    final String _sql = "SELECT * FROM offres WHERE id_user = ? ORDER BY date_offre DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"offres"}, false, new Callable<List<Offer>>() {
      @Override
      @Nullable
      public List<Offer> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_offre");
          final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_offre");
          final int _cursorIndexOfIsCompletedByRequester = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed_by_requester");
          final int _cursorIndexOfIsCompletedByHelper = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed_by_helper");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Offer> _result = new ArrayList<Offer>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Offer _item;
            final int _tmpRequestId;
            _tmpRequestId = _cursor.getInt(_cursorIndexOfRequestId);
            final int _tmpUserId;
            _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
            final String _tmpMessage;
            if (_cursor.isNull(_cursorIndexOfMessage)) {
              _tmpMessage = null;
            } else {
              _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new Offer(_tmpRequestId,_tmpUserId,_tmpMessage,_tmpTimestamp);
            _item.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _item.description = null;
            } else {
              _item.description = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompletedByRequester);
            _item.isCompletedByRequester = _tmp != 0;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsCompletedByHelper);
            _item.isCompletedByHelper = _tmp_1 != 0;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _item.status = null;
            } else {
              _item.status = _cursor.getString(_cursorIndexOfStatus);
            }
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<Integer>> getOfferedRequestIds(final int userId) {
    final String _sql = "SELECT id_demande FROM offres WHERE id_user = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"offres"}, false, new Callable<List<Integer>>() {
      @Override
      @Nullable
      public List<Integer> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final List<Integer> _result = new ArrayList<Integer>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Integer _item;
            if (_cursor.isNull(0)) {
              _item = null;
            } else {
              _item = _cursor.getInt(0);
            }
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<Offer> getOfferByUserAndRequest(final int userId, final int requestId) {
    final String _sql = "SELECT * FROM offres WHERE id_user = ? AND id_demande = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, requestId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"offres"}, false, new Callable<Offer>() {
      @Override
      @Nullable
      public Offer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_offre");
          final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_offre");
          final int _cursorIndexOfIsCompletedByRequester = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed_by_requester");
          final int _cursorIndexOfIsCompletedByHelper = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed_by_helper");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final Offer _result;
          if (_cursor.moveToFirst()) {
            final int _tmpRequestId;
            _tmpRequestId = _cursor.getInt(_cursorIndexOfRequestId);
            final int _tmpUserId;
            _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
            final String _tmpMessage;
            if (_cursor.isNull(_cursorIndexOfMessage)) {
              _tmpMessage = null;
            } else {
              _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _result = new Offer(_tmpRequestId,_tmpUserId,_tmpMessage,_tmpTimestamp);
            _result.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _result.description = null;
            } else {
              _result.description = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompletedByRequester);
            _result.isCompletedByRequester = _tmp != 0;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsCompletedByHelper);
            _result.isCompletedByHelper = _tmp_1 != 0;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _result.status = null;
            } else {
              _result.status = _cursor.getString(_cursorIndexOfStatus);
            }
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Offer getAcceptedOffer(final int requestId) {
    final String _sql = "SELECT * FROM offres WHERE id_demande = ? AND status = 'ACCEPTED' LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, requestId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_offre");
      final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
      final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
      final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_offre");
      final int _cursorIndexOfIsCompletedByRequester = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed_by_requester");
      final int _cursorIndexOfIsCompletedByHelper = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed_by_helper");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final Offer _result;
      if (_cursor.moveToFirst()) {
        final int _tmpRequestId;
        _tmpRequestId = _cursor.getInt(_cursorIndexOfRequestId);
        final int _tmpUserId;
        _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
        final String _tmpMessage;
        if (_cursor.isNull(_cursorIndexOfMessage)) {
          _tmpMessage = null;
        } else {
          _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
        }
        final long _tmpTimestamp;
        _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
        _result = new Offer(_tmpRequestId,_tmpUserId,_tmpMessage,_tmpTimestamp);
        _result.id = _cursor.getInt(_cursorIndexOfId);
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _result.description = null;
        } else {
          _result.description = _cursor.getString(_cursorIndexOfDescription);
        }
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsCompletedByRequester);
        _result.isCompletedByRequester = _tmp != 0;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsCompletedByHelper);
        _result.isCompletedByHelper = _tmp_1 != 0;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _result.status = null;
        } else {
          _result.status = _cursor.getString(_cursorIndexOfStatus);
        }
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<Offer> getOfferById(final int offerId) {
    final String _sql = "SELECT * FROM offres WHERE id_offre = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, offerId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"offres"}, false, new Callable<Offer>() {
      @Override
      @Nullable
      public Offer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_offre");
          final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_offre");
          final int _cursorIndexOfIsCompletedByRequester = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed_by_requester");
          final int _cursorIndexOfIsCompletedByHelper = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed_by_helper");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final Offer _result;
          if (_cursor.moveToFirst()) {
            final int _tmpRequestId;
            _tmpRequestId = _cursor.getInt(_cursorIndexOfRequestId);
            final int _tmpUserId;
            _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
            final String _tmpMessage;
            if (_cursor.isNull(_cursorIndexOfMessage)) {
              _tmpMessage = null;
            } else {
              _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _result = new Offer(_tmpRequestId,_tmpUserId,_tmpMessage,_tmpTimestamp);
            _result.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _result.description = null;
            } else {
              _result.description = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompletedByRequester);
            _result.isCompletedByRequester = _tmp != 0;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsCompletedByHelper);
            _result.isCompletedByHelper = _tmp_1 != 0;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _result.status = null;
            } else {
              _result.status = _cursor.getString(_cursorIndexOfStatus);
            }
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<Offer>> getOffersForUserRequests(final int userId) {
    final String _sql = "SELECT o.* FROM offres o INNER JOIN demandes d ON o.id_demande = d.id_demande WHERE d.id_user = ? ORDER BY o.date_offre DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"offres",
        "demandes"}, false, new Callable<List<Offer>>() {
      @Override
      @Nullable
      public List<Offer> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_offre");
          final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_offre");
          final int _cursorIndexOfIsCompletedByRequester = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed_by_requester");
          final int _cursorIndexOfIsCompletedByHelper = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed_by_helper");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Offer> _result = new ArrayList<Offer>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Offer _item;
            final int _tmpRequestId;
            _tmpRequestId = _cursor.getInt(_cursorIndexOfRequestId);
            final int _tmpUserId;
            _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
            final String _tmpMessage;
            if (_cursor.isNull(_cursorIndexOfMessage)) {
              _tmpMessage = null;
            } else {
              _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new Offer(_tmpRequestId,_tmpUserId,_tmpMessage,_tmpTimestamp);
            _item.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _item.description = null;
            } else {
              _item.description = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompletedByRequester);
            _item.isCompletedByRequester = _tmp != 0;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsCompletedByHelper);
            _item.isCompletedByHelper = _tmp_1 != 0;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _item.status = null;
            } else {
              _item.status = _cursor.getString(_cursorIndexOfStatus);
            }
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<OfferWithUser>> getHelpRequestsWithUserForOffer(final int requestId) {
    final String _sql = "SELECT offres.*, utilisateurs.id_user as helper_id_user, utilisateurs.nom as helper_nom, utilisateurs.email as helper_email, utilisateurs.mot_de_passe as helper_mot_de_passe, utilisateurs.bio as helper_bio, utilisateurs.skills as helper_skills, utilisateurs.profile_picture as helper_profile_picture, utilisateurs.rating as helper_rating, utilisateurs.join_date as helper_join_date FROM offres INNER JOIN utilisateurs ON offres.id_user = utilisateurs.id_user WHERE offres.id_demande = ? ORDER BY offres.date_offre DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, requestId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"offres",
        "utilisateurs"}, false, new Callable<List<OfferWithUser>>() {
      @Override
      @Nullable
      public List<OfferWithUser> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_offre");
          final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_offre");
          final int _cursorIndexOfIsCompletedByRequester = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed_by_requester");
          final int _cursorIndexOfIsCompletedByHelper = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed_by_helper");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfId_1 = CursorUtil.getColumnIndexOrThrow(_cursor, "helper_id_user");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "helper_nom");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "helper_email");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "helper_mot_de_passe");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "helper_bio");
          final int _cursorIndexOfSkills = CursorUtil.getColumnIndexOrThrow(_cursor, "helper_skills");
          final int _cursorIndexOfProfilePicture = CursorUtil.getColumnIndexOrThrow(_cursor, "helper_profile_picture");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "helper_rating");
          final int _cursorIndexOfJoinDate = CursorUtil.getColumnIndexOrThrow(_cursor, "helper_join_date");
          final List<OfferWithUser> _result = new ArrayList<OfferWithUser>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final OfferWithUser _item;
            final Offer _tmpOffer;
            if (!(_cursor.isNull(_cursorIndexOfId) && _cursor.isNull(_cursorIndexOfRequestId) && _cursor.isNull(_cursorIndexOfUserId) && _cursor.isNull(_cursorIndexOfMessage) && _cursor.isNull(_cursorIndexOfDescription) && _cursor.isNull(_cursorIndexOfTimestamp) && _cursor.isNull(_cursorIndexOfIsCompletedByRequester) && _cursor.isNull(_cursorIndexOfIsCompletedByHelper) && _cursor.isNull(_cursorIndexOfStatus))) {
              final int _tmpRequestId;
              _tmpRequestId = _cursor.getInt(_cursorIndexOfRequestId);
              final int _tmpUserId;
              _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
              final String _tmpMessage;
              if (_cursor.isNull(_cursorIndexOfMessage)) {
                _tmpMessage = null;
              } else {
                _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
              }
              final long _tmpTimestamp;
              _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
              _tmpOffer = new Offer(_tmpRequestId,_tmpUserId,_tmpMessage,_tmpTimestamp);
              _tmpOffer.id = _cursor.getInt(_cursorIndexOfId);
              if (_cursor.isNull(_cursorIndexOfDescription)) {
                _tmpOffer.description = null;
              } else {
                _tmpOffer.description = _cursor.getString(_cursorIndexOfDescription);
              }
              final int _tmp;
              _tmp = _cursor.getInt(_cursorIndexOfIsCompletedByRequester);
              _tmpOffer.isCompletedByRequester = _tmp != 0;
              final int _tmp_1;
              _tmp_1 = _cursor.getInt(_cursorIndexOfIsCompletedByHelper);
              _tmpOffer.isCompletedByHelper = _tmp_1 != 0;
              if (_cursor.isNull(_cursorIndexOfStatus)) {
                _tmpOffer.status = null;
              } else {
                _tmpOffer.status = _cursor.getString(_cursorIndexOfStatus);
              }
            } else {
              _tmpOffer = null;
            }
            final User _tmpHelper;
            if (!(_cursor.isNull(_cursorIndexOfId_1) && _cursor.isNull(_cursorIndexOfName) && _cursor.isNull(_cursorIndexOfEmail) && _cursor.isNull(_cursorIndexOfPassword) && _cursor.isNull(_cursorIndexOfBio) && _cursor.isNull(_cursorIndexOfSkills) && _cursor.isNull(_cursorIndexOfProfilePicture) && _cursor.isNull(_cursorIndexOfRating) && _cursor.isNull(_cursorIndexOfJoinDate))) {
              final String _tmpName;
              if (_cursor.isNull(_cursorIndexOfName)) {
                _tmpName = null;
              } else {
                _tmpName = _cursor.getString(_cursorIndexOfName);
              }
              final String _tmpEmail;
              if (_cursor.isNull(_cursorIndexOfEmail)) {
                _tmpEmail = null;
              } else {
                _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
              }
              final String _tmpPassword;
              if (_cursor.isNull(_cursorIndexOfPassword)) {
                _tmpPassword = null;
              } else {
                _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
              }
              _tmpHelper = new User(_tmpName,_tmpEmail,_tmpPassword);
              _tmpHelper.id = _cursor.getInt(_cursorIndexOfId_1);
              if (_cursor.isNull(_cursorIndexOfBio)) {
                _tmpHelper.bio = null;
              } else {
                _tmpHelper.bio = _cursor.getString(_cursorIndexOfBio);
              }
              if (_cursor.isNull(_cursorIndexOfSkills)) {
                _tmpHelper.skills = null;
              } else {
                _tmpHelper.skills = _cursor.getString(_cursorIndexOfSkills);
              }
              if (_cursor.isNull(_cursorIndexOfProfilePicture)) {
                _tmpHelper.profilePicture = null;
              } else {
                _tmpHelper.profilePicture = _cursor.getString(_cursorIndexOfProfilePicture);
              }
              _tmpHelper.rating = _cursor.getFloat(_cursorIndexOfRating);
              _tmpHelper.joinDate = _cursor.getLong(_cursorIndexOfJoinDate);
            } else {
              _tmpHelper = null;
            }
            _item = new OfferWithUser();
            _item.offer = _tmpOffer;
            _item.helper = _tmpHelper;
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}

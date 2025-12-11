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
import com.example.swaptime.data.model.Request;
import com.example.swaptime.data.model.RequestWithUser;
import com.example.swaptime.data.model.User;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

@SuppressWarnings({"unchecked", "deprecation"})
public final class RequestDao_Impl implements RequestDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Request> __insertionAdapterOfRequest;

  private final EntityDeletionOrUpdateAdapter<Request> __updateAdapterOfRequest;

  private final SharedSQLiteStatement __preparedStmtOfUpdateStatus;

  private final SharedSQLiteStatement __preparedStmtOfDeleteOffer;

  public RequestDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfRequest = new EntityInsertionAdapter<Request>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `demandes` (`id_demande`,`id_user`,`titre`,`description`,`categorie`,`date_pub`,`status`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Request entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.userId);
        if (entity.title == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.title);
        }
        if (entity.description == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.description);
        }
        if (entity.category == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.category);
        }
        statement.bindLong(6, entity.timestamp);
        if (entity.status == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.status);
        }
      }
    };
    this.__updateAdapterOfRequest = new EntityDeletionOrUpdateAdapter<Request>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `demandes` SET `id_demande` = ?,`id_user` = ?,`titre` = ?,`description` = ?,`categorie` = ?,`date_pub` = ?,`status` = ? WHERE `id_demande` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Request entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.userId);
        if (entity.title == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.title);
        }
        if (entity.description == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.description);
        }
        if (entity.category == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.category);
        }
        statement.bindLong(6, entity.timestamp);
        if (entity.status == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.status);
        }
        statement.bindLong(8, entity.id);
      }
    };
    this.__preparedStmtOfUpdateStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE demandes SET status = ? WHERE id_demande = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteOffer = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM demandes WHERE id_demande = ?";
        return _query;
      }
    };
  }

  @Override
  public void insert(final Request request) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfRequest.insert(request);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final Request request) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfRequest.handle(request);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateStatus(final int requestId, final String status) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateStatus.acquire();
    int _argIndex = 1;
    if (status == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, status);
    }
    _argIndex = 2;
    _stmt.bindLong(_argIndex, requestId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfUpdateStatus.release(_stmt);
    }
  }

  @Override
  public void deleteOffer(final int requestId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteOffer.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, requestId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDeleteOffer.release(_stmt);
    }
  }

  @Override
  public LiveData<Request> getRequestById(final int requestId) {
    final String _sql = "SELECT * FROM demandes WHERE id_demande = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, requestId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"demandes"}, false, new Callable<Request>() {
      @Override
      @Nullable
      public Request call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "titre");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "categorie");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_pub");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final Request _result;
          if (_cursor.moveToFirst()) {
            final int _tmpUserId;
            _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _result = new Request(_tmpUserId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpTimestamp);
            _result.id = _cursor.getInt(_cursorIndexOfId);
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
  public Request getRequestByIdSync(final int requestId) {
    final String _sql = "SELECT * FROM demandes WHERE id_demande = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, requestId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
      final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
      final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "titre");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "categorie");
      final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_pub");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final Request _result;
      if (_cursor.moveToFirst()) {
        final int _tmpUserId;
        _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
        final String _tmpTitle;
        if (_cursor.isNull(_cursorIndexOfTitle)) {
          _tmpTitle = null;
        } else {
          _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
        }
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        final String _tmpCategory;
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _tmpCategory = null;
        } else {
          _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
        }
        final long _tmpTimestamp;
        _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
        _result = new Request(_tmpUserId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpTimestamp);
        _result.id = _cursor.getInt(_cursorIndexOfId);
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
  public LiveData<List<Request>> getAllRequests() {
    final String _sql = "SELECT * FROM demandes ORDER BY date_pub DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"demandes"}, false, new Callable<List<Request>>() {
      @Override
      @Nullable
      public List<Request> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "titre");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "categorie");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_pub");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Request> _result = new ArrayList<Request>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Request _item;
            final int _tmpUserId;
            _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new Request(_tmpUserId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpTimestamp);
            _item.id = _cursor.getInt(_cursorIndexOfId);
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
  public LiveData<List<Request>> getRequestsByUser(final int userId) {
    final String _sql = "SELECT * FROM demandes WHERE id_user = ? ORDER BY date_pub DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"demandes"}, false, new Callable<List<Request>>() {
      @Override
      @Nullable
      public List<Request> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "titre");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "categorie");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_pub");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Request> _result = new ArrayList<Request>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Request _item;
            final int _tmpUserId;
            _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new Request(_tmpUserId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpTimestamp);
            _item.id = _cursor.getInt(_cursorIndexOfId);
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
  public LiveData<List<Request>> getRequestsByCategory(final String category) {
    final String _sql = "SELECT * FROM demandes WHERE categorie = ? ORDER BY date_pub DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (category == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, category);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"demandes"}, false, new Callable<List<Request>>() {
      @Override
      @Nullable
      public List<Request> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "titre");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "categorie");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_pub");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Request> _result = new ArrayList<Request>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Request _item;
            final int _tmpUserId;
            _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new Request(_tmpUserId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpTimestamp);
            _item.id = _cursor.getInt(_cursorIndexOfId);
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
  public LiveData<List<RequestWithUser>> getAllRequestsWithUser() {
    final String _sql = "SELECT demandes.*, utilisateurs.id_user as user_id_user, utilisateurs.nom as user_nom, utilisateurs.email as user_email, utilisateurs.mot_de_passe as user_mot_de_passe, utilisateurs.bio as user_bio, utilisateurs.skills as user_skills, utilisateurs.profile_picture as user_profile_picture, utilisateurs.rating as user_rating, utilisateurs.join_date as user_join_date FROM demandes INNER JOIN utilisateurs ON demandes.id_user = utilisateurs.id_user ORDER BY demandes.date_pub DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"demandes",
        "utilisateurs"}, false, new Callable<List<RequestWithUser>>() {
      @Override
      @Nullable
      public List<RequestWithUser> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "titre");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "categorie");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_pub");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfId_1 = CursorUtil.getColumnIndexOrThrow(_cursor, "user_id_user");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "user_nom");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "user_email");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "user_mot_de_passe");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "user_bio");
          final int _cursorIndexOfSkills = CursorUtil.getColumnIndexOrThrow(_cursor, "user_skills");
          final int _cursorIndexOfProfilePicture = CursorUtil.getColumnIndexOrThrow(_cursor, "user_profile_picture");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "user_rating");
          final int _cursorIndexOfJoinDate = CursorUtil.getColumnIndexOrThrow(_cursor, "user_join_date");
          final List<RequestWithUser> _result = new ArrayList<RequestWithUser>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RequestWithUser _item;
            final Request _tmpRequest;
            if (!(_cursor.isNull(_cursorIndexOfId) && _cursor.isNull(_cursorIndexOfUserId) && _cursor.isNull(_cursorIndexOfTitle) && _cursor.isNull(_cursorIndexOfDescription) && _cursor.isNull(_cursorIndexOfCategory) && _cursor.isNull(_cursorIndexOfTimestamp) && _cursor.isNull(_cursorIndexOfStatus))) {
              final int _tmpUserId;
              _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
              final String _tmpTitle;
              if (_cursor.isNull(_cursorIndexOfTitle)) {
                _tmpTitle = null;
              } else {
                _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              }
              final String _tmpDescription;
              if (_cursor.isNull(_cursorIndexOfDescription)) {
                _tmpDescription = null;
              } else {
                _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              }
              final String _tmpCategory;
              if (_cursor.isNull(_cursorIndexOfCategory)) {
                _tmpCategory = null;
              } else {
                _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
              }
              final long _tmpTimestamp;
              _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
              _tmpRequest = new Request(_tmpUserId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpTimestamp);
              _tmpRequest.id = _cursor.getInt(_cursorIndexOfId);
              if (_cursor.isNull(_cursorIndexOfStatus)) {
                _tmpRequest.status = null;
              } else {
                _tmpRequest.status = _cursor.getString(_cursorIndexOfStatus);
              }
            } else {
              _tmpRequest = null;
            }
            final User _tmpUser;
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
              _tmpUser = new User(_tmpName,_tmpEmail,_tmpPassword);
              _tmpUser.id = _cursor.getInt(_cursorIndexOfId_1);
              if (_cursor.isNull(_cursorIndexOfBio)) {
                _tmpUser.bio = null;
              } else {
                _tmpUser.bio = _cursor.getString(_cursorIndexOfBio);
              }
              if (_cursor.isNull(_cursorIndexOfSkills)) {
                _tmpUser.skills = null;
              } else {
                _tmpUser.skills = _cursor.getString(_cursorIndexOfSkills);
              }
              if (_cursor.isNull(_cursorIndexOfProfilePicture)) {
                _tmpUser.profilePicture = null;
              } else {
                _tmpUser.profilePicture = _cursor.getString(_cursorIndexOfProfilePicture);
              }
              _tmpUser.rating = _cursor.getFloat(_cursorIndexOfRating);
              _tmpUser.joinDate = _cursor.getLong(_cursorIndexOfJoinDate);
            } else {
              _tmpUser = null;
            }
            _item = new RequestWithUser();
            _item.request = _tmpRequest;
            _item.user = _tmpUser;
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
  public LiveData<List<RequestWithUser>> getRequestsWithUserByCategory(final String category) {
    final String _sql = "SELECT demandes.*, utilisateurs.id_user as user_id_user, utilisateurs.nom as user_nom, utilisateurs.email as user_email, utilisateurs.mot_de_passe as user_mot_de_passe, utilisateurs.bio as user_bio, utilisateurs.skills as user_skills, utilisateurs.profile_picture as user_profile_picture, utilisateurs.rating as user_rating, utilisateurs.join_date as user_join_date FROM demandes INNER JOIN utilisateurs ON demandes.id_user = utilisateurs.id_user WHERE demandes.categorie = ? ORDER BY demandes.date_pub DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (category == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, category);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"demandes",
        "utilisateurs"}, false, new Callable<List<RequestWithUser>>() {
      @Override
      @Nullable
      public List<RequestWithUser> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "titre");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "categorie");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_pub");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfId_1 = CursorUtil.getColumnIndexOrThrow(_cursor, "user_id_user");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "user_nom");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "user_email");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "user_mot_de_passe");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "user_bio");
          final int _cursorIndexOfSkills = CursorUtil.getColumnIndexOrThrow(_cursor, "user_skills");
          final int _cursorIndexOfProfilePicture = CursorUtil.getColumnIndexOrThrow(_cursor, "user_profile_picture");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "user_rating");
          final int _cursorIndexOfJoinDate = CursorUtil.getColumnIndexOrThrow(_cursor, "user_join_date");
          final List<RequestWithUser> _result = new ArrayList<RequestWithUser>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RequestWithUser _item;
            final Request _tmpRequest;
            if (!(_cursor.isNull(_cursorIndexOfId) && _cursor.isNull(_cursorIndexOfUserId) && _cursor.isNull(_cursorIndexOfTitle) && _cursor.isNull(_cursorIndexOfDescription) && _cursor.isNull(_cursorIndexOfCategory) && _cursor.isNull(_cursorIndexOfTimestamp) && _cursor.isNull(_cursorIndexOfStatus))) {
              final int _tmpUserId;
              _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
              final String _tmpTitle;
              if (_cursor.isNull(_cursorIndexOfTitle)) {
                _tmpTitle = null;
              } else {
                _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              }
              final String _tmpDescription;
              if (_cursor.isNull(_cursorIndexOfDescription)) {
                _tmpDescription = null;
              } else {
                _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              }
              final String _tmpCategory;
              if (_cursor.isNull(_cursorIndexOfCategory)) {
                _tmpCategory = null;
              } else {
                _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
              }
              final long _tmpTimestamp;
              _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
              _tmpRequest = new Request(_tmpUserId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpTimestamp);
              _tmpRequest.id = _cursor.getInt(_cursorIndexOfId);
              if (_cursor.isNull(_cursorIndexOfStatus)) {
                _tmpRequest.status = null;
              } else {
                _tmpRequest.status = _cursor.getString(_cursorIndexOfStatus);
              }
            } else {
              _tmpRequest = null;
            }
            final User _tmpUser;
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
              _tmpUser = new User(_tmpName,_tmpEmail,_tmpPassword);
              _tmpUser.id = _cursor.getInt(_cursorIndexOfId_1);
              if (_cursor.isNull(_cursorIndexOfBio)) {
                _tmpUser.bio = null;
              } else {
                _tmpUser.bio = _cursor.getString(_cursorIndexOfBio);
              }
              if (_cursor.isNull(_cursorIndexOfSkills)) {
                _tmpUser.skills = null;
              } else {
                _tmpUser.skills = _cursor.getString(_cursorIndexOfSkills);
              }
              if (_cursor.isNull(_cursorIndexOfProfilePicture)) {
                _tmpUser.profilePicture = null;
              } else {
                _tmpUser.profilePicture = _cursor.getString(_cursorIndexOfProfilePicture);
              }
              _tmpUser.rating = _cursor.getFloat(_cursorIndexOfRating);
              _tmpUser.joinDate = _cursor.getLong(_cursorIndexOfJoinDate);
            } else {
              _tmpUser = null;
            }
            _item = new RequestWithUser();
            _item.request = _tmpRequest;
            _item.user = _tmpUser;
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
  public LiveData<List<RequestWithUser>> getSavedRequestsWithUser(final int userId) {
    final String _sql = "SELECT demandes.*, utilisateurs.id_user as user_id_user, utilisateurs.nom as user_nom, utilisateurs.email as user_email, utilisateurs.mot_de_passe as user_mot_de_passe, utilisateurs.bio as user_bio, utilisateurs.skills as user_skills, utilisateurs.profile_picture as user_profile_picture, utilisateurs.rating as user_rating, utilisateurs.join_date as user_join_date FROM demandes INNER JOIN utilisateurs ON demandes.id_user = utilisateurs.id_user INNER JOIN saved_requests ON demandes.id_demande = saved_requests.request_id WHERE saved_requests.user_id = ? ORDER BY saved_requests.saved_at DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"demandes", "utilisateurs",
        "saved_requests"}, false, new Callable<List<RequestWithUser>>() {
      @Override
      @Nullable
      public List<RequestWithUser> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "titre");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "categorie");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_pub");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfId_1 = CursorUtil.getColumnIndexOrThrow(_cursor, "user_id_user");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "user_nom");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "user_email");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "user_mot_de_passe");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "user_bio");
          final int _cursorIndexOfSkills = CursorUtil.getColumnIndexOrThrow(_cursor, "user_skills");
          final int _cursorIndexOfProfilePicture = CursorUtil.getColumnIndexOrThrow(_cursor, "user_profile_picture");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "user_rating");
          final int _cursorIndexOfJoinDate = CursorUtil.getColumnIndexOrThrow(_cursor, "user_join_date");
          final List<RequestWithUser> _result = new ArrayList<RequestWithUser>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RequestWithUser _item;
            final Request _tmpRequest;
            if (!(_cursor.isNull(_cursorIndexOfId) && _cursor.isNull(_cursorIndexOfUserId) && _cursor.isNull(_cursorIndexOfTitle) && _cursor.isNull(_cursorIndexOfDescription) && _cursor.isNull(_cursorIndexOfCategory) && _cursor.isNull(_cursorIndexOfTimestamp) && _cursor.isNull(_cursorIndexOfStatus))) {
              final int _tmpUserId;
              _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
              final String _tmpTitle;
              if (_cursor.isNull(_cursorIndexOfTitle)) {
                _tmpTitle = null;
              } else {
                _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              }
              final String _tmpDescription;
              if (_cursor.isNull(_cursorIndexOfDescription)) {
                _tmpDescription = null;
              } else {
                _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              }
              final String _tmpCategory;
              if (_cursor.isNull(_cursorIndexOfCategory)) {
                _tmpCategory = null;
              } else {
                _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
              }
              final long _tmpTimestamp;
              _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
              _tmpRequest = new Request(_tmpUserId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpTimestamp);
              _tmpRequest.id = _cursor.getInt(_cursorIndexOfId);
              if (_cursor.isNull(_cursorIndexOfStatus)) {
                _tmpRequest.status = null;
              } else {
                _tmpRequest.status = _cursor.getString(_cursorIndexOfStatus);
              }
            } else {
              _tmpRequest = null;
            }
            final User _tmpUser;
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
              _tmpUser = new User(_tmpName,_tmpEmail,_tmpPassword);
              _tmpUser.id = _cursor.getInt(_cursorIndexOfId_1);
              if (_cursor.isNull(_cursorIndexOfBio)) {
                _tmpUser.bio = null;
              } else {
                _tmpUser.bio = _cursor.getString(_cursorIndexOfBio);
              }
              if (_cursor.isNull(_cursorIndexOfSkills)) {
                _tmpUser.skills = null;
              } else {
                _tmpUser.skills = _cursor.getString(_cursorIndexOfSkills);
              }
              if (_cursor.isNull(_cursorIndexOfProfilePicture)) {
                _tmpUser.profilePicture = null;
              } else {
                _tmpUser.profilePicture = _cursor.getString(_cursorIndexOfProfilePicture);
              }
              _tmpUser.rating = _cursor.getFloat(_cursorIndexOfRating);
              _tmpUser.joinDate = _cursor.getLong(_cursorIndexOfJoinDate);
            } else {
              _tmpUser = null;
            }
            _item = new RequestWithUser();
            _item.request = _tmpRequest;
            _item.user = _tmpUser;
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
  public LiveData<List<RequestWithUser>> getSentRequestsWithUser(final int userId) {
    final String _sql = "SELECT DISTINCT demandes.*, utilisateurs.id_user as user_id_user, utilisateurs.nom as user_nom, utilisateurs.email as user_email, utilisateurs.mot_de_passe as user_mot_de_passe, utilisateurs.bio as user_bio, utilisateurs.skills as user_skills, utilisateurs.profile_picture as user_profile_picture, utilisateurs.rating as user_rating, utilisateurs.join_date as user_join_date FROM demandes INNER JOIN utilisateurs ON demandes.id_user = utilisateurs.id_user INNER JOIN messages ON demandes.id_demande = messages.request_id WHERE messages.sender_id = ? ORDER BY messages.timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"demandes", "utilisateurs",
        "messages"}, false, new Callable<List<RequestWithUser>>() {
      @Override
      @Nullable
      public List<RequestWithUser> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "titre");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "categorie");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_pub");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfId_1 = CursorUtil.getColumnIndexOrThrow(_cursor, "user_id_user");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "user_nom");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "user_email");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "user_mot_de_passe");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "user_bio");
          final int _cursorIndexOfSkills = CursorUtil.getColumnIndexOrThrow(_cursor, "user_skills");
          final int _cursorIndexOfProfilePicture = CursorUtil.getColumnIndexOrThrow(_cursor, "user_profile_picture");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "user_rating");
          final int _cursorIndexOfJoinDate = CursorUtil.getColumnIndexOrThrow(_cursor, "user_join_date");
          final List<RequestWithUser> _result = new ArrayList<RequestWithUser>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RequestWithUser _item;
            final Request _tmpRequest;
            if (!(_cursor.isNull(_cursorIndexOfId) && _cursor.isNull(_cursorIndexOfUserId) && _cursor.isNull(_cursorIndexOfTitle) && _cursor.isNull(_cursorIndexOfDescription) && _cursor.isNull(_cursorIndexOfCategory) && _cursor.isNull(_cursorIndexOfTimestamp) && _cursor.isNull(_cursorIndexOfStatus))) {
              final int _tmpUserId;
              _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
              final String _tmpTitle;
              if (_cursor.isNull(_cursorIndexOfTitle)) {
                _tmpTitle = null;
              } else {
                _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              }
              final String _tmpDescription;
              if (_cursor.isNull(_cursorIndexOfDescription)) {
                _tmpDescription = null;
              } else {
                _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              }
              final String _tmpCategory;
              if (_cursor.isNull(_cursorIndexOfCategory)) {
                _tmpCategory = null;
              } else {
                _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
              }
              final long _tmpTimestamp;
              _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
              _tmpRequest = new Request(_tmpUserId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpTimestamp);
              _tmpRequest.id = _cursor.getInt(_cursorIndexOfId);
              if (_cursor.isNull(_cursorIndexOfStatus)) {
                _tmpRequest.status = null;
              } else {
                _tmpRequest.status = _cursor.getString(_cursorIndexOfStatus);
              }
            } else {
              _tmpRequest = null;
            }
            final User _tmpUser;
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
              _tmpUser = new User(_tmpName,_tmpEmail,_tmpPassword);
              _tmpUser.id = _cursor.getInt(_cursorIndexOfId_1);
              if (_cursor.isNull(_cursorIndexOfBio)) {
                _tmpUser.bio = null;
              } else {
                _tmpUser.bio = _cursor.getString(_cursorIndexOfBio);
              }
              if (_cursor.isNull(_cursorIndexOfSkills)) {
                _tmpUser.skills = null;
              } else {
                _tmpUser.skills = _cursor.getString(_cursorIndexOfSkills);
              }
              if (_cursor.isNull(_cursorIndexOfProfilePicture)) {
                _tmpUser.profilePicture = null;
              } else {
                _tmpUser.profilePicture = _cursor.getString(_cursorIndexOfProfilePicture);
              }
              _tmpUser.rating = _cursor.getFloat(_cursorIndexOfRating);
              _tmpUser.joinDate = _cursor.getLong(_cursorIndexOfJoinDate);
            } else {
              _tmpUser = null;
            }
            _item = new RequestWithUser();
            _item.request = _tmpRequest;
            _item.user = _tmpUser;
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
  public LiveData<List<RequestWithUser>> getRequestsWithUserByUserId(final int userId) {
    final String _sql = "SELECT demandes.*, utilisateurs.id_user as user_id_user, utilisateurs.nom as user_nom, utilisateurs.email as user_email, utilisateurs.mot_de_passe as user_mot_de_passe, utilisateurs.bio as user_bio, utilisateurs.skills as user_skills, utilisateurs.profile_picture as user_profile_picture, utilisateurs.rating as user_rating, utilisateurs.join_date as user_join_date FROM demandes INNER JOIN utilisateurs ON demandes.id_user = utilisateurs.id_user WHERE demandes.id_user = ? ORDER BY demandes.date_pub DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"demandes",
        "utilisateurs"}, false, new Callable<List<RequestWithUser>>() {
      @Override
      @Nullable
      public List<RequestWithUser> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "titre");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "categorie");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_pub");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfId_1 = CursorUtil.getColumnIndexOrThrow(_cursor, "user_id_user");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "user_nom");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "user_email");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "user_mot_de_passe");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "user_bio");
          final int _cursorIndexOfSkills = CursorUtil.getColumnIndexOrThrow(_cursor, "user_skills");
          final int _cursorIndexOfProfilePicture = CursorUtil.getColumnIndexOrThrow(_cursor, "user_profile_picture");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "user_rating");
          final int _cursorIndexOfJoinDate = CursorUtil.getColumnIndexOrThrow(_cursor, "user_join_date");
          final List<RequestWithUser> _result = new ArrayList<RequestWithUser>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RequestWithUser _item;
            final Request _tmpRequest;
            if (!(_cursor.isNull(_cursorIndexOfId) && _cursor.isNull(_cursorIndexOfUserId) && _cursor.isNull(_cursorIndexOfTitle) && _cursor.isNull(_cursorIndexOfDescription) && _cursor.isNull(_cursorIndexOfCategory) && _cursor.isNull(_cursorIndexOfTimestamp) && _cursor.isNull(_cursorIndexOfStatus))) {
              final int _tmpUserId;
              _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
              final String _tmpTitle;
              if (_cursor.isNull(_cursorIndexOfTitle)) {
                _tmpTitle = null;
              } else {
                _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              }
              final String _tmpDescription;
              if (_cursor.isNull(_cursorIndexOfDescription)) {
                _tmpDescription = null;
              } else {
                _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              }
              final String _tmpCategory;
              if (_cursor.isNull(_cursorIndexOfCategory)) {
                _tmpCategory = null;
              } else {
                _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
              }
              final long _tmpTimestamp;
              _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
              _tmpRequest = new Request(_tmpUserId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpTimestamp);
              _tmpRequest.id = _cursor.getInt(_cursorIndexOfId);
              if (_cursor.isNull(_cursorIndexOfStatus)) {
                _tmpRequest.status = null;
              } else {
                _tmpRequest.status = _cursor.getString(_cursorIndexOfStatus);
              }
            } else {
              _tmpRequest = null;
            }
            final User _tmpUser;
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
              _tmpUser = new User(_tmpName,_tmpEmail,_tmpPassword);
              _tmpUser.id = _cursor.getInt(_cursorIndexOfId_1);
              if (_cursor.isNull(_cursorIndexOfBio)) {
                _tmpUser.bio = null;
              } else {
                _tmpUser.bio = _cursor.getString(_cursorIndexOfBio);
              }
              if (_cursor.isNull(_cursorIndexOfSkills)) {
                _tmpUser.skills = null;
              } else {
                _tmpUser.skills = _cursor.getString(_cursorIndexOfSkills);
              }
              if (_cursor.isNull(_cursorIndexOfProfilePicture)) {
                _tmpUser.profilePicture = null;
              } else {
                _tmpUser.profilePicture = _cursor.getString(_cursorIndexOfProfilePicture);
              }
              _tmpUser.rating = _cursor.getFloat(_cursorIndexOfRating);
              _tmpUser.joinDate = _cursor.getLong(_cursorIndexOfJoinDate);
            } else {
              _tmpUser = null;
            }
            _item = new RequestWithUser();
            _item.request = _tmpRequest;
            _item.user = _tmpUser;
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
  public LiveData<List<RequestWithUser>> getAllOffersExcludingUser(final int excludeUserId) {
    final String _sql = "SELECT demandes.*, utilisateurs.id_user as user_id_user, utilisateurs.nom as user_nom, utilisateurs.email as user_email, utilisateurs.mot_de_passe as user_mot_de_passe, utilisateurs.bio as user_bio, utilisateurs.skills as user_skills, utilisateurs.profile_picture as user_profile_picture, utilisateurs.rating as user_rating, utilisateurs.join_date as user_join_date FROM demandes INNER JOIN utilisateurs ON demandes.id_user = utilisateurs.id_user WHERE demandes.id_user != ? ORDER BY demandes.date_pub DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, excludeUserId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"demandes",
        "utilisateurs"}, false, new Callable<List<RequestWithUser>>() {
      @Override
      @Nullable
      public List<RequestWithUser> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "titre");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "categorie");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_pub");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfId_1 = CursorUtil.getColumnIndexOrThrow(_cursor, "user_id_user");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "user_nom");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "user_email");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "user_mot_de_passe");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "user_bio");
          final int _cursorIndexOfSkills = CursorUtil.getColumnIndexOrThrow(_cursor, "user_skills");
          final int _cursorIndexOfProfilePicture = CursorUtil.getColumnIndexOrThrow(_cursor, "user_profile_picture");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "user_rating");
          final int _cursorIndexOfJoinDate = CursorUtil.getColumnIndexOrThrow(_cursor, "user_join_date");
          final List<RequestWithUser> _result = new ArrayList<RequestWithUser>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RequestWithUser _item;
            final Request _tmpRequest;
            if (!(_cursor.isNull(_cursorIndexOfId) && _cursor.isNull(_cursorIndexOfUserId) && _cursor.isNull(_cursorIndexOfTitle) && _cursor.isNull(_cursorIndexOfDescription) && _cursor.isNull(_cursorIndexOfCategory) && _cursor.isNull(_cursorIndexOfTimestamp) && _cursor.isNull(_cursorIndexOfStatus))) {
              final int _tmpUserId;
              _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
              final String _tmpTitle;
              if (_cursor.isNull(_cursorIndexOfTitle)) {
                _tmpTitle = null;
              } else {
                _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              }
              final String _tmpDescription;
              if (_cursor.isNull(_cursorIndexOfDescription)) {
                _tmpDescription = null;
              } else {
                _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              }
              final String _tmpCategory;
              if (_cursor.isNull(_cursorIndexOfCategory)) {
                _tmpCategory = null;
              } else {
                _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
              }
              final long _tmpTimestamp;
              _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
              _tmpRequest = new Request(_tmpUserId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpTimestamp);
              _tmpRequest.id = _cursor.getInt(_cursorIndexOfId);
              if (_cursor.isNull(_cursorIndexOfStatus)) {
                _tmpRequest.status = null;
              } else {
                _tmpRequest.status = _cursor.getString(_cursorIndexOfStatus);
              }
            } else {
              _tmpRequest = null;
            }
            final User _tmpUser;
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
              _tmpUser = new User(_tmpName,_tmpEmail,_tmpPassword);
              _tmpUser.id = _cursor.getInt(_cursorIndexOfId_1);
              if (_cursor.isNull(_cursorIndexOfBio)) {
                _tmpUser.bio = null;
              } else {
                _tmpUser.bio = _cursor.getString(_cursorIndexOfBio);
              }
              if (_cursor.isNull(_cursorIndexOfSkills)) {
                _tmpUser.skills = null;
              } else {
                _tmpUser.skills = _cursor.getString(_cursorIndexOfSkills);
              }
              if (_cursor.isNull(_cursorIndexOfProfilePicture)) {
                _tmpUser.profilePicture = null;
              } else {
                _tmpUser.profilePicture = _cursor.getString(_cursorIndexOfProfilePicture);
              }
              _tmpUser.rating = _cursor.getFloat(_cursorIndexOfRating);
              _tmpUser.joinDate = _cursor.getLong(_cursorIndexOfJoinDate);
            } else {
              _tmpUser = null;
            }
            _item = new RequestWithUser();
            _item.request = _tmpRequest;
            _item.user = _tmpUser;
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
  public LiveData<List<RequestWithUser>> getOffersByCategoryExcludingUser(final String category,
      final int excludeUserId) {
    final String _sql = "SELECT demandes.*, utilisateurs.id_user as user_id_user, utilisateurs.nom as user_nom, utilisateurs.email as user_email, utilisateurs.mot_de_passe as user_mot_de_passe, utilisateurs.bio as user_bio, utilisateurs.skills as user_skills, utilisateurs.profile_picture as user_profile_picture, utilisateurs.rating as user_rating, utilisateurs.join_date as user_join_date FROM demandes INNER JOIN utilisateurs ON demandes.id_user = utilisateurs.id_user WHERE demandes.categorie = ? AND demandes.id_user != ? ORDER BY demandes.date_pub DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (category == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, category);
    }
    _argIndex = 2;
    _statement.bindLong(_argIndex, excludeUserId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"demandes",
        "utilisateurs"}, false, new Callable<List<RequestWithUser>>() {
      @Override
      @Nullable
      public List<RequestWithUser> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_demande");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "titre");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "categorie");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "date_pub");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfId_1 = CursorUtil.getColumnIndexOrThrow(_cursor, "user_id_user");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "user_nom");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "user_email");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "user_mot_de_passe");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "user_bio");
          final int _cursorIndexOfSkills = CursorUtil.getColumnIndexOrThrow(_cursor, "user_skills");
          final int _cursorIndexOfProfilePicture = CursorUtil.getColumnIndexOrThrow(_cursor, "user_profile_picture");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "user_rating");
          final int _cursorIndexOfJoinDate = CursorUtil.getColumnIndexOrThrow(_cursor, "user_join_date");
          final List<RequestWithUser> _result = new ArrayList<RequestWithUser>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RequestWithUser _item;
            final Request _tmpRequest;
            if (!(_cursor.isNull(_cursorIndexOfId) && _cursor.isNull(_cursorIndexOfUserId) && _cursor.isNull(_cursorIndexOfTitle) && _cursor.isNull(_cursorIndexOfDescription) && _cursor.isNull(_cursorIndexOfCategory) && _cursor.isNull(_cursorIndexOfTimestamp) && _cursor.isNull(_cursorIndexOfStatus))) {
              final int _tmpUserId;
              _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
              final String _tmpTitle;
              if (_cursor.isNull(_cursorIndexOfTitle)) {
                _tmpTitle = null;
              } else {
                _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              }
              final String _tmpDescription;
              if (_cursor.isNull(_cursorIndexOfDescription)) {
                _tmpDescription = null;
              } else {
                _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              }
              final String _tmpCategory;
              if (_cursor.isNull(_cursorIndexOfCategory)) {
                _tmpCategory = null;
              } else {
                _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
              }
              final long _tmpTimestamp;
              _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
              _tmpRequest = new Request(_tmpUserId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpTimestamp);
              _tmpRequest.id = _cursor.getInt(_cursorIndexOfId);
              if (_cursor.isNull(_cursorIndexOfStatus)) {
                _tmpRequest.status = null;
              } else {
                _tmpRequest.status = _cursor.getString(_cursorIndexOfStatus);
              }
            } else {
              _tmpRequest = null;
            }
            final User _tmpUser;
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
              _tmpUser = new User(_tmpName,_tmpEmail,_tmpPassword);
              _tmpUser.id = _cursor.getInt(_cursorIndexOfId_1);
              if (_cursor.isNull(_cursorIndexOfBio)) {
                _tmpUser.bio = null;
              } else {
                _tmpUser.bio = _cursor.getString(_cursorIndexOfBio);
              }
              if (_cursor.isNull(_cursorIndexOfSkills)) {
                _tmpUser.skills = null;
              } else {
                _tmpUser.skills = _cursor.getString(_cursorIndexOfSkills);
              }
              if (_cursor.isNull(_cursorIndexOfProfilePicture)) {
                _tmpUser.profilePicture = null;
              } else {
                _tmpUser.profilePicture = _cursor.getString(_cursorIndexOfProfilePicture);
              }
              _tmpUser.rating = _cursor.getFloat(_cursorIndexOfRating);
              _tmpUser.joinDate = _cursor.getLong(_cursorIndexOfJoinDate);
            } else {
              _tmpUser = null;
            }
            _item = new RequestWithUser();
            _item.request = _tmpRequest;
            _item.user = _tmpUser;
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

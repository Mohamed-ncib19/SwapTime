package com.example.swaptime.data.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.swaptime.data.model.User;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

@SuppressWarnings({"unchecked", "deprecation"})
public final class UserDao_Impl implements UserDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<User> __insertionAdapterOfUser;

  private final EntityDeletionOrUpdateAdapter<User> __updateAdapterOfUser;

  public UserDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUser = new EntityInsertionAdapter<User>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `utilisateurs` (`id_user`,`nom`,`email`,`mot_de_passe`,`bio`,`skills`,`profile_picture`,`rating`,`join_date`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final User entity) {
        statement.bindLong(1, entity.id);
        if (entity.name == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.name);
        }
        if (entity.email == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.email);
        }
        if (entity.password == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.password);
        }
        if (entity.bio == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.bio);
        }
        if (entity.skills == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.skills);
        }
        if (entity.profilePicture == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.profilePicture);
        }
        statement.bindDouble(8, entity.rating);
        statement.bindLong(9, entity.joinDate);
      }
    };
    this.__updateAdapterOfUser = new EntityDeletionOrUpdateAdapter<User>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `utilisateurs` SET `id_user` = ?,`nom` = ?,`email` = ?,`mot_de_passe` = ?,`bio` = ?,`skills` = ?,`profile_picture` = ?,`rating` = ?,`join_date` = ? WHERE `id_user` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final User entity) {
        statement.bindLong(1, entity.id);
        if (entity.name == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.name);
        }
        if (entity.email == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.email);
        }
        if (entity.password == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.password);
        }
        if (entity.bio == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.bio);
        }
        if (entity.skills == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.skills);
        }
        if (entity.profilePicture == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.profilePicture);
        }
        statement.bindDouble(8, entity.rating);
        statement.bindLong(9, entity.joinDate);
        statement.bindLong(10, entity.id);
      }
    };
  }

  @Override
  public void insert(final User user) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfUser.insert(user);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final User user) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfUser.handle(user);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public User getUserByEmail(final String email) {
    final String _sql = "SELECT * FROM utilisateurs WHERE email = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (email == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, email);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "nom");
      final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
      final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "mot_de_passe");
      final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "bio");
      final int _cursorIndexOfSkills = CursorUtil.getColumnIndexOrThrow(_cursor, "skills");
      final int _cursorIndexOfProfilePicture = CursorUtil.getColumnIndexOrThrow(_cursor, "profile_picture");
      final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
      final int _cursorIndexOfJoinDate = CursorUtil.getColumnIndexOrThrow(_cursor, "join_date");
      final User _result;
      if (_cursor.moveToFirst()) {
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
        _result = new User(_tmpName,_tmpEmail,_tmpPassword);
        _result.id = _cursor.getInt(_cursorIndexOfId);
        if (_cursor.isNull(_cursorIndexOfBio)) {
          _result.bio = null;
        } else {
          _result.bio = _cursor.getString(_cursorIndexOfBio);
        }
        if (_cursor.isNull(_cursorIndexOfSkills)) {
          _result.skills = null;
        } else {
          _result.skills = _cursor.getString(_cursorIndexOfSkills);
        }
        if (_cursor.isNull(_cursorIndexOfProfilePicture)) {
          _result.profilePicture = null;
        } else {
          _result.profilePicture = _cursor.getString(_cursorIndexOfProfilePicture);
        }
        _result.rating = _cursor.getFloat(_cursorIndexOfRating);
        _result.joinDate = _cursor.getLong(_cursorIndexOfJoinDate);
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
  public User login(final String email, final String password) {
    final String _sql = "SELECT * FROM utilisateurs WHERE email = ? AND mot_de_passe = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (email == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, email);
    }
    _argIndex = 2;
    if (password == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, password);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "nom");
      final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
      final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "mot_de_passe");
      final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "bio");
      final int _cursorIndexOfSkills = CursorUtil.getColumnIndexOrThrow(_cursor, "skills");
      final int _cursorIndexOfProfilePicture = CursorUtil.getColumnIndexOrThrow(_cursor, "profile_picture");
      final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
      final int _cursorIndexOfJoinDate = CursorUtil.getColumnIndexOrThrow(_cursor, "join_date");
      final User _result;
      if (_cursor.moveToFirst()) {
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
        _result = new User(_tmpName,_tmpEmail,_tmpPassword);
        _result.id = _cursor.getInt(_cursorIndexOfId);
        if (_cursor.isNull(_cursorIndexOfBio)) {
          _result.bio = null;
        } else {
          _result.bio = _cursor.getString(_cursorIndexOfBio);
        }
        if (_cursor.isNull(_cursorIndexOfSkills)) {
          _result.skills = null;
        } else {
          _result.skills = _cursor.getString(_cursorIndexOfSkills);
        }
        if (_cursor.isNull(_cursorIndexOfProfilePicture)) {
          _result.profilePicture = null;
        } else {
          _result.profilePicture = _cursor.getString(_cursorIndexOfProfilePicture);
        }
        _result.rating = _cursor.getFloat(_cursorIndexOfRating);
        _result.joinDate = _cursor.getLong(_cursorIndexOfJoinDate);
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
  public LiveData<User> getUserById(final int userId) {
    final String _sql = "SELECT * FROM utilisateurs WHERE id_user = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"utilisateurs"}, false, new Callable<User>() {
      @Override
      @Nullable
      public User call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_user");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "nom");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "mot_de_passe");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "bio");
          final int _cursorIndexOfSkills = CursorUtil.getColumnIndexOrThrow(_cursor, "skills");
          final int _cursorIndexOfProfilePicture = CursorUtil.getColumnIndexOrThrow(_cursor, "profile_picture");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfJoinDate = CursorUtil.getColumnIndexOrThrow(_cursor, "join_date");
          final User _result;
          if (_cursor.moveToFirst()) {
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
            _result = new User(_tmpName,_tmpEmail,_tmpPassword);
            _result.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfBio)) {
              _result.bio = null;
            } else {
              _result.bio = _cursor.getString(_cursorIndexOfBio);
            }
            if (_cursor.isNull(_cursorIndexOfSkills)) {
              _result.skills = null;
            } else {
              _result.skills = _cursor.getString(_cursorIndexOfSkills);
            }
            if (_cursor.isNull(_cursorIndexOfProfilePicture)) {
              _result.profilePicture = null;
            } else {
              _result.profilePicture = _cursor.getString(_cursorIndexOfProfilePicture);
            }
            _result.rating = _cursor.getFloat(_cursorIndexOfRating);
            _result.joinDate = _cursor.getLong(_cursorIndexOfJoinDate);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}

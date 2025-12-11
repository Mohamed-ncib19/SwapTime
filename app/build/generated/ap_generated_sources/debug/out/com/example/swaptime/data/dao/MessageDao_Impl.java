package com.example.swaptime.data.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.swaptime.data.model.Message;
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
public final class MessageDao_Impl implements MessageDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Message> __insertionAdapterOfMessage;

  private final SharedSQLiteStatement __preparedStmtOfMarkAsRead;

  public MessageDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMessage = new EntityInsertionAdapter<Message>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `messages` (`id_message`,`request_id`,`sender_id`,`receiver_id`,`message`,`timestamp`,`is_read`,`attachment_uri`,`attachment_type`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Message entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.requestId);
        statement.bindLong(3, entity.senderId);
        statement.bindLong(4, entity.receiverId);
        if (entity.message == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.message);
        }
        statement.bindLong(6, entity.timestamp);
        final int _tmp = entity.isRead ? 1 : 0;
        statement.bindLong(7, _tmp);
        if (entity.attachmentUri == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.attachmentUri);
        }
        if (entity.attachmentType == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.attachmentType);
        }
      }
    };
    this.__preparedStmtOfMarkAsRead = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE messages SET is_read = 1 WHERE id_message = ?";
        return _query;
      }
    };
  }

  @Override
  public void insert(final Message message) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfMessage.insert(message);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void markAsRead(final int messageId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfMarkAsRead.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, messageId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfMarkAsRead.release(_stmt);
    }
  }

  @Override
  public LiveData<List<Message>> getMessagesForRequest(final int requestId) {
    final String _sql = "SELECT * FROM messages WHERE request_id = ? ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, requestId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"messages"}, false, new Callable<List<Message>>() {
      @Override
      @Nullable
      public List<Message> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_message");
          final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "request_id");
          final int _cursorIndexOfSenderId = CursorUtil.getColumnIndexOrThrow(_cursor, "sender_id");
          final int _cursorIndexOfReceiverId = CursorUtil.getColumnIndexOrThrow(_cursor, "receiver_id");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfIsRead = CursorUtil.getColumnIndexOrThrow(_cursor, "is_read");
          final int _cursorIndexOfAttachmentUri = CursorUtil.getColumnIndexOrThrow(_cursor, "attachment_uri");
          final int _cursorIndexOfAttachmentType = CursorUtil.getColumnIndexOrThrow(_cursor, "attachment_type");
          final List<Message> _result = new ArrayList<Message>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Message _item;
            final int _tmpRequestId;
            _tmpRequestId = _cursor.getInt(_cursorIndexOfRequestId);
            final int _tmpSenderId;
            _tmpSenderId = _cursor.getInt(_cursorIndexOfSenderId);
            final int _tmpReceiverId;
            _tmpReceiverId = _cursor.getInt(_cursorIndexOfReceiverId);
            final String _tmpMessage;
            if (_cursor.isNull(_cursorIndexOfMessage)) {
              _tmpMessage = null;
            } else {
              _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            }
            _item = new Message(_tmpRequestId,_tmpSenderId,_tmpReceiverId,_tmpMessage);
            _item.id = _cursor.getInt(_cursorIndexOfId);
            _item.timestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsRead);
            _item.isRead = _tmp != 0;
            if (_cursor.isNull(_cursorIndexOfAttachmentUri)) {
              _item.attachmentUri = null;
            } else {
              _item.attachmentUri = _cursor.getString(_cursorIndexOfAttachmentUri);
            }
            if (_cursor.isNull(_cursorIndexOfAttachmentType)) {
              _item.attachmentType = null;
            } else {
              _item.attachmentType = _cursor.getString(_cursorIndexOfAttachmentType);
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
  public LiveData<List<Message>> getMessagesBetweenUsers(final int userId1, final int userId2) {
    final String _sql = "SELECT * FROM messages WHERE (sender_id = ? AND receiver_id = ?) OR (sender_id = ? AND receiver_id = ?) ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 4);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId1);
    _argIndex = 2;
    _statement.bindLong(_argIndex, userId2);
    _argIndex = 3;
    _statement.bindLong(_argIndex, userId2);
    _argIndex = 4;
    _statement.bindLong(_argIndex, userId1);
    return __db.getInvalidationTracker().createLiveData(new String[] {"messages"}, false, new Callable<List<Message>>() {
      @Override
      @Nullable
      public List<Message> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_message");
          final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "request_id");
          final int _cursorIndexOfSenderId = CursorUtil.getColumnIndexOrThrow(_cursor, "sender_id");
          final int _cursorIndexOfReceiverId = CursorUtil.getColumnIndexOrThrow(_cursor, "receiver_id");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfIsRead = CursorUtil.getColumnIndexOrThrow(_cursor, "is_read");
          final int _cursorIndexOfAttachmentUri = CursorUtil.getColumnIndexOrThrow(_cursor, "attachment_uri");
          final int _cursorIndexOfAttachmentType = CursorUtil.getColumnIndexOrThrow(_cursor, "attachment_type");
          final List<Message> _result = new ArrayList<Message>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Message _item;
            final int _tmpRequestId;
            _tmpRequestId = _cursor.getInt(_cursorIndexOfRequestId);
            final int _tmpSenderId;
            _tmpSenderId = _cursor.getInt(_cursorIndexOfSenderId);
            final int _tmpReceiverId;
            _tmpReceiverId = _cursor.getInt(_cursorIndexOfReceiverId);
            final String _tmpMessage;
            if (_cursor.isNull(_cursorIndexOfMessage)) {
              _tmpMessage = null;
            } else {
              _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            }
            _item = new Message(_tmpRequestId,_tmpSenderId,_tmpReceiverId,_tmpMessage);
            _item.id = _cursor.getInt(_cursorIndexOfId);
            _item.timestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsRead);
            _item.isRead = _tmp != 0;
            if (_cursor.isNull(_cursorIndexOfAttachmentUri)) {
              _item.attachmentUri = null;
            } else {
              _item.attachmentUri = _cursor.getString(_cursorIndexOfAttachmentUri);
            }
            if (_cursor.isNull(_cursorIndexOfAttachmentType)) {
              _item.attachmentType = null;
            } else {
              _item.attachmentType = _cursor.getString(_cursorIndexOfAttachmentType);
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
  public LiveData<List<Message>> getUnreadMessages(final int userId) {
    final String _sql = "SELECT * FROM messages WHERE receiver_id = ? AND is_read = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"messages"}, false, new Callable<List<Message>>() {
      @Override
      @Nullable
      public List<Message> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id_message");
          final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "request_id");
          final int _cursorIndexOfSenderId = CursorUtil.getColumnIndexOrThrow(_cursor, "sender_id");
          final int _cursorIndexOfReceiverId = CursorUtil.getColumnIndexOrThrow(_cursor, "receiver_id");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfIsRead = CursorUtil.getColumnIndexOrThrow(_cursor, "is_read");
          final int _cursorIndexOfAttachmentUri = CursorUtil.getColumnIndexOrThrow(_cursor, "attachment_uri");
          final int _cursorIndexOfAttachmentType = CursorUtil.getColumnIndexOrThrow(_cursor, "attachment_type");
          final List<Message> _result = new ArrayList<Message>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Message _item;
            final int _tmpRequestId;
            _tmpRequestId = _cursor.getInt(_cursorIndexOfRequestId);
            final int _tmpSenderId;
            _tmpSenderId = _cursor.getInt(_cursorIndexOfSenderId);
            final int _tmpReceiverId;
            _tmpReceiverId = _cursor.getInt(_cursorIndexOfReceiverId);
            final String _tmpMessage;
            if (_cursor.isNull(_cursorIndexOfMessage)) {
              _tmpMessage = null;
            } else {
              _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            }
            _item = new Message(_tmpRequestId,_tmpSenderId,_tmpReceiverId,_tmpMessage);
            _item.id = _cursor.getInt(_cursorIndexOfId);
            _item.timestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsRead);
            _item.isRead = _tmp != 0;
            if (_cursor.isNull(_cursorIndexOfAttachmentUri)) {
              _item.attachmentUri = null;
            } else {
              _item.attachmentUri = _cursor.getString(_cursorIndexOfAttachmentUri);
            }
            if (_cursor.isNull(_cursorIndexOfAttachmentType)) {
              _item.attachmentType = null;
            } else {
              _item.attachmentType = _cursor.getString(_cursorIndexOfAttachmentType);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}

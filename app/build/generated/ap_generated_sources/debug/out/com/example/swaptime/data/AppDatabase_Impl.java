package com.example.swaptime.data;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.example.swaptime.data.dao.MessageDao;
import com.example.swaptime.data.dao.MessageDao_Impl;
import com.example.swaptime.data.dao.NotificationDao;
import com.example.swaptime.data.dao.NotificationDao_Impl;
import com.example.swaptime.data.dao.OfferDao;
import com.example.swaptime.data.dao.OfferDao_Impl;
import com.example.swaptime.data.dao.RequestDao;
import com.example.swaptime.data.dao.RequestDao_Impl;
import com.example.swaptime.data.dao.SavedRequestDao;
import com.example.swaptime.data.dao.SavedRequestDao_Impl;
import com.example.swaptime.data.dao.UserDao;
import com.example.swaptime.data.dao.UserDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile UserDao _userDao;

  private volatile RequestDao _requestDao;

  private volatile OfferDao _offerDao;

  private volatile MessageDao _messageDao;

  private volatile SavedRequestDao _savedRequestDao;

  private volatile NotificationDao _notificationDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(5) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `utilisateurs` (`id_user` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nom` TEXT, `email` TEXT, `mot_de_passe` TEXT, `bio` TEXT, `skills` TEXT, `profile_picture` TEXT, `rating` REAL NOT NULL, `join_date` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `demandes` (`id_demande` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `id_user` INTEGER NOT NULL, `titre` TEXT, `description` TEXT, `categorie` TEXT, `date_pub` INTEGER NOT NULL, `status` TEXT, FOREIGN KEY(`id_user`) REFERENCES `utilisateurs`(`id_user`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE TABLE IF NOT EXISTS `offres` (`id_offre` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `id_demande` INTEGER NOT NULL, `id_user` INTEGER NOT NULL, `message` TEXT, `description` TEXT, `date_offre` INTEGER NOT NULL, `is_completed_by_requester` INTEGER NOT NULL, `is_completed_by_helper` INTEGER NOT NULL, `status` TEXT, FOREIGN KEY(`id_demande`) REFERENCES `demandes`(`id_demande`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`id_user`) REFERENCES `utilisateurs`(`id_user`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE TABLE IF NOT EXISTS `messages` (`id_message` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `request_id` INTEGER NOT NULL, `sender_id` INTEGER NOT NULL, `receiver_id` INTEGER NOT NULL, `message` TEXT, `timestamp` INTEGER NOT NULL, `is_read` INTEGER NOT NULL, `attachment_uri` TEXT, `attachment_type` TEXT, FOREIGN KEY(`sender_id`) REFERENCES `utilisateurs`(`id_user`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`receiver_id`) REFERENCES `utilisateurs`(`id_user`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`request_id`) REFERENCES `demandes`(`id_demande`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_messages_sender_id` ON `messages` (`sender_id`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_messages_receiver_id` ON `messages` (`receiver_id`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_messages_request_id` ON `messages` (`request_id`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `saved_requests` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `user_id` INTEGER NOT NULL, `request_id` INTEGER NOT NULL, `saved_at` INTEGER NOT NULL, FOREIGN KEY(`user_id`) REFERENCES `utilisateurs`(`id_user`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`request_id`) REFERENCES `demandes`(`id_demande`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_saved_requests_user_id_request_id` ON `saved_requests` (`user_id`, `request_id`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_saved_requests_request_id` ON `saved_requests` (`request_id`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `notifications` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `user_id` INTEGER NOT NULL, `sender_id` INTEGER NOT NULL, `message` TEXT, `type` TEXT, `timestamp` INTEGER NOT NULL, `is_read` INTEGER NOT NULL, FOREIGN KEY(`user_id`) REFERENCES `utilisateurs`(`id_user`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`sender_id`) REFERENCES `utilisateurs`(`id_user`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_notifications_user_id` ON `notifications` (`user_id`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_notifications_sender_id` ON `notifications` (`sender_id`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '8edfd2b3a337e2c9a692b117ddf579db')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `utilisateurs`");
        db.execSQL("DROP TABLE IF EXISTS `demandes`");
        db.execSQL("DROP TABLE IF EXISTS `offres`");
        db.execSQL("DROP TABLE IF EXISTS `messages`");
        db.execSQL("DROP TABLE IF EXISTS `saved_requests`");
        db.execSQL("DROP TABLE IF EXISTS `notifications`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsUtilisateurs = new HashMap<String, TableInfo.Column>(9);
        _columnsUtilisateurs.put("id_user", new TableInfo.Column("id_user", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUtilisateurs.put("nom", new TableInfo.Column("nom", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUtilisateurs.put("email", new TableInfo.Column("email", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUtilisateurs.put("mot_de_passe", new TableInfo.Column("mot_de_passe", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUtilisateurs.put("bio", new TableInfo.Column("bio", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUtilisateurs.put("skills", new TableInfo.Column("skills", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUtilisateurs.put("profile_picture", new TableInfo.Column("profile_picture", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUtilisateurs.put("rating", new TableInfo.Column("rating", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUtilisateurs.put("join_date", new TableInfo.Column("join_date", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUtilisateurs = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUtilisateurs = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUtilisateurs = new TableInfo("utilisateurs", _columnsUtilisateurs, _foreignKeysUtilisateurs, _indicesUtilisateurs);
        final TableInfo _existingUtilisateurs = TableInfo.read(db, "utilisateurs");
        if (!_infoUtilisateurs.equals(_existingUtilisateurs)) {
          return new RoomOpenHelper.ValidationResult(false, "utilisateurs(com.example.swaptime.data.model.User).\n"
                  + " Expected:\n" + _infoUtilisateurs + "\n"
                  + " Found:\n" + _existingUtilisateurs);
        }
        final HashMap<String, TableInfo.Column> _columnsDemandes = new HashMap<String, TableInfo.Column>(7);
        _columnsDemandes.put("id_demande", new TableInfo.Column("id_demande", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDemandes.put("id_user", new TableInfo.Column("id_user", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDemandes.put("titre", new TableInfo.Column("titre", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDemandes.put("description", new TableInfo.Column("description", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDemandes.put("categorie", new TableInfo.Column("categorie", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDemandes.put("date_pub", new TableInfo.Column("date_pub", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDemandes.put("status", new TableInfo.Column("status", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDemandes = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysDemandes.add(new TableInfo.ForeignKey("utilisateurs", "CASCADE", "NO ACTION", Arrays.asList("id_user"), Arrays.asList("id_user")));
        final HashSet<TableInfo.Index> _indicesDemandes = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDemandes = new TableInfo("demandes", _columnsDemandes, _foreignKeysDemandes, _indicesDemandes);
        final TableInfo _existingDemandes = TableInfo.read(db, "demandes");
        if (!_infoDemandes.equals(_existingDemandes)) {
          return new RoomOpenHelper.ValidationResult(false, "demandes(com.example.swaptime.data.model.Request).\n"
                  + " Expected:\n" + _infoDemandes + "\n"
                  + " Found:\n" + _existingDemandes);
        }
        final HashMap<String, TableInfo.Column> _columnsOffres = new HashMap<String, TableInfo.Column>(9);
        _columnsOffres.put("id_offre", new TableInfo.Column("id_offre", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOffres.put("id_demande", new TableInfo.Column("id_demande", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOffres.put("id_user", new TableInfo.Column("id_user", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOffres.put("message", new TableInfo.Column("message", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOffres.put("description", new TableInfo.Column("description", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOffres.put("date_offre", new TableInfo.Column("date_offre", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOffres.put("is_completed_by_requester", new TableInfo.Column("is_completed_by_requester", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOffres.put("is_completed_by_helper", new TableInfo.Column("is_completed_by_helper", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsOffres.put("status", new TableInfo.Column("status", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysOffres = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysOffres.add(new TableInfo.ForeignKey("demandes", "CASCADE", "NO ACTION", Arrays.asList("id_demande"), Arrays.asList("id_demande")));
        _foreignKeysOffres.add(new TableInfo.ForeignKey("utilisateurs", "CASCADE", "NO ACTION", Arrays.asList("id_user"), Arrays.asList("id_user")));
        final HashSet<TableInfo.Index> _indicesOffres = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoOffres = new TableInfo("offres", _columnsOffres, _foreignKeysOffres, _indicesOffres);
        final TableInfo _existingOffres = TableInfo.read(db, "offres");
        if (!_infoOffres.equals(_existingOffres)) {
          return new RoomOpenHelper.ValidationResult(false, "offres(com.example.swaptime.data.model.Offer).\n"
                  + " Expected:\n" + _infoOffres + "\n"
                  + " Found:\n" + _existingOffres);
        }
        final HashMap<String, TableInfo.Column> _columnsMessages = new HashMap<String, TableInfo.Column>(9);
        _columnsMessages.put("id_message", new TableInfo.Column("id_message", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMessages.put("request_id", new TableInfo.Column("request_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMessages.put("sender_id", new TableInfo.Column("sender_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMessages.put("receiver_id", new TableInfo.Column("receiver_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMessages.put("message", new TableInfo.Column("message", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMessages.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMessages.put("is_read", new TableInfo.Column("is_read", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMessages.put("attachment_uri", new TableInfo.Column("attachment_uri", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMessages.put("attachment_type", new TableInfo.Column("attachment_type", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMessages = new HashSet<TableInfo.ForeignKey>(3);
        _foreignKeysMessages.add(new TableInfo.ForeignKey("utilisateurs", "CASCADE", "NO ACTION", Arrays.asList("sender_id"), Arrays.asList("id_user")));
        _foreignKeysMessages.add(new TableInfo.ForeignKey("utilisateurs", "CASCADE", "NO ACTION", Arrays.asList("receiver_id"), Arrays.asList("id_user")));
        _foreignKeysMessages.add(new TableInfo.ForeignKey("demandes", "CASCADE", "NO ACTION", Arrays.asList("request_id"), Arrays.asList("id_demande")));
        final HashSet<TableInfo.Index> _indicesMessages = new HashSet<TableInfo.Index>(3);
        _indicesMessages.add(new TableInfo.Index("index_messages_sender_id", false, Arrays.asList("sender_id"), Arrays.asList("ASC")));
        _indicesMessages.add(new TableInfo.Index("index_messages_receiver_id", false, Arrays.asList("receiver_id"), Arrays.asList("ASC")));
        _indicesMessages.add(new TableInfo.Index("index_messages_request_id", false, Arrays.asList("request_id"), Arrays.asList("ASC")));
        final TableInfo _infoMessages = new TableInfo("messages", _columnsMessages, _foreignKeysMessages, _indicesMessages);
        final TableInfo _existingMessages = TableInfo.read(db, "messages");
        if (!_infoMessages.equals(_existingMessages)) {
          return new RoomOpenHelper.ValidationResult(false, "messages(com.example.swaptime.data.model.Message).\n"
                  + " Expected:\n" + _infoMessages + "\n"
                  + " Found:\n" + _existingMessages);
        }
        final HashMap<String, TableInfo.Column> _columnsSavedRequests = new HashMap<String, TableInfo.Column>(4);
        _columnsSavedRequests.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSavedRequests.put("user_id", new TableInfo.Column("user_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSavedRequests.put("request_id", new TableInfo.Column("request_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSavedRequests.put("saved_at", new TableInfo.Column("saved_at", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSavedRequests = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysSavedRequests.add(new TableInfo.ForeignKey("utilisateurs", "CASCADE", "NO ACTION", Arrays.asList("user_id"), Arrays.asList("id_user")));
        _foreignKeysSavedRequests.add(new TableInfo.ForeignKey("demandes", "CASCADE", "NO ACTION", Arrays.asList("request_id"), Arrays.asList("id_demande")));
        final HashSet<TableInfo.Index> _indicesSavedRequests = new HashSet<TableInfo.Index>(2);
        _indicesSavedRequests.add(new TableInfo.Index("index_saved_requests_user_id_request_id", true, Arrays.asList("user_id", "request_id"), Arrays.asList("ASC", "ASC")));
        _indicesSavedRequests.add(new TableInfo.Index("index_saved_requests_request_id", false, Arrays.asList("request_id"), Arrays.asList("ASC")));
        final TableInfo _infoSavedRequests = new TableInfo("saved_requests", _columnsSavedRequests, _foreignKeysSavedRequests, _indicesSavedRequests);
        final TableInfo _existingSavedRequests = TableInfo.read(db, "saved_requests");
        if (!_infoSavedRequests.equals(_existingSavedRequests)) {
          return new RoomOpenHelper.ValidationResult(false, "saved_requests(com.example.swaptime.data.model.SavedRequest).\n"
                  + " Expected:\n" + _infoSavedRequests + "\n"
                  + " Found:\n" + _existingSavedRequests);
        }
        final HashMap<String, TableInfo.Column> _columnsNotifications = new HashMap<String, TableInfo.Column>(7);
        _columnsNotifications.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotifications.put("user_id", new TableInfo.Column("user_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotifications.put("sender_id", new TableInfo.Column("sender_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotifications.put("message", new TableInfo.Column("message", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotifications.put("type", new TableInfo.Column("type", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotifications.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotifications.put("is_read", new TableInfo.Column("is_read", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysNotifications = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysNotifications.add(new TableInfo.ForeignKey("utilisateurs", "CASCADE", "NO ACTION", Arrays.asList("user_id"), Arrays.asList("id_user")));
        _foreignKeysNotifications.add(new TableInfo.ForeignKey("utilisateurs", "CASCADE", "NO ACTION", Arrays.asList("sender_id"), Arrays.asList("id_user")));
        final HashSet<TableInfo.Index> _indicesNotifications = new HashSet<TableInfo.Index>(2);
        _indicesNotifications.add(new TableInfo.Index("index_notifications_user_id", false, Arrays.asList("user_id"), Arrays.asList("ASC")));
        _indicesNotifications.add(new TableInfo.Index("index_notifications_sender_id", false, Arrays.asList("sender_id"), Arrays.asList("ASC")));
        final TableInfo _infoNotifications = new TableInfo("notifications", _columnsNotifications, _foreignKeysNotifications, _indicesNotifications);
        final TableInfo _existingNotifications = TableInfo.read(db, "notifications");
        if (!_infoNotifications.equals(_existingNotifications)) {
          return new RoomOpenHelper.ValidationResult(false, "notifications(com.example.swaptime.data.model.Notification).\n"
                  + " Expected:\n" + _infoNotifications + "\n"
                  + " Found:\n" + _existingNotifications);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "8edfd2b3a337e2c9a692b117ddf579db", "ff964b281fdaed5a8265ff76b86885ad");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "utilisateurs","demandes","offres","messages","saved_requests","notifications");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `utilisateurs`");
      _db.execSQL("DELETE FROM `demandes`");
      _db.execSQL("DELETE FROM `offres`");
      _db.execSQL("DELETE FROM `messages`");
      _db.execSQL("DELETE FROM `saved_requests`");
      _db.execSQL("DELETE FROM `notifications`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(UserDao.class, UserDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(RequestDao.class, RequestDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(OfferDao.class, OfferDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(MessageDao.class, MessageDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SavedRequestDao.class, SavedRequestDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(NotificationDao.class, NotificationDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public UserDao userDao() {
    if (_userDao != null) {
      return _userDao;
    } else {
      synchronized(this) {
        if(_userDao == null) {
          _userDao = new UserDao_Impl(this);
        }
        return _userDao;
      }
    }
  }

  @Override
  public RequestDao requestDao() {
    if (_requestDao != null) {
      return _requestDao;
    } else {
      synchronized(this) {
        if(_requestDao == null) {
          _requestDao = new RequestDao_Impl(this);
        }
        return _requestDao;
      }
    }
  }

  @Override
  public OfferDao offerDao() {
    if (_offerDao != null) {
      return _offerDao;
    } else {
      synchronized(this) {
        if(_offerDao == null) {
          _offerDao = new OfferDao_Impl(this);
        }
        return _offerDao;
      }
    }
  }

  @Override
  public MessageDao messageDao() {
    if (_messageDao != null) {
      return _messageDao;
    } else {
      synchronized(this) {
        if(_messageDao == null) {
          _messageDao = new MessageDao_Impl(this);
        }
        return _messageDao;
      }
    }
  }

  @Override
  public SavedRequestDao savedRequestDao() {
    if (_savedRequestDao != null) {
      return _savedRequestDao;
    } else {
      synchronized(this) {
        if(_savedRequestDao == null) {
          _savedRequestDao = new SavedRequestDao_Impl(this);
        }
        return _savedRequestDao;
      }
    }
  }

  @Override
  public NotificationDao notificationDao() {
    if (_notificationDao != null) {
      return _notificationDao;
    } else {
      synchronized(this) {
        if(_notificationDao == null) {
          _notificationDao = new NotificationDao_Impl(this);
        }
        return _notificationDao;
      }
    }
  }
}

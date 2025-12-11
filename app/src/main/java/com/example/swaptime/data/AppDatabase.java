package com.example.swaptime.data;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.swaptime.data.dao.MessageDao;
import com.example.swaptime.data.dao.OfferDao;
import com.example.swaptime.data.dao.RequestDao;
import com.example.swaptime.data.dao.SavedRequestDao;
import com.example.swaptime.data.dao.UserDao;
import com.example.swaptime.data.model.Message;
import com.example.swaptime.data.model.Offer;
import com.example.swaptime.data.model.Request;
import com.example.swaptime.data.model.SavedRequest;
import com.example.swaptime.data.model.User;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = { User.class, Request.class, Offer.class, Message.class,
        SavedRequest.class, com.example.swaptime.data.model.Notification.class }, version = 5, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract UserDao userDao();

    public abstract RequestDao requestDao();

    public abstract OfferDao offerDao();

    public abstract MessageDao messageDao();

    public abstract SavedRequestDao savedRequestDao();

    public abstract com.example.swaptime.data.dao.NotificationDao notificationDao();

    private static volatile AppDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            // ... (keep existing migration content if needed, but usually we just append)
            // Since we are replacing the whole file content in the real app we would keep
            // it.
            // But here I am replacing the block. I should include the content of 1_2 or
            // just reference it if I wasn't replacing the whole class.
            // Wait, I am replacing from line 26. I need to keep MIGRATION_1_2.

            // Add new columns to utilisateurs table
            database.execSQL("ALTER TABLE utilisateurs ADD COLUMN bio TEXT DEFAULT ''");
            database.execSQL("ALTER TABLE utilisateurs ADD COLUMN skills TEXT DEFAULT ''");
            database.execSQL("ALTER TABLE utilisateurs ADD COLUMN profile_picture TEXT DEFAULT ''");
            database.execSQL("ALTER TABLE utilisateurs ADD COLUMN rating REAL NOT NULL DEFAULT 0.0");
            database.execSQL("ALTER TABLE utilisateurs ADD COLUMN join_date INTEGER NOT NULL DEFAULT 0");

            // Create messages table
            database.execSQL("CREATE TABLE IF NOT EXISTS messages (" +
                    "id_message INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                    "request_id INTEGER NOT NULL, " +
                    "sender_id INTEGER NOT NULL, " +
                    "receiver_id INTEGER NOT NULL, " +
                    "message TEXT, " +
                    "timestamp INTEGER NOT NULL, " +
                    "is_read INTEGER NOT NULL DEFAULT 0, " +
                    "FOREIGN KEY(sender_id) REFERENCES utilisateurs(id_user) ON DELETE CASCADE, " +
                    "FOREIGN KEY(receiver_id) REFERENCES utilisateurs(id_user) ON DELETE CASCADE, " +
                    "FOREIGN KEY(request_id) REFERENCES demandes(id_demande) ON DELETE CASCADE)");

            database.execSQL("CREATE INDEX IF NOT EXISTS index_messages_sender_id ON messages(sender_id)");
            database.execSQL("CREATE INDEX IF NOT EXISTS index_messages_receiver_id ON messages(receiver_id)");
            database.execSQL("CREATE INDEX IF NOT EXISTS index_messages_request_id ON messages(request_id)");

            // Create saved_requests table
            database.execSQL("CREATE TABLE IF NOT EXISTS saved_requests (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                    "user_id INTEGER NOT NULL, " +
                    "request_id INTEGER NOT NULL, " +
                    "saved_at INTEGER NOT NULL, " +
                    "FOREIGN KEY(user_id) REFERENCES utilisateurs(id_user) ON DELETE CASCADE, " +
                    "FOREIGN KEY(request_id) REFERENCES demandes(id_demande) ON DELETE CASCADE)");

            database.execSQL(
                    "CREATE UNIQUE INDEX IF NOT EXISTS index_saved_requests_user_id_request_id ON saved_requests(user_id, request_id)");
            database.execSQL(
                    "CREATE INDEX IF NOT EXISTS index_saved_requests_request_id ON saved_requests(request_id)");
        }
    };

    static final Migration MIGRATION_2_3 = new Migration(2, 3) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL(
                    "CREATE TABLE IF NOT EXISTS `notifications` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `user_id` INTEGER NOT NULL, `sender_id` INTEGER NOT NULL, `message` TEXT, `type` TEXT, `timestamp` INTEGER NOT NULL, `is_read` INTEGER NOT NULL, FOREIGN KEY(`user_id`) REFERENCES `utilisateurs`(`id_user`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`sender_id`) REFERENCES `utilisateurs`(`id_user`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            database.execSQL("CREATE INDEX IF NOT EXISTS `index_notifications_user_id` ON `notifications` (`user_id`)");
            database.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_notifications_sender_id` ON `notifications` (`sender_id`)");
        }
    };

    static final Migration MIGRATION_3_4 = new Migration(3, 4) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("ALTER TABLE offres ADD COLUMN description TEXT DEFAULT ''");
            database.execSQL("ALTER TABLE offres ADD COLUMN status TEXT DEFAULT 'PENDING'");
        }
    };

    static final Migration MIGRATION_4_5 = new Migration(4, 5) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            // Add status to Request
            database.execSQL("ALTER TABLE demandes ADD COLUMN status TEXT DEFAULT 'OPEN'");

            // Add completion flags to Offer
            database.execSQL("ALTER TABLE offres ADD COLUMN is_completed_by_requester INTEGER NOT NULL DEFAULT 0");
            database.execSQL("ALTER TABLE offres ADD COLUMN is_completed_by_helper INTEGER NOT NULL DEFAULT 0");

            // Add attachment fields to Message
            database.execSQL("ALTER TABLE messages ADD COLUMN attachment_uri TEXT");
            database.execSQL("ALTER TABLE messages ADD COLUMN attachment_type TEXT");
        }
    };

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "swaptime_database")
                            .addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5)
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}

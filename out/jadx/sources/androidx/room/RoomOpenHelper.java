package androidx.room;

import android.database.Cursor;
import androidx.annotation.RestrictTo;
import androidx.room.migration.Migration;
import androidx.sqlite.p010db.SimpleSQLiteQuery;
import androidx.sqlite.p010db.SupportSQLiteDatabase;
import androidx.sqlite.p010db.SupportSQLiteOpenHelper;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\b\u0017\u0018\u0000 \u00172\u00020\u0001:\u0003\u001f !B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ'\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u000fR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001e¨\u0006\""}, m150671d2 = {"Landroidx/room/RoomOpenHelper;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;", "Landroidx/room/DatabaseConfiguration;", "configuration", "Landroidx/room/RoomOpenHelper$Delegate;", "delegate", "", "identityHash", "legacyHash", "<init>", "(Landroidx/room/DatabaseConfiguration;Landroidx/room/RoomOpenHelper$Delegate;Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", "", "h", "(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", "j", "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "oldVersion", "newVersion", "g", "(Landroidx/sqlite/db/SupportSQLiteDatabase;II)V", "e", "f", "c", "Landroidx/room/DatabaseConfiguration;", "Landroidx/room/RoomOpenHelper$Delegate;", "Ljava/lang/String;", "Companion", "Delegate", "ValidationResult", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@RestrictTo
public class RoomOpenHelper extends SupportSQLiteOpenHelper.Callback {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private DatabaseConfiguration configuration;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Delegate delegate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String identityHash;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String legacyHash;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m150671d2 = {"Landroidx/room/RoomOpenHelper$Companion;", "", "<init>", "()V", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/sqlite/db/SupportSQLiteDatabase;)Z", "a", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m40576a(SupportSQLiteDatabase db) {
            Intrinsics.m151744j(db, "db");
            Cursor cursorMo40338Q1 = db.mo40338Q1("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
            try {
                boolean z2 = false;
                if (cursorMo40338Q1.moveToFirst() && cursorMo40338Q1.getInt(0) == 0) {
                    z2 = true;
                }
                CloseableKt.m151481a(cursorMo40338Q1, null);
                return z2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(cursorMo40338Q1, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m40577b(SupportSQLiteDatabase db) {
            Intrinsics.m151744j(db, "db");
            Cursor cursorMo40338Q1 = db.mo40338Q1("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
            try {
                boolean z2 = false;
                if (cursorMo40338Q1.moveToFirst() && cursorMo40338Q1.getInt(0) != 0) {
                    z2 = true;
                }
                CloseableKt.m151481a(cursorMo40338Q1, null);
                return z2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(cursorMo40338Q1, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\nJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Landroidx/room/RoomOpenHelper$Delegate;", "", "", "version", "<init>", "(I)V", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "database", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "db", "h", "Landroidx/room/RoomOpenHelper$ValidationResult;", "g", "(Landroidx/sqlite/db/SupportSQLiteDatabase;)Landroidx/room/RoomOpenHelper$ValidationResult;", "f", "e", "I", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    @RestrictTo
    public static abstract class Delegate {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int version;

        public Delegate(int i3) {
            this.version = i3;
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo40578a(SupportSQLiteDatabase database);

        /* JADX INFO: renamed from: b */
        public abstract void mo40579b(SupportSQLiteDatabase database);

        /* JADX INFO: renamed from: c */
        public abstract void mo40580c(SupportSQLiteDatabase database);

        /* JADX INFO: renamed from: d */
        public abstract void mo40581d(SupportSQLiteDatabase database);

        /* JADX INFO: renamed from: e */
        public void mo40582e(SupportSQLiteDatabase database) {
            Intrinsics.m151744j(database, "database");
        }

        /* JADX INFO: renamed from: f */
        public void mo40583f(SupportSQLiteDatabase database) {
            Intrinsics.m151744j(database, "database");
        }

        /* JADX INFO: renamed from: g */
        public ValidationResult mo40584g(SupportSQLiteDatabase db) {
            Intrinsics.m151744j(db, "db");
            m40585h(db);
            return new ValidationResult(true, null);
        }

        /* JADX INFO: renamed from: h */
        protected void m40585h(SupportSQLiteDatabase db) {
            Intrinsics.m151744j(db, "db");
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }
    }

    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Landroidx/room/RoomOpenHelper$ValidationResult;", "", "", "isValid", "", "expectedFoundMsg", "<init>", "(ZLjava/lang/String;)V", "a", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    @RestrictTo
    public static class ValidationResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean isValid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String expectedFoundMsg;

        public ValidationResult(boolean z2, String str) {
            this.isValid = z2;
            this.expectedFoundMsg = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomOpenHelper(DatabaseConfiguration configuration, Delegate delegate, String identityHash, String legacyHash) {
        super(delegate.version);
        Intrinsics.m151744j(configuration, "configuration");
        Intrinsics.m151744j(delegate, "delegate");
        Intrinsics.m151744j(identityHash, "identityHash");
        Intrinsics.m151744j(legacyHash, "legacyHash");
        this.configuration = configuration;
        this.delegate = delegate;
        this.identityHash = identityHash;
        this.legacyHash = legacyHash;
    }

    /* JADX INFO: renamed from: h */
    private final void m40568h(SupportSQLiteDatabase db) {
        if (!INSTANCE.m40577b(db)) {
            ValidationResult validationResultMo40584g = this.delegate.mo40584g(db);
            if (validationResultMo40584g.isValid) {
                this.delegate.mo40582e(db);
                m40570j(db);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + validationResultMo40584g.expectedFoundMsg);
            }
        }
        Cursor cursorMo40350g0 = db.mo40350g0(new SimpleSQLiteQuery("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = cursorMo40350g0.moveToFirst() ? cursorMo40350g0.getString(0) : null;
            CloseableKt.m151481a(cursorMo40350g0, null);
            if (Intrinsics.m151739e(this.identityHash, string) || Intrinsics.m151739e(this.legacyHash, string)) {
                return;
            }
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + this.identityHash + ", found: " + string);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(cursorMo40350g0, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m40569i(SupportSQLiteDatabase db) {
        db.mo40331H("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    /* JADX INFO: renamed from: j */
    private final void m40570j(SupportSQLiteDatabase db) {
        m40569i(db);
        db.mo40331H(RoomMasterTable.m40567a(this.identityHash));
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    /* JADX INFO: renamed from: b */
    public void mo40571b(SupportSQLiteDatabase db) {
        Intrinsics.m151744j(db, "db");
        super.mo40571b(db);
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    /* JADX INFO: renamed from: d */
    public void mo40572d(SupportSQLiteDatabase db) {
        Intrinsics.m151744j(db, "db");
        boolean zM40576a = INSTANCE.m40576a(db);
        this.delegate.mo40578a(db);
        if (!zM40576a) {
            ValidationResult validationResultMo40584g = this.delegate.mo40584g(db);
            if (!validationResultMo40584g.isValid) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + validationResultMo40584g.expectedFoundMsg);
            }
        }
        m40570j(db);
        this.delegate.mo40580c(db);
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    /* JADX INFO: renamed from: e */
    public void mo40573e(SupportSQLiteDatabase db, int oldVersion, int newVersion) {
        Intrinsics.m151744j(db, "db");
        mo40575g(db, oldVersion, newVersion);
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    /* JADX INFO: renamed from: f */
    public void mo40574f(SupportSQLiteDatabase db) {
        Intrinsics.m151744j(db, "db");
        super.mo40574f(db);
        m40568h(db);
        this.delegate.mo40581d(db);
        this.configuration = null;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    /* JADX INFO: renamed from: g */
    public void mo40575g(SupportSQLiteDatabase db, int oldVersion, int newVersion) {
        List listM40557d;
        Intrinsics.m151744j(db, "db");
        DatabaseConfiguration databaseConfiguration = this.configuration;
        if (databaseConfiguration == null || (listM40557d = databaseConfiguration.migrationContainer.m40557d(oldVersion, newVersion)) == null) {
            DatabaseConfiguration databaseConfiguration2 = this.configuration;
            if (databaseConfiguration2 != null && !databaseConfiguration2.m40403a(oldVersion, newVersion)) {
                this.delegate.mo40579b(db);
                this.delegate.mo40578a(db);
                return;
            }
            throw new IllegalStateException("A migration from " + oldVersion + " to " + newVersion + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        this.delegate.mo40583f(db);
        Iterator it = listM40557d.iterator();
        while (it.hasNext()) {
            ((Migration) it.next()).mo40620a(db);
        }
        ValidationResult validationResultMo40584g = this.delegate.mo40584g(db);
        if (validationResultMo40584g.isValid) {
            this.delegate.mo40582e(db);
            m40570j(db);
        } else {
            throw new IllegalStateException("Migration didn't properly handle: " + validationResultMo40584g.expectedFoundMsg);
        }
    }
}

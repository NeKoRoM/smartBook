package androidx.room.util;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.Build;
import android.os.CancellationSignal;
import androidx.annotation.RestrictTo;
import androidx.room.RoomDatabase;
import androidx.sqlite.p010db.SupportSQLiteDatabase;
import androidx.sqlite.p010db.SupportSQLiteQuery;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a/\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Landroidx/room/RoomDatabase;", "db", "Landroidx/sqlite/db/SupportSQLiteQuery;", "sqLiteQuery", "", "maybeCopy", "Landroid/os/CancellationSignal;", "signal", "Landroid/database/Cursor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/room/RoomDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "", "a", "(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", "Ljava/io/File;", "databaseFile", "", "c", "(Ljava/io/File;)I", "room-runtime_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
@RestrictTo
@JvmName
public final class DBUtil {
    /* JADX INFO: renamed from: a */
    public static final void m40626a(SupportSQLiteDatabase db) {
        Intrinsics.m151744j(db, "db");
        List listC = CollectionsKt.m151031c();
        Cursor cursorMo40338Q1 = db.mo40338Q1("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cursorMo40338Q1.moveToNext()) {
            try {
                listC.add(cursorMo40338Q1.getString(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(cursorMo40338Q1, th);
                    throw th2;
                }
            }
        }
        Unit unit = Unit.f175455a;
        CloseableKt.m151481a(cursorMo40338Q1, null);
        for (String triggerName : CollectionsKt.m151029a(listC)) {
            Intrinsics.m151743i(triggerName, "triggerName");
            if (StringsKt.m157971R(triggerName, "room_fts_content_sync_", false, 2, null)) {
                db.mo40331H("DROP TRIGGER IF EXISTS " + triggerName);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Cursor m40627b(RoomDatabase db, SupportSQLiteQuery sqLiteQuery, boolean z2, CancellationSignal cancellationSignal) {
        Intrinsics.m151744j(db, "db");
        Intrinsics.m151744j(sqLiteQuery, "sqLiteQuery");
        Cursor cursorM40515A = db.m40515A(sqLiteQuery, cancellationSignal);
        if (!z2 || !(cursorM40515A instanceof AbstractWindowedCursor)) {
            return cursorM40515A;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorM40515A;
        int count = abstractWindowedCursor.getCount();
        return (Build.VERSION.SDK_INT < 23 || (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count) ? CursorUtil.m40621a(cursorM40515A) : cursorM40515A;
    }

    /* JADX INFO: renamed from: c */
    public static final int m40628c(File databaseFile) {
        Intrinsics.m151744j(databaseFile, "databaseFile");
        FileChannel channel = new FileInputStream(databaseFile).getChannel();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i3 = byteBufferAllocate.getInt();
            CloseableKt.m151481a(channel, null);
            return i3;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(channel, th);
                throw th2;
            }
        }
    }
}

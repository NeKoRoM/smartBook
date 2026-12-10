package com.yandex.android.beacon;

import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.android.util.SerializationUtils;
import com.yandex.div.internal.Assert;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0010\u0018\u0000 \u001e2\u00020\u0001:\u0002-.B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0012¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u0004*\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0012¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0012¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001dH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ=\u0010'\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\"2\u0006\u0010%\u001a\u00020$2\b\u0010&\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b+\u0010,¨\u0006/"}, m150671d2 = {"Lcom/yandex/android/beacon/SendBeaconDb;", "Landroid/database/sqlite/SQLiteOpenHelper;", "Landroid/content/Context;", "context", "", "databaseName", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroid/database/Cursor;", "cursor", "Lcom/yandex/android/beacon/BeaconItem$Persistent;", "c", "(Landroid/database/Cursor;)Lcom/yandex/android/beacon/BeaconItem$Persistent;", "", "columnIndex", "e", "(Landroid/database/Cursor;I)Ljava/lang/String;", "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/database/Cursor;I)Lorg/json/JSONObject;", "Landroid/database/sqlite/SQLiteDatabase;", "sqLiteDatabase", "", "onCreate", "(Landroid/database/sqlite/SQLiteDatabase;)V", "oldVersion", "newVersion", "onUpgrade", "(Landroid/database/sqlite/SQLiteDatabase;II)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", "Landroid/net/Uri;", "url", "", "headers", "", "addTimestamp", "payload", "a", "(Landroid/net/Uri;Ljava/util/Map;JLorg/json/JSONObject;)Lcom/yandex/android/beacon/BeaconItem$Persistent;", "item", "", "g", "(Lcom/yandex/android/beacon/BeaconItem$Persistent;)Z", "Companion", "Factory", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class SendBeaconDb extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: c */
    private static final String[] f131556c = {BaseEntity.f107935ID, "url", "headers", "add_timestamp", "payload"};

    /* JADX INFO: renamed from: d */
    public static Factory f131557d = SendBeaconDb$Companion$factory$1.f131558a;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/android/beacon/SendBeaconDb$Factory;", "", "Landroid/content/Context;", "context", "", "databaseName", "Lcom/yandex/android/beacon/SendBeaconDb;", "a", "(Landroid/content/Context;Ljava/lang/String;)Lcom/yandex/android/beacon/SendBeaconDb;", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public interface Factory {
        /* JADX INFO: renamed from: a */
        SendBeaconDb mo119893a(Context context, String databaseName);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendBeaconDb(Context context, String databaseName) {
        super(context, databaseName, (SQLiteDatabase.CursorFactory) null, 2);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(databaseName, "databaseName");
        Assert.m123221j(context instanceof Application);
    }

    /* JADX INFO: renamed from: c */
    private BeaconItem.Persistent m119887c(Cursor cursor) {
        Uri uri = Uri.parse(cursor.getString(1));
        Intrinsics.m151743i(uri, "parse(cursor.getString(1))");
        return new BeaconItem.Persistent(uri, SerializationUtils.m119931a(cursor.getString(2)), m119888d(cursor, 4), cursor.getLong(3), cursor.getLong(0));
    }

    /* JADX INFO: renamed from: d */
    private JSONObject m119888d(Cursor cursor, int i3) {
        String strM119889e = m119889e(cursor, i3);
        if (strM119889e == null || strM119889e.length() <= 0) {
            return null;
        }
        try {
            return new JSONObject(strM119889e);
        } catch (JSONException e3) {
            Assert.m123222k("Payload parsing exception: " + e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private String m119889e(Cursor cursor, int i3) {
        if (cursor.isNull(i3)) {
            return null;
        }
        return cursor.getString(i3);
    }

    /* JADX INFO: renamed from: a */
    public BeaconItem.Persistent m119890a(Uri url, Map headers, long addTimestamp, JSONObject payload) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(headers, "headers");
        ContentValues contentValues = new ContentValues(3);
        contentValues.put("url", url.toString());
        contentValues.put("headers", SerializationUtils.m119932b(headers));
        contentValues.put("add_timestamp", Long.valueOf(addTimestamp));
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            long jInsert = writableDatabase.insert("items", null, contentValues);
            CloseableKt.m151481a(writableDatabase, null);
            return new BeaconItem.Persistent(url, headers, payload, addTimestamp, jInsert);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(writableDatabase, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public List m119891b() {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = getReadableDatabase();
        Cursor cursorQuery = null;
        try {
            cursorQuery = readableDatabase.query("items", f131556c, null, null, null, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    arrayList.add(m119887c(cursorQuery));
                }
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            readableDatabase.close();
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m119892g(BeaconItem.Persistent item) {
        if (item == null) {
            return false;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            int iDelete = writableDatabase.delete("items", "_id = ?", new String[]{String.valueOf(item.getRowId())});
            CloseableKt.m151481a(writableDatabase, null);
            return iDelete != 0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(writableDatabase, th);
                throw th2;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        Intrinsics.m151744j(sqLiteDatabase, "sqLiteDatabase");
        sqLiteDatabase.execSQL("\n            CREATE TABLE items(\n            _id INTEGER PRIMARY KEY AUTOINCREMENT,\n            url TEXT NOT NULL,\n            headers TEXT,\n            add_timestamp INTEGER, \n            payload TEXT)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int oldVersion, int newVersion) {
        Intrinsics.m151744j(sqLiteDatabase, "sqLiteDatabase");
        if (oldVersion == 1) {
            sqLiteDatabase.execSQL("\n            ALTER TABLE items ADD COLUMN payload TEXT;\n        ");
        }
    }
}

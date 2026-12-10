package com.json;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import android.provider.BaseColumns;
import android.util.Log;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.q9 */
/* JADX INFO: loaded from: classes5.dex */
public class C13941q9 extends SQLiteOpenHelper implements InterfaceC13587ie {

    /* JADX INFO: renamed from: f */
    private static C13941q9 f102624f = null;

    /* JADX INFO: renamed from: g */
    private static final String f102625g = " TEXT";

    /* JADX INFO: renamed from: h */
    private static final String f102626h = " INTEGER";

    /* JADX INFO: renamed from: i */
    private static final String f102627i = ",";

    /* JADX INFO: renamed from: a */
    private final C13978r9 f102628a;

    /* JADX INFO: renamed from: b */
    private final int f102629b;

    /* JADX INFO: renamed from: c */
    private final int f102630c;

    /* JADX INFO: renamed from: d */
    private final String f102631d;

    /* JADX INFO: renamed from: e */
    private final String f102632e;

    /* JADX INFO: renamed from: com.ironsource.q9$a */
    /* JADX INFO: loaded from: classes14.dex */
    static abstract class a implements BaseColumns {

        /* JADX INFO: renamed from: a */
        public static final String f102633a = "events";

        /* JADX INFO: renamed from: b */
        public static final int f102634b = 4;

        /* JADX INFO: renamed from: c */
        public static final String f102635c = "eventid";

        /* JADX INFO: renamed from: d */
        public static final String f102636d = "timestamp";

        /* JADX INFO: renamed from: e */
        public static final String f102637e = "type";

        /* JADX INFO: renamed from: f */
        public static final String f102638f = "data";

        a() {
        }
    }

    public C13941q9(Context context, String str, int i3) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i3);
        this.f102628a = new C13978r9();
        this.f102629b = 4;
        this.f102630c = CommonGatewayClient.CODE_400;
        this.f102631d = "DROP TABLE IF EXISTS events";
        this.f102632e = "CREATE TABLE events (_id INTEGER PRIMARY KEY,eventid INTEGER,timestamp INTEGER,type TEXT,data TEXT )";
    }

    /* JADX INFO: renamed from: a */
    private ContentValues m97591a(C13657kb c13657kb, String str) {
        if (c13657kb == null) {
            return null;
        }
        ContentValues contentValues = new ContentValues(4);
        contentValues.put("eventid", Integer.valueOf(c13657kb.m95697c()));
        contentValues.put("timestamp", Long.valueOf(c13657kb.m95698d()));
        contentValues.put("type", str);
        contentValues.put("data", c13657kb.m95692a());
        return contentValues;
    }

    /* JADX INFO: renamed from: a */
    private synchronized SQLiteDatabase m97592a(boolean z2) throws Throwable {
        int i3 = 0;
        while (true) {
            try {
                if (z2) {
                    return this.f102628a.m97703a(true, this);
                }
                return this.f102628a.m97703a(false, this);
            } catch (Throwable th) {
                try {
                    C13582i9.m95343d().m95345a(th);
                    i3++;
                    if (i3 >= 4) {
                        throw th;
                    }
                    SystemClock.sleep(i3 * CommonGatewayClient.CODE_400);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C13941q9 m97593a(Context context, String str, int i3) {
        try {
            if (f102624f == null) {
                f102624f = new C13941q9(context, str, i3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f102624f;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009b A[Catch: all -> 0x006f, PHI: r1
      0x009b: PHI (r1v3 android.database.sqlite.SQLiteDatabase) = (r1v2 android.database.sqlite.SQLiteDatabase), (r1v4 android.database.sqlite.SQLiteDatabase) binds: [B:41:0x0099, B:30:0x0075] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {all -> 0x006f, blocks: (B:3:0x0001, B:24:0x0065, B:26:0x006b, B:29:0x0071, B:42:0x009b, B:36:0x008a, B:38:0x0090, B:40:0x0095, B:47:0x00a3, B:49:0x00a9, B:51:0x00ae, B:53:0x00b4, B:54:0x00b7, B:34:0x007a), top: B:63:0x0001, inners: #0 }] */
    @Override // com.json.InterfaceC13587ie
    /* JADX INFO: renamed from: a */
    public synchronized ArrayList<C13657kb> mo95357a(String str) {
        ArrayList<C13657kb> arrayList;
        SQLiteDatabase sQLiteDatabaseM97592a;
        try {
            arrayList = new ArrayList<>();
            Cursor cursorQuery = null;
            try {
                sQLiteDatabaseM97592a = m97592a(false);
                try {
                    cursorQuery = sQLiteDatabaseM97592a.query("events", null, "type = ?", new String[]{str}, null, null, "timestamp ASC");
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToFirst();
                        while (!cursorQuery.isAfterLast()) {
                            int columnIndex = cursorQuery.getColumnIndex("eventid");
                            if (columnIndex >= 0) {
                                int i3 = cursorQuery.getInt(columnIndex);
                                int columnIndex2 = cursorQuery.getColumnIndex("timestamp");
                                if (columnIndex2 >= 0) {
                                    long j3 = cursorQuery.getLong(columnIndex2);
                                    int columnIndex3 = cursorQuery.getColumnIndex("data");
                                    if (columnIndex3 >= 0) {
                                        arrayList.add(new C13657kb(i3, j3, cursorQuery.getString(columnIndex3)));
                                        cursorQuery.moveToNext();
                                    }
                                }
                            }
                        }
                        cursorQuery.close();
                    }
                    if (!cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    if (sQLiteDatabaseM97592a.isOpen()) {
                        sQLiteDatabaseM97592a.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        C13582i9.m95343d().m95345a(th);
                        Log.e("IronSource", "Exception while loading events: ", th);
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                        if (sQLiteDatabaseM97592a != null && sQLiteDatabaseM97592a.isOpen()) {
                            sQLiteDatabaseM97592a.close();
                        }
                    } catch (Throwable th2) {
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                        if (sQLiteDatabaseM97592a != null && sQLiteDatabaseM97592a.isOpen()) {
                            sQLiteDatabaseM97592a.close();
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                sQLiteDatabaseM97592a = null;
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return arrayList;
    }

    @Override // com.json.InterfaceC13587ie
    /* JADX INFO: renamed from: a */
    public synchronized void mo95358a(List<C13657kb> list, String str) {
        if (list != null) {
            if (!list.isEmpty()) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    SQLiteDatabase sQLiteDatabaseM97592a = m97592a(true);
                    try {
                        Iterator<C13657kb> it = list.iterator();
                        while (it.hasNext()) {
                            ContentValues contentValuesM97591a = m97591a(it.next(), str);
                            if (sQLiteDatabaseM97592a != null && contentValuesM97591a != null) {
                                sQLiteDatabaseM97592a.insert("events", null, contentValuesM97591a);
                            }
                        }
                        if (sQLiteDatabaseM97592a != null && sQLiteDatabaseM97592a.isOpen()) {
                            sQLiteDatabaseM97592a.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        sQLiteDatabase = sQLiteDatabaseM97592a;
                        try {
                            C13582i9.m95343d().m95345a(th);
                            Log.e("IronSource", "Exception while saving events: ", th);
                            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                                sQLiteDatabaseM97592a = sQLiteDatabase;
                            }
                        } catch (Throwable th2) {
                            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                                sQLiteDatabase.close();
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034 A[Catch: all -> 0x0018, PHI: r1
      0x0034: PHI (r1v3 android.database.sqlite.SQLiteDatabase) = (r1v2 android.database.sqlite.SQLiteDatabase), (r1v4 android.database.sqlite.SQLiteDatabase) binds: [B:19:0x0032, B:8:0x0015] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0011, B:20:0x0034, B:18:0x002e, B:25:0x003c, B:27:0x0042, B:28:0x0045, B:16:0x001e), top: B:31:0x0001, inners: #1 }] */
    @Override // com.json.InterfaceC13587ie
    /* JADX INFO: renamed from: b */
    public synchronized void mo95359b(String str) {
        SQLiteDatabase sQLiteDatabaseM97592a;
        String[] strArr = {str};
        try {
            sQLiteDatabaseM97592a = m97592a(true);
            try {
                sQLiteDatabaseM97592a.delete("events", "type = ?", strArr);
                if (sQLiteDatabaseM97592a.isOpen()) {
                    sQLiteDatabaseM97592a.close();
                }
            } catch (Throwable th) {
                th = th;
                try {
                    C13582i9.m95343d().m95345a(th);
                    Log.e("IronSource", "Exception while clearing events: ", th);
                    if (sQLiteDatabaseM97592a != null && sQLiteDatabaseM97592a.isOpen()) {
                        sQLiteDatabaseM97592a.close();
                    }
                } catch (Throwable th2) {
                    if (sQLiteDatabaseM97592a != null && sQLiteDatabaseM97592a.isOpen()) {
                        sQLiteDatabaseM97592a.close();
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabaseM97592a = null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY,eventid INTEGER,timestamp INTEGER,type TEXT,data TEXT )");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS events");
        onCreate(sQLiteDatabase);
    }
}

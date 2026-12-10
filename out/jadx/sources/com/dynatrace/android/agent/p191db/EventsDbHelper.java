package com.dynatrace.android.agent.p191db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import com.unity3d.ads.metadata.PlayerMetaData;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes11.dex */
public class EventsDbHelper extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: f */
    static final int f68796f = EventType.f68511s.m61049b();

    /* JADX INFO: renamed from: g */
    private static final String f68797g = Global.f68522a + "EventsDbHelper";

    /* JADX INFO: renamed from: b */
    private SQLiteStatement f68798b;

    /* JADX INFO: renamed from: c */
    private SQLiteStatement f68799c;

    /* JADX INFO: renamed from: d */
    private SQLiteStatement f68800d;

    public EventsDbHelper(Context context) {
        super(context, "DTXDb", (SQLiteDatabase.CursorFactory) null, 9);
        this.f68798b = getWritableDatabase().compileStatement("DELETE FROM Events WHERE session_start + event_start < ?");
        this.f68799c = getWritableDatabase().compileStatement("DELETE FROM Events WHERE session_start + event_start < ? AND event_id <> " + f68796f);
        this.f68800d = getWritableDatabase().compileStatement("DELETE FROM Events WHERE event_id= ? AND id NOT IN (SELECT id FROM Events WHERE event_id= ? ORDER BY (session_start + event_start) DESC LIMIT ?)");
    }

    /* JADX INFO: renamed from: h */
    private void m61356h(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61512u(f68797g, "could not delete table " + str, e3);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m61357l(SQLiteDatabase sQLiteDatabase, int i3, int i4, String str) {
        if (Global.f68523b) {
            Utility.m61509r(f68797g, String.format("%s Db.Table(%s.%s) from version %s to %s.", str, "DTXDb", "Events", Integer.valueOf(i3), Integer.valueOf(i4)));
        }
        m61356h(sQLiteDatabase, "Events");
        onCreate(sQLiteDatabase);
    }

    /* JADX INFO: renamed from: a */
    boolean m61358a() {
        return getWritableDatabase().delete("Events", null, null) > 0;
    }

    /* JADX INFO: renamed from: b */
    public void m61359b(long j3, boolean z2) {
        SQLiteStatement sQLiteStatement = z2 ? this.f68799c : this.f68798b;
        sQLiteStatement.bindLong(1, j3);
        int iExecuteUpdateDelete = sQLiteStatement.executeUpdateDelete();
        if (Global.f68523b) {
            Utility.m61509r(f68797g, "Rows deleted: " + iExecuteUpdateDelete);
        }
    }

    /* JADX INFO: renamed from: c */
    public int m61360c(int i3, int i4) {
        long j3 = i3;
        this.f68800d.bindLong(1, j3);
        this.f68800d.bindLong(2, j3);
        this.f68800d.bindLong(3, i4);
        int iExecuteUpdateDelete = this.f68800d.executeUpdateDelete();
        if (Global.f68523b) {
            Utility.m61509r(f68797g, "Rows deleted: " + iExecuteUpdateDelete);
        }
        return iExecuteUpdateDelete;
    }

    /* JADX INFO: renamed from: d */
    void m61361d(long j3, long j4) {
        getWritableDatabase().delete("Events", "visitor_id= ? AND session_id= ?", new String[]{String.valueOf(j3), String.valueOf(j4)});
    }

    /* JADX INFO: renamed from: e */
    public void m61362e(String str) {
        getWritableDatabase().delete("Events", "app_id!= ?", new String[]{str});
    }

    /* JADX INFO: renamed from: g */
    void m61363g(long j3, long j4, int i3, int i4, long j5) {
        int iDelete = getWritableDatabase().delete("Events", "visitor_id= ? AND session_id= ? AND sequence_nr= ? AND server_id= ? AND id<= ?", new String[]{String.valueOf(j3), String.valueOf(j4), String.valueOf(i3), String.valueOf(i4), String.valueOf(j5)});
        if (Global.f68523b) {
            Utility.m61509r(f68797g, "Rows removed: " + iDelete);
        }
    }

    /* JADX INFO: renamed from: i */
    public Cursor m61364i() {
        return m61365j(0L);
    }

    /* JADX INFO: renamed from: j */
    public Cursor m61365j(long j3) {
        String[] strArr = {"id", "visitor_id", "session_id", "sequence_nr", "basic_segment", "event_segment", "event_id", "session_start", "event_start", "multiplicity", PlayerMetaData.KEY_SERVER_ID, "app_id"};
        return getReadableDatabase().query(true, "Events", strArr, "id >= " + j3, null, null, null, "visitor_id ASC, session_id ASC, sequence_nr ASC, server_id ASC, id ASC", null);
    }

    /* JADX INFO: renamed from: k */
    public void m61366k(LinkedList linkedList) {
        if (linkedList == null || linkedList.isEmpty()) {
            return;
        }
        Iterator it = linkedList.iterator();
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            writableDatabase.beginTransaction();
            while (it.hasNext()) {
                try {
                    DatabaseWriteQueue.DatabaseRecord databaseRecord = (DatabaseWriteQueue.DatabaseRecord) it.next();
                    if (databaseRecord.f68791c.m61332m()) {
                        Session session = databaseRecord.f68791c;
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("visitor_id", Long.valueOf(session.f68765b));
                        contentValues.put("session_id", Long.valueOf(session.f68766c));
                        contentValues.put("sequence_nr", Integer.valueOf(session.f68767d));
                        contentValues.put("basic_segment", databaseRecord.f68789a);
                        contentValues.put("event_segment", databaseRecord.f68790b);
                        contentValues.put("event_id", Integer.valueOf(databaseRecord.f68792d));
                        contentValues.put("session_start", Long.valueOf(session.f68764a));
                        contentValues.put("event_start", Long.valueOf(databaseRecord.f68793e));
                        int i3 = session.f68768e;
                        if (i3 == -1) {
                            i3 = 1;
                        }
                        contentValues.put("multiplicity", Integer.valueOf(i3));
                        contentValues.put(PlayerMetaData.KEY_SERVER_ID, Integer.valueOf(databaseRecord.f68794f));
                        contentValues.put("app_id", databaseRecord.f68795g);
                        writableDatabase.insert("Events", null, contentValues);
                    }
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61512u(f68797g, "Error inserting batch record into database.", e3);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean m61367m(Session session) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("multiplicity", Integer.valueOf(session.f68768e));
        return getWritableDatabase().update("Events", contentValues, "visitor_id= ? AND session_id= ?", new String[]{String.valueOf(session.f68765b), String.valueOf(session.f68766c)}) > 0;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (Global.f68523b) {
            Utility.m61509r(f68797g, String.format("Creating Db.Table(%s.%s)", "DTXDb", "Events"));
        }
        try {
            sQLiteDatabase.execSQL("CREATE table Events (id INTEGER PRIMARY KEY AUTOINCREMENT, visitor_id INTEGER NOT NULL, session_id INTEGER NOT NULL, sequence_nr INTEGER NOT NULL, basic_segment TEXT NOT NULL, event_segment TEXT NOT NULL, event_id INTEGER NOT NULL, session_start INTEGER NOT NULL, event_start INTEGER NOT NULL, multiplicity INTEGER NOT NULL,server_id INTEGER NOT NULL,app_id STRING NOT NULL);");
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61512u(f68797g, "CREATE table Events (id INTEGER PRIMARY KEY AUTOINCREMENT, visitor_id INTEGER NOT NULL, session_id INTEGER NOT NULL, sequence_nr INTEGER NOT NULL, basic_segment TEXT NOT NULL, event_segment TEXT NOT NULL, event_id INTEGER NOT NULL, session_start INTEGER NOT NULL, event_start INTEGER NOT NULL, multiplicity INTEGER NOT NULL,server_id INTEGER NOT NULL,app_id STRING NOT NULL);", e3);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        m61357l(sQLiteDatabase, i3, i4, "Downgrading");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        m61357l(sQLiteDatabase, i3, i4, "Upgrading");
    }
}

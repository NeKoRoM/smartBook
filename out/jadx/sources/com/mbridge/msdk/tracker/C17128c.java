package com.mbridge.msdk.tracker;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.c */
/* JADX INFO: loaded from: classes11.dex */
final class C17128c {

    /* JADX INFO: renamed from: a */
    private final C17127b f125476a;

    /* JADX INFO: renamed from: b */
    private final String f125477b;

    /* JADX INFO: renamed from: c */
    private final Object f125478c = new Object();

    public C17128c(C17127b c17127b, String str) {
        this.f125476a = c17127b;
        this.f125477b = str;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m114555a(SQLiteDatabase sQLiteDatabase) {
        return sQLiteDatabase == null || !sQLiteDatabase.isOpen() || sQLiteDatabase.isReadOnly();
    }

    /* JADX INFO: renamed from: b */
    private static void m114556b(SQLiteDatabase sQLiteDatabase) {
        if (C17195y.m114871a(sQLiteDatabase) || !sQLiteDatabase.inTransaction()) {
            return;
        }
        try {
            sQLiteDatabase.endTransaction();
        } catch (Exception e3) {
            if (C17126a.f125474a) {
                Log.e("TrackManager", "endTransaction: ", e3);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m114557c(SQLiteDatabase sQLiteDatabase) {
        if (C17195y.m114871a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.setTransactionSuccessful();
        } catch (Exception e3) {
            if (C17126a.f125474a) {
                Log.e("TrackManager", "transactionSuccess: ", e3);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m114558d(SQLiteDatabase sQLiteDatabase) {
        if (C17195y.m114871a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.beginTransaction();
        } catch (Exception e3) {
            if (C17126a.f125474a) {
                Log.e("TrackManager", "beginTransaction: ", e3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m114559a() {
        SQLiteDatabase writableDatabase;
        synchronized (this.f125478c) {
            int iMax = 0;
            if (C17195y.m114871a(this.f125476a)) {
                return 0;
            }
            Cursor cursorQuery = null;
            try {
                writableDatabase = this.f125476a.getWritableDatabase();
            } catch (Exception e3) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", "getAvailableCount getWritableDatabase: " + e3.getMessage());
                }
                writableDatabase = null;
            }
            try {
                if (m114555a(writableDatabase)) {
                    return 0;
                }
                m114558d(writableDatabase);
                cursorQuery = writableDatabase.query(this.f125477b, null, "state = ? OR state = ?", new String[]{String.valueOf(3), String.valueOf(0)}, null, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToNext()) {
                    iMax = Math.max(cursorQuery.getCount(), 0);
                }
                m114557c(writableDatabase);
                m114556b(writableDatabase);
                return iMax;
            } catch (Exception e4) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", "getAvailableCount: " + e4.getMessage());
                }
                m114556b(writableDatabase);
            } finally {
                m114556b(writableDatabase);
                C17195y.m114869a(cursorQuery);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m114560a(C17134i c17134i) {
        SQLiteDatabase writableDatabase;
        synchronized (this.f125478c) {
            long jInsert = -1;
            if (C17195y.m114871a(this.f125476a)) {
                return -1L;
            }
            try {
                writableDatabase = this.f125476a.getWritableDatabase();
            } catch (Exception e3) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", "insert getWritableDatabase: " + e3.getMessage());
                }
                writableDatabase = null;
            }
            if (m114555a(writableDatabase)) {
                return -1L;
            }
            try {
                try {
                    m114558d(writableDatabase);
                    ContentValues contentValues = new ContentValues(16);
                    C17130e c17130eM114602c = c17134i.m114602c();
                    contentValues.put("name", c17130eM114602c.m114567a());
                    contentValues.put("type", Integer.valueOf(c17130eM114602c.m114574b()));
                    contentValues.put("time_stamp", Long.valueOf(c17130eM114602c.m114581f()));
                    contentValues.put("properties", c17130eM114602c.m114579d().toString());
                    contentValues.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, Integer.valueOf(c17130eM114602c.m114577c()));
                    contentValues.put("state", Integer.valueOf(c17134i.m114604e()));
                    contentValues.put("report_count", Integer.valueOf(c17134i.m114603d()));
                    contentValues.put(CommonUrlParts.UUID, c17130eM114602c.m114580e());
                    contentValues.put("ignore_max_timeout", Integer.valueOf(!c17130eM114602c.m114585j() ? 1 : 0));
                    contentValues.put("ignore_max_retry_times", Integer.valueOf(!c17130eM114602c.m114586k() ? 1 : 0));
                    contentValues.put("invalid_time", Long.valueOf(c17134i.m114606g()));
                    jInsert = writableDatabase.insert(this.f125477b, null, contentValues);
                    m114557c(writableDatabase);
                } catch (Exception e4) {
                    if (C17126a.f125474a) {
                        Log.e("TrackManager", "insert: " + e4.getMessage());
                    }
                }
                m114556b(writableDatabase);
                return jInsert;
            } catch (Throwable th) {
                m114556b(writableDatabase);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final List<C17134i> m114561a(int i3) {
        SQLiteDatabase writableDatabase;
        Throwable th;
        Cursor cursorQuery;
        List<C17134i> list;
        synchronized (this.f125478c) {
            Cursor cursor = null;
            List<C17134i> listM114873b = null;
            cursor = null;
            if (C17195y.m114871a(this.f125476a)) {
                return null;
            }
            try {
                writableDatabase = this.f125476a.getWritableDatabase();
            } catch (Exception e3) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", "getAvailable getWritableDatabase: " + e3.getMessage());
                }
                writableDatabase = null;
            }
            if (m114555a(writableDatabase)) {
                return null;
            }
            try {
                try {
                    m114558d(writableDatabase);
                    cursorQuery = writableDatabase.query(this.f125477b, null, "state = ? OR state = ?", new String[]{String.valueOf(0), String.valueOf(3)}, null, null, "priority DESC", String.valueOf(i3));
                    try {
                        listM114873b = C17195y.m114873b(cursorQuery);
                        m114557c(writableDatabase);
                        m114556b(writableDatabase);
                        C17195y.m114869a(cursorQuery);
                    } catch (Exception e4) {
                        e = e4;
                        List<C17134i> list2 = listM114873b;
                        cursor = cursorQuery;
                        list = list2;
                        if (C17126a.f125474a) {
                            Log.e("TrackManager", "getAvailable: " + e.getMessage());
                        }
                        m114556b(writableDatabase);
                        C17195y.m114869a(cursor);
                        listM114873b = list;
                    } catch (Throwable th2) {
                        th = th2;
                        m114556b(writableDatabase);
                        C17195y.m114869a(cursorQuery);
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    list = null;
                }
                return listM114873b;
            } catch (Throwable th3) {
                Cursor cursor2 = cursor;
                th = th3;
                cursorQuery = cursor2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114562a(List<C17134i> list) {
        SQLiteDatabase writableDatabase;
        synchronized (this.f125478c) {
            if (C17195y.m114871a(this.f125476a) || C17195y.m114872a((List<?>) list)) {
                return;
            }
            try {
                writableDatabase = this.f125476a.getWritableDatabase();
            } catch (Exception e3) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", "updateReportStateReporting getWritableDatabase: " + e3.getMessage());
                }
                writableDatabase = null;
            }
            if (m114555a(writableDatabase)) {
                return;
            }
            try {
                try {
                    m114558d(writableDatabase);
                    for (C17134i c17134i : list) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("state", (Integer) 1);
                        writableDatabase.update(this.f125477b, contentValues, "uuid = ?", new String[]{c17134i.m114605f()});
                    }
                    m114557c(writableDatabase);
                } catch (Exception e4) {
                    if (C17126a.f125474a) {
                        Log.e("TrackManager", "updateReportStateReporting: " + e4.getMessage());
                    }
                }
                m114556b(writableDatabase);
            } catch (Throwable th) {
                m114556b(writableDatabase);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m114563b() {
        SQLiteDatabase writableDatabase;
        synchronized (this.f125478c) {
            int iDelete = -1;
            if (C17195y.m114871a(this.f125476a)) {
                return -1;
            }
            try {
                writableDatabase = this.f125476a.getWritableDatabase();
            } catch (Exception e3) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", "deleteInvalidEvents getWritableDatabase: " + e3.getMessage());
                }
                writableDatabase = null;
            }
            if (m114555a(writableDatabase)) {
                return -1;
            }
            try {
                try {
                    m114558d(writableDatabase);
                    iDelete = writableDatabase.delete(this.f125477b, "state = ? OR state = ?", new String[]{String.valueOf(-1), String.valueOf(2)});
                    m114557c(writableDatabase);
                } catch (Exception e4) {
                    if (C17126a.f125474a) {
                        Log.e("TrackManager", "deleteInvalidEvents: " + e4.getMessage());
                    }
                }
                m114556b(writableDatabase);
                return iDelete;
            } catch (Throwable th) {
                m114556b(writableDatabase);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m114564b(List<C17134i> list) {
        SQLiteDatabase writableDatabase;
        synchronized (this.f125478c) {
            if (C17195y.m114871a(this.f125476a) || C17195y.m114872a((List<?>) list)) {
                return;
            }
            try {
                writableDatabase = this.f125476a.getWritableDatabase();
            } catch (Exception e3) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", "updateReportStateSuccess getWritableDatabase: " + e3.getMessage());
                }
                writableDatabase = null;
            }
            if (m114555a(writableDatabase)) {
                return;
            }
            try {
                try {
                    m114558d(writableDatabase);
                    for (C17134i c17134i : list) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("state", (Integer) 2);
                        writableDatabase.update(this.f125477b, contentValues, "uuid = ?", new String[]{c17134i.m114605f()});
                    }
                    m114557c(writableDatabase);
                } catch (Exception e4) {
                    if (C17126a.f125474a) {
                        Log.e("TrackManager", "updateReportStateSuccess: " + e4.getMessage());
                    }
                }
                m114556b(writableDatabase);
            } catch (Throwable th) {
                m114556b(writableDatabase);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m114565c() {
        SQLiteDatabase writableDatabase;
        synchronized (this.f125478c) {
            if (C17195y.m114871a(this.f125476a)) {
                return;
            }
            try {
                writableDatabase = this.f125476a.getWritableDatabase();
            } catch (Exception e3) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", "updateReportStateForReporting getWritableDatabase: " + e3.getMessage());
                }
                writableDatabase = null;
            }
            if (m114555a(writableDatabase)) {
                return;
            }
            try {
                try {
                    m114558d(writableDatabase);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("state", (Integer) 3);
                    writableDatabase.update(this.f125477b, contentValues, "state = ?", new String[]{String.valueOf(1)});
                    m114557c(writableDatabase);
                } catch (Exception e4) {
                    if (C17126a.f125474a) {
                        Log.e("TrackManager", "updateReportStateForReporting: " + e4.getMessage());
                    }
                }
                m114556b(writableDatabase);
            } catch (Throwable th) {
                m114556b(writableDatabase);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m114566c(List<C17134i> list) {
        SQLiteDatabase writableDatabase;
        synchronized (this.f125478c) {
            if (C17195y.m114871a(this.f125476a) || C17195y.m114872a((List<?>) list)) {
                return;
            }
            try {
                writableDatabase = this.f125476a.getWritableDatabase();
            } catch (Exception e3) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", "updateReportStateFailed getWritableDatabase: " + e3.getMessage());
                }
                writableDatabase = null;
            }
            if (m114555a(writableDatabase)) {
                return;
            }
            try {
                try {
                    m114558d(writableDatabase);
                    for (C17134i c17134i : list) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("state", Integer.valueOf(c17134i.m114604e()));
                        contentValues.put("report_count", Integer.valueOf(c17134i.m114603d()));
                        writableDatabase.update(this.f125477b, contentValues, "uuid = ?", new String[]{c17134i.m114605f()});
                    }
                    m114557c(writableDatabase);
                } catch (Exception e4) {
                    if (C17126a.f125474a) {
                        Log.e("TrackManager", "updateReportStateFailed: " + e4.getMessage());
                    }
                }
                m114556b(writableDatabase);
            } catch (Throwable th) {
                m114556b(writableDatabase);
                throw th;
            }
        }
    }
}

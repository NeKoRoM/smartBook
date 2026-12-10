package com.mbridge.msdk.foundation.p252db;

import android.content.ContentValues;
import android.database.Cursor;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.out.Campaign;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.db.h */
/* JADX INFO: loaded from: classes7.dex */
public class C16330h extends C16321a<Campaign> {

    /* JADX INFO: renamed from: a */
    private static final String f122865a = "com.mbridge.msdk.foundation.db.h";

    /* JADX INFO: renamed from: b */
    private static C16330h f122866b;

    private C16330h(AbstractC16328f abstractC16328f) {
        super(abstractC16328f);
    }

    /* JADX INFO: renamed from: a */
    public static C16330h m112192a(AbstractC16328f abstractC16328f) {
        if (f122866b == null) {
            synchronized (C16330h.class) {
                try {
                    if (f122866b == null) {
                        f122866b = new C16330h(abstractC16328f);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122866b;
    }

    /* JADX INFO: renamed from: b */
    private synchronized boolean m112193b(String str) {
        try {
            Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT play_time FROM dailyplaycap WHERE unit_id= ?", new String[]{str});
            if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                cursorRawQuery.close();
                return true;
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m112194c(String str) {
        try {
            if (getWritableDatabase() == null) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("first_insert_timestamp", (Integer) 0);
            contentValues.put("play_time", (Integer) 0);
            getWritableDatabase().update("dailyplaycap", contentValues, "unit_id = ?", new String[]{str});
        } catch (Throwable unused) {
            C16489af.m112969c(f122865a, "resetTimeAndTimestamp error");
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00aa A[EXC_TOP_SPLITTER, PHI: r1
      0x00aa: PHI (r1v1 android.database.Cursor) = (r1v0 android.database.Cursor), (r1v2 android.database.Cursor) binds: [B:31:0x00b1, B:27:0x00a8] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final synchronized void m112195a(String str) {
        long j3;
        long j4;
        Cursor cursorRawQuery = null;
        try {
            try {
                if (getWritableDatabase() == null) {
                    return;
                }
                ContentValues contentValues = new ContentValues();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (m112193b(str)) {
                    cursorRawQuery = getReadableDatabase().rawQuery("SELECT * FROM dailyplaycap where unit_id = ?", new String[]{str});
                    if (cursorRawQuery == null || cursorRawQuery.getCount() <= 0) {
                        j3 = 0;
                        j4 = 0;
                    } else {
                        cursorRawQuery.moveToFirst();
                        j3 = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("first_insert_timestamp"));
                        j4 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("play_time"));
                        if (jCurrentTimeMillis - 86400000 > j3) {
                            m112194c(str);
                            j4 = 0;
                        }
                    }
                    if (j3 == 0) {
                        contentValues.put("first_insert_timestamp", Long.valueOf(jCurrentTimeMillis));
                    }
                    contentValues.put("play_time", Long.valueOf(j4 + 1));
                    getWritableDatabase().update("dailyplaycap", contentValues, "unit_id = ?", new String[]{str});
                } else {
                    contentValues.put("first_insert_timestamp", Long.valueOf(jCurrentTimeMillis));
                    contentValues.put("play_time", (Long) 1L);
                    contentValues.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
                    getWritableDatabase().insert("dailyplaycap", null, contentValues);
                }
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Throwable unused) {
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                if (0 != 0) {
                    cursorRawQuery.close();
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable unused2) {
                }
            }
            try {
                throw th;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0055 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r0 r1
      0x0055: PHI (r0v2 android.database.Cursor) = (r0v1 android.database.Cursor), (r0v3 android.database.Cursor) binds: [B:25:0x006f, B:21:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r1v1 boolean) = (r1v0 boolean), (r1v3 boolean) binds: [B:25:0x006f, B:21:0x0053] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final boolean m112196a(String str, int i3) {
        Cursor cursorRawQuery = null;
        boolean z2 = false;
        try {
            cursorRawQuery = getReadableDatabase().rawQuery("SELECT * FROM dailyplaycap where unit_id = ?", new String[]{str});
            if (cursorRawQuery != null && cursorRawQuery.getCount() > 0 && cursorRawQuery.moveToFirst()) {
                long j3 = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("first_insert_timestamp"));
                long j4 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("play_time"));
                if (j3 != 0) {
                    if (System.currentTimeMillis() - 86400000 > j3) {
                        m112194c(str);
                    } else if (i3 > 0 && j4 >= i3) {
                        z2 = true;
                    }
                }
            }
            if (cursorRawQuery != null) {
            }
        } catch (Throwable th) {
            try {
                C16489af.m112969c(f122865a, "isOverCap is error" + th);
            } finally {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return z2;
    }
}

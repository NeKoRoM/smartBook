package com.mbridge.msdk.foundation.p252db;

import android.content.ContentValues;
import android.database.Cursor;
import com.mbridge.msdk.foundation.entity.C16383g;
import com.mbridge.msdk.foundation.p252db.p253a.C16322a;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.db.j */
/* JADX INFO: loaded from: classes7.dex */
public class C16332j extends C16321a<C16383g> {

    /* JADX INFO: renamed from: a */
    private static C16332j f122868a;

    private C16332j(AbstractC16328f abstractC16328f) {
        super(abstractC16328f);
    }

    /* JADX INFO: renamed from: a */
    public static C16332j m112201a(AbstractC16328f abstractC16328f) {
        if (f122868a == null) {
            synchronized (C16332j.class) {
                try {
                    if (f122868a == null) {
                        f122868a = new C16332j(abstractC16328f);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122868a;
    }

    /* JADX INFO: renamed from: b */
    private synchronized long m112202b(C16383g c16383g) {
        try {
            C16322a.m112105a().m112109a(c16383g);
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", c16383g.m112313a());
            contentValues.put("fc_a", Integer.valueOf(c16383g.m112319c()));
            contentValues.put("fc_b", Integer.valueOf(c16383g.m112321d()));
            contentValues.put("ts", Long.valueOf(c16383g.m112324f()));
            contentValues.put("impression_count", Integer.valueOf(c16383g.m112323e()));
            contentValues.put("click_count", Integer.valueOf(c16383g.m112317b()));
            contentValues.put("ts", Long.valueOf(c16383g.m112324f()));
            if (getWritableDatabase() == null) {
                return -1L;
            }
            return getWritableDatabase().insert("frequence", null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m112203a() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
            C16322a.m112105a().m112108a(jCurrentTimeMillis);
            String[] strArr = {String.valueOf(jCurrentTimeMillis)};
            if (getWritableDatabase() != null) {
                getWritableDatabase().delete("frequence", "ts< ? ", strArr);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m112204a(C16383g c16383g) {
        if (!m112206b(c16383g.m112313a())) {
            m112202b(c16383g);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m112205a(String str) {
        C16322a.m112105a().m112110a(str);
        if (m112206b(str) && getReadableDatabase() != null) {
            getReadableDatabase().execSQL("UPDATE frequence Set impression_count=impression_count+1 WHERE id= ?", new Object[]{str});
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m112206b(String str) {
        Cursor cursor = null;
        try {
            try {
                synchronized (str) {
                    Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT id FROM frequence WHERE id= ?", new String[]{str});
                    if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                        cursorRawQuery.close();
                        return true;
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return false;
                }
            } catch (Exception unused) {
                if (0 != 0) {
                    cursor.close();
                }
                return false;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }
}

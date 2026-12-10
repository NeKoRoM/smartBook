package com.mbridge.msdk.foundation.p252db;

import android.content.ContentValues;
import android.database.Cursor;
import com.mbridge.msdk.foundation.entity.C16382f;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.db.i */
/* JADX INFO: loaded from: classes11.dex */
public final class C16331i extends C16321a<C16382f> {

    /* JADX INFO: renamed from: a */
    private static C16331i f122867a;

    private C16331i(AbstractC16328f abstractC16328f) {
        super(abstractC16328f);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C16331i m112197a(AbstractC16328f abstractC16328f) {
        try {
            if (f122867a == null) {
                f122867a = new C16331i(abstractC16328f);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f122867a;
    }

    /* JADX INFO: renamed from: a */
    private synchronized boolean m112198a(String str, String str2) {
        try {
            Cursor cursorRawQuery = getReadableDatabase().rawQuery("select id from fq_info where unitId= ?  and id= ? ", new String[]{str, str2});
            if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                cursorRawQuery.close();
                return true;
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return false;
        } catch (Exception e3) {
            e3.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m112199a(C16382f c16382f) {
        try {
            try {
                if (getWritableDatabase() == null) {
                    return;
                }
                if (c16382f != null) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("id", c16382f.m112305a());
                    contentValues.put("time", Long.valueOf(c16382f.m112309b()));
                    contentValues.put(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, c16382f.m112312d());
                    contentValues.put("type", Integer.valueOf(c16382f.m112311c()));
                    if (m112198a(c16382f.m112312d(), c16382f.m112305a())) {
                        getWritableDatabase().update("fq_info", contentValues, "id = ? AND unitId = ? ", new String[]{c16382f.m112305a(), c16382f.m112312d()});
                    } else {
                        getWritableDatabase().insert("fq_info", null, contentValues);
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m112200a(String str) {
        try {
            String[] strArr = {String.valueOf(System.currentTimeMillis() - 86400000), str};
            if (getWritableDatabase() != null) {
                getWritableDatabase().delete("fq_info", "time< ? and unitId=?", strArr);
            }
        } catch (Exception unused) {
        }
    }
}

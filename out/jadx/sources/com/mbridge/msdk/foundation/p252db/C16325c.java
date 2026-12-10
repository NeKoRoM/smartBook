package com.mbridge.msdk.foundation.p252db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p248b.C16305b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.db.c */
/* JADX INFO: loaded from: classes14.dex */
public class C16325c extends C16321a {

    /* JADX INFO: renamed from: a */
    private static final String f122836a = "com.mbridge.msdk.foundation.db.c";

    /* JADX INFO: renamed from: b */
    private static volatile C16325c f122837b;

    private C16325c(AbstractC16328f abstractC16328f) {
        super(abstractC16328f);
    }

    /* JADX INFO: renamed from: a */
    public static C16325c m112126a(AbstractC16328f abstractC16328f) {
        if (f122837b == null) {
            synchronized (C16325c.class) {
                try {
                    if (f122837b == null) {
                        f122837b = new C16325c(abstractC16328f);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122837b;
    }

    /* JADX INFO: renamed from: a */
    private synchronized boolean m112127a(String str, String str2) {
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT rid FROM CacheCampaign WHERE rid= ? AND unitid = ? ", new String[]{str, str2});
        if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
            try {
                cursorRawQuery.close();
            } catch (Exception unused) {
            }
            return true;
        }
        if (cursorRawQuery != null) {
            try {
                cursorRawQuery.close();
            } catch (Exception unused2) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final long m112128a(String str, String str2, String str3, int i3) {
        if (!m112127a(str, str3)) {
            return -1L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("state", Integer.valueOf(i3));
        return getWritableDatabase().update("CacheCampaign", contentValues, "rid= ? AND unitid = ? AND state = 0", new String[]{str, str3});
    }

    /* JADX INFO: renamed from: a */
    public final long m112129a(List<CampaignEx> list, String str) {
        CampaignEx campaignEx;
        if (list != null) {
            try {
                if (list.size() == 0 || TextUtils.isEmpty(str) || (campaignEx = list.get(0)) == null) {
                    return 0L;
                }
                if (getWritableDatabase() == null) {
                    return -1L;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("rid", campaignEx.getRequestId());
                contentValues.put("lrid", campaignEx.getLocalRequestId());
                contentValues.put("unitid", str);
                JSONArray jSONArray = new JSONArray();
                Iterator<CampaignEx> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(CampaignEx.campaignToJsonObject(it.next()));
                }
                contentValues.put("campaigns", jSONArray.toString());
                contentValues.put("ts", Long.valueOf(campaignEx.getTimestamp()));
                long candidateCacheTime = campaignEx.getCandidateCacheTime();
                if (candidateCacheTime == 0) {
                    candidateCacheTime = campaignEx.getPlctb();
                    if (candidateCacheTime == 0) {
                        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
                        if (c16180gM111490b == null) {
                            C16181h.m111482a();
                            c16180gM111490b = C16182i.m111503a();
                        }
                        candidateCacheTime = c16180gM111490b.m111307ad();
                    }
                }
                try {
                    if (C16491ah.m112977a().m112988a("c_e_t", false)) {
                        candidateCacheTime *= 24;
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                contentValues.put("interval_ts", Long.valueOf(candidateCacheTime * 1000));
                contentValues.put("ecppv", campaignEx.getEcppv());
                contentValues.put("show_count", Integer.valueOf(campaignEx.getShowCount()));
                contentValues.put("state", (Integer) 0);
                return m112127a(campaignEx.getRequestId(), str) ? getWritableDatabase().update("CacheCampaign", contentValues, "rid= ? AND lrid= ? AND unitid = ? AND state = 1", new String[]{campaignEx.getRequestId(), campaignEx.getLocalRequestId(), str}) : getWritableDatabase().insert("CacheCampaign", null, contentValues);
            } catch (Exception e4) {
                e4.printStackTrace();
                return -1L;
            }
        }
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0101 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r5
      0x0101: PHI (r5v4 android.database.Cursor) = (r5v3 android.database.Cursor), (r5v5 android.database.Cursor) binds: [B:33:0x010a, B:27:0x00ff] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final List<C16305b> m112130a(String str, int i3, long j3) {
        Cursor cursorRawQuery;
        try {
            cursorRawQuery = getReadableDatabase().rawQuery("SELECT * FROM CacheCampaign WHERE unitid = ? AND state > ? and (show_time is null or show_time < ? )", new String[]{str, String.valueOf(i3), String.valueOf(j3)});
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.getCount() > 0) {
                        ArrayList arrayList = new ArrayList();
                        while (cursorRawQuery.moveToNext()) {
                            C16305b c16305b = new C16305b();
                            String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("campaigns"));
                            JSONArray jSONArray = new JSONArray(string);
                            if (TextUtils.isEmpty(string)) {
                                try {
                                    cursorRawQuery.close();
                                } catch (Exception unused) {
                                }
                                return null;
                            }
                            if (jSONArray.length() > 0) {
                                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                                for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                                    copyOnWriteArrayList.add(CampaignEx.parseCampaignWithBackData((JSONObject) jSONArray.get(i4)));
                                }
                                c16305b.m111911a(copyOnWriteArrayList);
                            }
                            c16305b.m111915b(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("lrid")));
                            c16305b.m111918c(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("rid")));
                            c16305b.m111920d(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("unitid")));
                            c16305b.m111910a(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("ecppv")));
                            c16305b.m111914b(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("ts")));
                            c16305b.m111913b(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("state")));
                            c16305b.m111908a(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("show_count")));
                            c16305b.m111917c(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("show_time")));
                            c16305b.m111909a(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("interval_ts")));
                            arrayList.add(c16305b);
                        }
                        try {
                            cursorRawQuery.close();
                        } catch (Exception unused2) {
                        }
                        return arrayList;
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        th.printStackTrace();
                    } finally {
                        if (cursorRawQuery != null) {
                            try {
                                cursorRawQuery.close();
                            } catch (Exception unused3) {
                            }
                        }
                    }
                }
            }
            if (cursorRawQuery != null) {
            }
        } catch (Throwable th2) {
            th = th2;
            cursorRawQuery = null;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m112131a(String str, int i3) {
        if (i3 <= 0) {
            i3 = 1;
        }
        try {
            String str2 = "unitid = ? AND ( (ts + interval_ts) < " + System.currentTimeMillis() + " OR show_count >= ?)";
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null) {
                return;
            }
            try {
                writableDatabase.delete("CacheCampaign", str2, new String[]{str, String.valueOf(i3)});
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        } catch (Exception e4) {
            C16489af.m112967b("CacheCampaignDao", e4.getLocalizedMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m112132a(String str, String str2, String str3) {
        try {
            if (m112127a(str2, str)) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                if (writableDatabase == null) {
                    return;
                }
                try {
                    writableDatabase.delete("CacheCampaign", "unitid = ? AND rid = ? ", new String[]{str, str2});
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        } catch (Exception e4) {
            C16489af.m112967b("CampaignDao", e4.getLocalizedMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m112133b(String str, String str2, String str3) {
        if (m112127a(str, str3)) {
            try {
                getWritableDatabase().execSQL("UPDATE CacheCampaign SET show_count = show_count + 1, show_time = ? WHERE rid = ? AND unitid = ? AND state = ?", new Object[]{Long.valueOf(System.currentTimeMillis()), str, str3, "1"});
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }
}

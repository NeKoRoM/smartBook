package com.mbridge.msdk.foundation.p252db;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.C16489af;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.db.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C16333k extends C16321a {

    /* JADX INFO: renamed from: a */
    private static String f122869a = "ReplaceTempDao";

    /* JADX INFO: renamed from: b */
    private static C16333k f122870b;

    private C16333k(AbstractC16328f abstractC16328f) {
        super(abstractC16328f);
    }

    /* JADX INFO: renamed from: a */
    public static C16333k m112207a(AbstractC16328f abstractC16328f) {
        if (f122870b == null) {
            synchronized (C16327e.class) {
                try {
                    if (f122870b == null) {
                        f122870b = new C16333k(abstractC16328f);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122870b;
    }

    /* JADX INFO: renamed from: b */
    private boolean m112208b(String str) {
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT d_value FROM c_replace_temp WHERE d_key= ? ", new String[]{str});
        if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
            try {
                cursorRawQuery.close();
                return true;
            } catch (Exception unused) {
                return true;
            }
        }
        if (cursorRawQuery == null) {
            return false;
        }
        try {
            cursorRawQuery.close();
            return false;
        } catch (Exception unused2) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x006e A[Catch: all -> 0x0067, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0067, blocks: (B:12:0x0035, B:14:0x003b, B:25:0x006e), top: B:50:0x0035 }] */
    /* JADX INFO: renamed from: a */
    public final JSONObject m112209a() {
        JSONObject jSONObject;
        long jCurrentTimeMillis = System.currentTimeMillis() - ((long) 604800000);
        try {
            if (getWritableDatabase() != null) {
                getWritableDatabase().delete("c_replace_temp", "time<?", new String[]{String.valueOf(jCurrentTimeMillis)});
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        JSONObject jSONObject2 = null;
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT * FROM c_replace_temp", null);
        if (cursorRawQuery != null) {
            try {
                if (cursorRawQuery.getCount() > 0) {
                    jSONObject = new JSONObject();
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            jSONObject.put(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("d_key")), new JSONObject(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("d_value"))));
                        } catch (Throwable th) {
                            th = th;
                            try {
                                C16489af.m112967b(f122869a, th.getMessage());
                                if (cursorRawQuery == null) {
                                    return jSONObject;
                                }
                                try {
                                    return jSONObject;
                                } catch (Exception unused) {
                                    return jSONObject;
                                }
                            } finally {
                                if (cursorRawQuery != null) {
                                    try {
                                        cursorRawQuery.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                            }
                        }
                    }
                    jSONObject2 = jSONObject;
                } else if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th2) {
                JSONObject jSONObject3 = jSONObject2;
                th = th2;
                jSONObject = jSONObject3;
            }
        } else if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        if (cursorRawQuery != null) {
            try {
                cursorRawQuery.close();
            } catch (Exception unused3) {
            }
        }
        return jSONObject2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x004e A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r1
      0x004e: PHI (r1v4 org.json.JSONObject) = (r1v0 org.json.JSONObject), (r1v6 org.json.JSONObject) binds: [B:20:0x004c, B:28:0x005a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final JSONObject m112210a(String str) {
        JSONObject jSONObject = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT * FROM c_replace_temp WHERE d_key = ? ", new String[]{str});
        if (cursorRawQuery != null) {
            try {
                if (cursorRawQuery.getCount() > 0) {
                    jSONObject = new JSONObject();
                    while (cursorRawQuery.moveToNext()) {
                        jSONObject = new JSONObject(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("d_value")));
                    }
                } else if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused) {
                    }
                }
                if (cursorRawQuery != null) {
                }
            } catch (Throwable th) {
                try {
                    C16489af.m112967b(f122869a, th.getMessage());
                } finally {
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                        } catch (Exception unused2) {
                        }
                    }
                }
            }
        } else {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            if (cursorRawQuery != null) {
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public final void m112211a(String str, JSONObject jSONObject) {
        try {
            if (getWritableDatabase() == null) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("d_key", str);
            contentValues.put("d_value", jSONObject.toString());
            contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
            if (m112208b(str)) {
                getWritableDatabase().update("c_replace_temp", contentValues, "d_key = ? ", new String[]{str});
            } else {
                getWritableDatabase().insert("c_replace_temp", null, contentValues);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}

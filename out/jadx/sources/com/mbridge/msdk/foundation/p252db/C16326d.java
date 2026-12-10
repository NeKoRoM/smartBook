package com.mbridge.msdk.foundation.p252db;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16495al;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.db.d */
/* JADX INFO: loaded from: classes9.dex */
public class C16326d extends C16321a<JumpLoaderResult> {

    /* JADX INFO: renamed from: a */
    public static final String f122838a = "d";

    /* JADX INFO: renamed from: b */
    private static C16326d f122839b;

    private C16326d(AbstractC16328f abstractC16328f) {
        super(abstractC16328f);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C16326d m112134a(AbstractC16328f abstractC16328f) {
        try {
            if (f122839b == null) {
                f122839b = new C16326d(abstractC16328f);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f122839b;
    }

    /* JADX INFO: renamed from: c */
    private synchronized boolean m112135c(String str, String str2) {
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT id FROM campaignclick WHERE id= ? AND unitid= ?", new String[]{str, str2});
        if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
            cursorRawQuery.close();
            return true;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m112136a(CampaignEx campaignEx, String str) {
        if (campaignEx == null) {
            return 0L;
        }
        try {
            try {
                String strM113091a = C16495al.m113091a(campaignEx.getJumpResult());
                ContentValues contentValues = new ContentValues();
                contentValues.put("id", campaignEx.getId());
                contentValues.put("unitid", str);
                contentValues.put("result", strM113091a);
                contentValues.put("cti", Integer.valueOf(campaignEx.getClickInterval() * 1000));
                contentValues.put("package_name", campaignEx.getPackageName());
                C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
                contentValues.put("ts", Long.valueOf(System.currentTimeMillis()));
                if (c16180gM111490b != null && c16180gM111490b.m111304aa() > 0) {
                    contentValues.put("cpei", Integer.valueOf(c16180gM111490b.m111304aa() * 1000));
                }
                if (c16180gM111490b != null && c16180gM111490b.m111305ab() > 0) {
                    contentValues.put("cpoci", Integer.valueOf(c16180gM111490b.m111305ab() * 1000));
                }
                if (!m112135c(campaignEx.getId(), str)) {
                    return getWritableDatabase().insert("campaignclick", null, contentValues);
                }
                if (getWritableDatabase() == null) {
                    return -1L;
                }
                return getWritableDatabase().update("campaignclick", contentValues, "id = ? AND unitid = ? ", new String[]{campaignEx.getId(), str});
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b(f122838a, e3.getMessage());
                }
                return -1L;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m112137a() {
        try {
            getWritableDatabase().delete("campaignclick", " ( " + System.currentTimeMillis() + " - ts) > cti", null);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b(f122838a, e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m112138a(String str, String str2) {
        try {
            Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT id FROM campaignclick WHERE id= ? AND unitid= ? AND cti + ts > " + System.currentTimeMillis(), new String[]{str, str2});
            if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                cursorRawQuery.close();
                return true;
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return false;
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b(f122838a, e3.getMessage());
            }
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.database.Cursor] */
    /* JADX INFO: renamed from: b */
    public final synchronized JumpLoaderResult m112139b(String str, String str2) {
        Cursor cursorQuery;
        ?? r2 = 0;
        try {
            try {
                try {
                    cursorQuery = getReadableDatabase().query("campaignclick", null, "id=? AND unitid=?", new String[]{str, str2}, null, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                                String string = cursorQuery.getString(cursorQuery.getColumnIndex("result"));
                                if (!TextUtils.isEmpty(string)) {
                                    JumpLoaderResult jumpLoaderResult = (JumpLoaderResult) C16495al.m113090a(string);
                                    cursorQuery.close();
                                    return jumpLoaderResult;
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            if (MBridgeConstans.DEBUG) {
                                C16489af.m112967b(f122838a, e.getMessage());
                            }
                            if (cursorQuery != null) {
                            }
                            return null;
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (r2 != 0) {
                    r2.close();
                }
                throw th;
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            r2 = str;
        }
    }
}

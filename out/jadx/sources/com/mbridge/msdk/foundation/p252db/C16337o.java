package com.mbridge.msdk.foundation.p252db;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.C16390n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C16471n;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16499ap;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.db.o */
/* JADX INFO: loaded from: classes12.dex */
public class C16337o extends C16321a<C16390n> {

    /* JADX INFO: renamed from: a */
    private static final String f122874a = "com.mbridge.msdk.foundation.db.o";

    /* JADX INFO: renamed from: b */
    private static C16337o f122875b;

    private C16337o(AbstractC16328f abstractC16328f) {
        super(abstractC16328f);
    }

    /* JADX INFO: renamed from: a */
    public static C16337o m112232a(AbstractC16328f abstractC16328f) {
        if (f122875b == null) {
            synchronized (C16337o.class) {
                try {
                    if (f122875b == null) {
                        f122875b = new C16337o(abstractC16328f);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122875b;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0020 A[EXC_TOP_SPLITTER, PHI: r0 r1
      0x0020: PHI (r0v4 int) = (r0v0 int), (r0v6 int) binds: [B:20:0x0029, B:14:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0020: PHI (r1v3 android.database.Cursor) = (r1v2 android.database.Cursor), (r1v4 android.database.Cursor) binds: [B:20:0x0029, B:14:0x001e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final synchronized int m112233a() {
        int i3;
        i3 = 0;
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = getReadableDatabase().rawQuery("select count(*) from reward_report", null);
                if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                    i3 = cursorRawQuery.getInt(0);
                }
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m112234a(C16390n c16390n) {
        try {
            if (c16390n != null) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(C14170v8.h.f104159W, c16390n.m112416a());
                    contentValues.put("networkType", Integer.valueOf(c16390n.m112443k()));
                    contentValues.put("network_str", c16390n.m112445l());
                    contentValues.put("isCompleteView", Integer.valueOf(c16390n.m112470z()));
                    contentValues.put("watchedMillis", Integer.valueOf(c16390n.m112410A()));
                    contentValues.put("videoLength", Integer.valueOf(c16390n.m112453p()));
                    if (!TextUtils.isEmpty(c16390n.m112457r())) {
                        contentValues.put("offerUrl", c16390n.m112457r());
                    }
                    if (!TextUtils.isEmpty(c16390n.m112437h())) {
                        contentValues.put("reason", URLEncoder.encode(c16390n.m112437h(), C13832nb.f102272N));
                    }
                    contentValues.put("result", Integer.valueOf(c16390n.m112447m()));
                    contentValues.put(IronSourceConstants.EVENTS_DURATION, c16390n.m112449n());
                    contentValues.put("videoSize", Long.valueOf(c16390n.m112451o()));
                    contentValues.put("type", c16390n.m112461t());
                    String strM112459s = c16390n.m112459s();
                    if (!TextUtils.isEmpty(strM112459s)) {
                        contentValues.put(CampaignEx.ENDCARD_URL, strM112459s);
                    }
                    String strM112455q = c16390n.m112455q();
                    if (!TextUtils.isEmpty(strM112455q)) {
                        contentValues.put(CampaignEx.JSON_KEY_VIDEO_URL, strM112455q);
                    }
                    String strM112433f = c16390n.m112433f();
                    if (!TextUtils.isEmpty(strM112433f)) {
                        contentValues.put("rid", strM112433f);
                    }
                    String strM112435g = c16390n.m112435g();
                    if (!TextUtils.isEmpty(strM112435g)) {
                        contentValues.put("rid_n", strM112435g);
                    }
                    String strM112413D = c16390n.m112413D();
                    if (!TextUtils.isEmpty(strM112413D)) {
                        contentValues.put("template_url", strM112413D);
                    }
                    String strM112469y = c16390n.m112469y();
                    if (!TextUtils.isEmpty(strM112469y)) {
                        contentValues.put(CampaignEx.JSON_KEY_IMAGE_URL, strM112469y);
                    }
                    String strM112427d = c16390n.m112427d();
                    if (!TextUtils.isEmpty(strM112427d)) {
                        contentValues.put("ad_type", URLEncoder.encode(strM112427d, C13832nb.f102272N));
                    }
                    contentValues.put(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, c16390n.m112424c());
                    contentValues.put("campaignId", c16390n.m112430e());
                    if ("2000039".equals(c16390n.m112416a())) {
                        String strM112847a = C16471n.m112847a(c16390n);
                        if (C16499ap.m113096b(strM112847a)) {
                            contentValues.put("h5_click_data", strM112847a);
                        }
                    }
                    String strM112420b = c16390n.m112420b();
                    if (!TextUtils.isEmpty(strM112420b)) {
                        contentValues.put("resource_type", URLEncoder.encode(strM112420b, C13832nb.f102272N));
                    }
                    String strM112441j = c16390n.m112441j();
                    if (!TextUtils.isEmpty(strM112441j)) {
                        contentValues.put("device_id", URLEncoder.encode(strM112441j, C13832nb.f102272N));
                    }
                    String strM112439i = c16390n.m112439i();
                    if (!TextUtils.isEmpty(strM112439i)) {
                        contentValues.put("creative", URLEncoder.encode(strM112439i, C13832nb.f102272N));
                    }
                    contentValues.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, Integer.valueOf(c16390n.m112463u()));
                    return getWritableDatabase().insert("reward_report", null, contentValues);
                } catch (Exception e3) {
                    C16489af.m112967b(f122874a, e3.getMessage());
                }
            }
            return -1L;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x035f A[Catch: all -> 0x0341, Exception -> 0x0369, TRY_ENTER, TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0003, B:128:0x0365, B:129:0x0368, B:125:0x035f, B:109:0x033d, B:117:0x0348), top: B:138:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0365 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x02f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x02fb  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX INFO: renamed from: a */
    public final synchronized List<C16390n> m112235a(String str) {
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2;
        C16390n c16390n;
        String str2;
        ArrayList arrayList;
        Cursor cursor3;
        C16390n c16390n2;
        String str3 = str;
        synchronized (this) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        cursorQuery = getReadableDatabase().query("reward_report", null, "key=?", new String[]{str}, null, null, null);
                        if (cursorQuery != null) {
                            try {
                                if (cursorQuery.getCount() > 0) {
                                    ArrayList arrayList2 = new ArrayList();
                                    while (cursorQuery.moveToNext()) {
                                        String string = cursorQuery.getString(cursorQuery.getColumnIndex(C14170v8.h.f104159W));
                                        int i3 = cursorQuery.getInt(cursorQuery.getColumnIndex("networkType"));
                                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("network_str"));
                                        cursorQuery.getInt(cursorQuery.getColumnIndex("isCompleteView"));
                                        cursorQuery.getInt(cursorQuery.getColumnIndex("watchedMillis"));
                                        int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex("videoLength"));
                                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("offerUrl"));
                                        String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("reason"));
                                        int i5 = cursorQuery.getInt(cursorQuery.getColumnIndex("result"));
                                        String string5 = cursorQuery.getString(cursorQuery.getColumnIndex(IronSourceConstants.EVENTS_DURATION));
                                        int i6 = cursorQuery.getInt(cursorQuery.getColumnIndex("videoSize"));
                                        String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("campaignId"));
                                        String string7 = cursorQuery.getString(cursorQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_URL));
                                        String string8 = cursorQuery.getString(cursorQuery.getColumnIndex(CampaignEx.JSON_KEY_CAMPAIGN_UNITID));
                                        String string9 = cursorQuery.getString(cursorQuery.getColumnIndex("rid"));
                                        String string10 = cursorQuery.getString(cursorQuery.getColumnIndex("rid_n"));
                                        String string11 = cursorQuery.getString(cursorQuery.getColumnIndex("ad_type"));
                                        String string12 = cursorQuery.getString(cursorQuery.getColumnIndex("resource_type"));
                                        ArrayList arrayList3 = arrayList2;
                                        String string13 = cursorQuery.getString(cursorQuery.getColumnIndex("device_id"));
                                        String string14 = cursorQuery.getString(cursorQuery.getColumnIndex("creative"));
                                        int i7 = cursorQuery.getInt(cursorQuery.getColumnIndex(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T));
                                        if (str3.equals("2000021")) {
                                            try {
                                                try {
                                                    c16390n = new C16390n(string, i3, string3, string4, string2);
                                                    c16390n.m112432e(string6);
                                                    c16390n.m112448m(string7);
                                                    c16390n.m112434f(string9);
                                                    c16390n.m112436g(string10);
                                                    c16390n.m112426c(string8);
                                                    str2 = str3;
                                                    cursor2 = cursorQuery;
                                                    if (c16390n != null) {
                                                        try {
                                                            arrayList = arrayList3;
                                                            arrayList.add(c16390n);
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            cursor = cursor2;
                                                            if (cursor != null) {
                                                                try {
                                                                    cursor.close();
                                                                } catch (Exception unused) {
                                                                }
                                                            }
                                                            throw th;
                                                        }
                                                    } else {
                                                        arrayList = arrayList3;
                                                    }
                                                    int i8 = cursor2.getInt(cursor2.getColumnIndex("id"));
                                                    getWritableDatabase().delete("reward_report", "id = ?", new String[]{i8 + ""});
                                                    arrayList2 = arrayList;
                                                    cursorQuery = cursor2;
                                                    str3 = str2;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    e.printStackTrace();
                                                    C16489af.m112967b(f122874a, e.getMessage());
                                                    if (cursorQuery != null) {
                                                        cursorQuery.close();
                                                    }
                                                    return null;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                cursor = cursorQuery;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                throw th;
                                            }
                                        } else if (str3.equals("2000022")) {
                                            try {
                                                cursor3 = cursorQuery;
                                                try {
                                                    c16390n = new C16390n(string, i3, i4, string3, i5, string5, i6, string2);
                                                    c16390n.m112432e(string6);
                                                    c16390n.m112448m(string7);
                                                    c16390n.m112434f(string9);
                                                    c16390n.m112426c(string8);
                                                    c16390n.m112438h(string4);
                                                    c16390n.m112436g(string10);
                                                    c16390n.m112429d(string11);
                                                    str2 = str3;
                                                    cursor2 = cursor3;
                                                    if (c16390n != null) {
                                                        arrayList = arrayList3;
                                                        arrayList.add(c16390n);
                                                    } else {
                                                        arrayList = arrayList3;
                                                    }
                                                    int i9 = cursor2.getInt(cursor2.getColumnIndex("id"));
                                                    getWritableDatabase().delete("reward_report", "id = ?", new String[]{i9 + ""});
                                                    arrayList2 = arrayList;
                                                    cursorQuery = cursor2;
                                                    str3 = str2;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    cursorQuery = cursor3;
                                                    e.printStackTrace();
                                                    C16489af.m112967b(f122874a, e.getMessage());
                                                    if (cursorQuery != null) {
                                                        cursorQuery.close();
                                                    }
                                                    return null;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    cursor = cursor3;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    throw th;
                                                }
                                            } catch (Exception e6) {
                                                e = e6;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                cursor3 = cursorQuery;
                                            }
                                        } else {
                                            cursor3 = cursorQuery;
                                            try {
                                                if (str3.equals("2000025")) {
                                                    c16390n = new C16390n(string, i3, i4, string3, i5, string5, i6, string2);
                                                } else {
                                                    if (str3.equals("2000024")) {
                                                        c16390n = new C16390n(string, i3, string3, string4, string2);
                                                    } else {
                                                        if ("2000039".equals(str3)) {
                                                            try {
                                                                c16390n = new C16390n(cursor3.getString(cursor3.getColumnIndex("h5_click_data")));
                                                                str2 = str3;
                                                                cursor2 = cursor3;
                                                            } catch (Exception e7) {
                                                                e = e7;
                                                                cursorQuery = cursor3;
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                cursor = cursor3;
                                                                if (cursor != null) {
                                                                    cursor.close();
                                                                }
                                                                throw th;
                                                            }
                                                        } else {
                                                            try {
                                                                if ("2000043".equals(str3)) {
                                                                    try {
                                                                        String string15 = cursor3.getString(cursor3.getColumnIndex("type"));
                                                                        String string16 = cursor3.getString(cursor3.getColumnIndex(CampaignEx.ENDCARD_URL));
                                                                        cursor3 = cursor3;
                                                                        C16390n c16390n3 = new C16390n(str, i5, string5, string16, string6, string8, string4, string15);
                                                                        c16390n3.m112434f(string9);
                                                                        c16390n3.m112436g(string10);
                                                                        if (!TextUtils.isEmpty(string6)) {
                                                                            c16390n3.m112432e(string6);
                                                                        }
                                                                        c16390n3.m112425c(i7);
                                                                        c16390n3.m112429d(string11);
                                                                        c16390n3.m112423b(string12);
                                                                        c16390n3.m112442j(string13);
                                                                        c16390n3.m112440i(string14);
                                                                        str2 = str;
                                                                        c16390n = c16390n3;
                                                                        cursor2 = cursor3;
                                                                    } catch (Exception e8) {
                                                                        e = e8;
                                                                        cursor3 = cursor3;
                                                                        cursorQuery = cursor3;
                                                                        e.printStackTrace();
                                                                        C16489af.m112967b(f122874a, e.getMessage());
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        return null;
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        cursor3 = cursor3;
                                                                        cursor = cursor3;
                                                                        if (cursor != null) {
                                                                            cursor.close();
                                                                        }
                                                                        throw th;
                                                                    }
                                                                } else {
                                                                    cursor3 = cursor3;
                                                                    str2 = str;
                                                                    if ("2000045".equals(str2)) {
                                                                        c16390n2 = new C16390n();
                                                                        c16390n2.m112418a(str2);
                                                                        c16390n2.m112417a(i3);
                                                                        c16390n2.m112422b(i5);
                                                                        c16390n2.m112432e(string6);
                                                                        cursor2 = cursor3;
                                                                        c16390n2.m112456q(cursor2.getString(cursor2.getColumnIndex("template_url")));
                                                                        c16390n2.m112438h(string4);
                                                                        c16390n2.m112434f(string9);
                                                                        c16390n2.m112436g(string10);
                                                                        c16390n2.m112426c(string8);
                                                                    } else {
                                                                        cursor2 = cursor3;
                                                                        if ("2000044".equals(str2)) {
                                                                            c16390n2 = new C16390n();
                                                                            c16390n2.m112418a(str2);
                                                                            c16390n2.m112417a(i3);
                                                                            c16390n2.m112432e(string6);
                                                                            c16390n2.m112454p(cursor2.getString(cursor2.getColumnIndex(CampaignEx.JSON_KEY_IMAGE_URL)));
                                                                            c16390n2.m112438h(string4);
                                                                            c16390n2.m112434f(string9);
                                                                            c16390n2.m112436g(string10);
                                                                            c16390n2.m112426c(string8);
                                                                        } else if ("2000054".equals(str2)) {
                                                                            C16390n c16390n4 = new C16390n();
                                                                            c16390n4.m112418a(str2);
                                                                            c16390n4.m112423b(string12);
                                                                            c16390n4.m112426c(string8);
                                                                            c16390n4.m112442j(string13);
                                                                            c16390n4.m112429d(string11);
                                                                            c16390n4.m112432e(string6);
                                                                            c16390n4.m112434f(string9);
                                                                            c16390n4.m112436g(string10);
                                                                            c16390n4.m112422b(i5);
                                                                            c16390n4.m112438h(string4);
                                                                            c16390n4.m112417a(i3);
                                                                            c16390n4.m112440i(string14);
                                                                            c16390n4.m112425c(i7);
                                                                            c16390n = c16390n4;
                                                                        } else {
                                                                            c16390n = null;
                                                                        }
                                                                    }
                                                                    c16390n = c16390n2;
                                                                }
                                                            } catch (Exception e9) {
                                                                e = e9;
                                                                cursor2 = cursor3;
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                cursor2 = cursor3;
                                                                cursor = cursor2;
                                                                if (cursor != null) {
                                                                    cursor.close();
                                                                }
                                                                throw th;
                                                            }
                                                        }
                                                        if (c16390n != null) {
                                                            arrayList = arrayList3;
                                                            arrayList.add(c16390n);
                                                        } else {
                                                            arrayList = arrayList3;
                                                        }
                                                        int i10 = cursor2.getInt(cursor2.getColumnIndex("id"));
                                                        getWritableDatabase().delete("reward_report", "id = ?", new String[]{i10 + ""});
                                                        arrayList2 = arrayList;
                                                        cursorQuery = cursor2;
                                                        str3 = str2;
                                                    }
                                                    cursorQuery = cursor2;
                                                    e.printStackTrace();
                                                    C16489af.m112967b(f122874a, e.getMessage());
                                                    if (cursorQuery != null) {
                                                        cursorQuery.close();
                                                    }
                                                }
                                                str2 = str3;
                                                cursor2 = cursor3;
                                                if (c16390n != null) {
                                                    arrayList = arrayList3;
                                                    arrayList.add(c16390n);
                                                } else {
                                                    arrayList = arrayList3;
                                                }
                                                int i11 = cursor2.getInt(cursor2.getColumnIndex("id"));
                                                getWritableDatabase().delete("reward_report", "id = ?", new String[]{i11 + ""});
                                                arrayList2 = arrayList;
                                                cursorQuery = cursor2;
                                                str3 = str2;
                                            } catch (Exception e10) {
                                                e = e10;
                                                cursor2 = cursor3;
                                            } catch (Throwable th8) {
                                                th = th8;
                                                cursor2 = cursor3;
                                            }
                                        }
                                    }
                                    ArrayList arrayList4 = arrayList2;
                                    try {
                                        cursorQuery.close();
                                    } catch (Exception unused2) {
                                    }
                                    return arrayList4;
                                }
                            } catch (Exception e11) {
                                e = e11;
                            } catch (Throwable th9) {
                                th = th9;
                                cursor2 = cursorQuery;
                            }
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } catch (Exception e12) {
                        e = e12;
                        cursorQuery = null;
                    } catch (Throwable th10) {
                        th = th10;
                        cursor = null;
                    }
                }
            } catch (Exception unused3) {
            }
            return null;
        }
    }
}

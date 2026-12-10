package com.mbridge.msdk.newreward.function.p302d;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.common.DatabaseUtils;
import com.mbridge.msdk.newreward.function.common.JSONUtils;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeTaskManager;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p306h.C16787c;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.d.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C16766a {

    /* JADX INFO: renamed from: a */
    private SQLiteDatabase f124828a;

    /* JADX INFO: renamed from: b */
    private final Object f124829b = new Object();

    public C16766a(SQLiteDatabase sQLiteDatabase) {
        this.f124828a = sQLiteDatabase;
    }

    /* JADX INFO: renamed from: a */
    private static String m114109a() {
        return "ad_type=? and app_id=? and placement_id=? and unit_id=? and (state in (6,402,406,403,8,7) or invalid_time<? )";
    }

    /* JADX INFO: renamed from: a */
    private static List<C16686b> m114110a(Cursor cursor) {
        cursor = cursor;
        if (cursor == null || cursor.getCount() <= 0) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int columnIndex = cursor.getColumnIndex("ad_type");
            int columnIndex2 = cursor.getColumnIndex("app_id");
            int columnIndex3 = cursor.getColumnIndex("placement_id");
            int columnIndex4 = cursor.getColumnIndex(MBridgeConstans.PROPERTIES_UNIT_ID);
            int columnIndex5 = cursor.getColumnIndex(CommonUrlParts.REQUEST_ID);
            int columnIndex6 = cursor.getColumnIndex("local_id");
            int columnIndex7 = cursor.getColumnIndex("bid_token");
            int columnIndex8 = cursor.getColumnIndex("header_bidding");
            int columnIndex9 = cursor.getColumnIndex("load_start_time");
            int columnIndex10 = cursor.getColumnIndex("backup_id");
            int columnIndex11 = cursor.getColumnIndex("state");
            int columnIndex12 = cursor.getColumnIndex("template");
            int columnIndex13 = cursor.getColumnIndex("invalid_time");
            int columnIndex14 = cursor.getColumnIndex("invalid_time_2");
            ArrayList arrayList2 = arrayList;
            int columnIndex15 = cursor.getColumnIndex("invalid_time_backup");
            int columnIndex16 = cursor.getColumnIndex("ecppv");
            int columnIndex17 = cursor.getColumnIndex("session_id");
            int i3 = columnIndex14;
            int columnIndex18 = cursor.getColumnIndex("system_id");
            int i4 = columnIndex13;
            int columnIndex19 = cursor.getColumnIndex("show_count");
            int columnIndex20 = cursor.getColumnIndex(AbstractC16378b.JSON_KEY_PARENT_SESSION_ID);
            int columnIndex21 = cursor.getColumnIndex("data");
            int columnIndex22 = cursor.getColumnIndex("token_rule");
            int columnIndex23 = cursor.getColumnIndex(AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX);
            int columnIndex24 = cursor.getColumnIndex(AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX);
            while (cursor.moveToNext()) {
                int i5 = columnIndex24;
                int i6 = columnIndex;
                int i7 = columnIndex2;
                int i8 = columnIndex3;
                int i9 = columnIndex4;
                C16686b c16686b = new C16686b(cursor.getInt(columnIndex), cursor.getString(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4));
                c16686b.m113867a(cursor.getString(columnIndex5));
                c16686b.m113874b(cursor.getString(columnIndex6));
                String string = cursor.getString(columnIndex7);
                c16686b.m113880c(string);
                boolean z2 = true;
                if (cursor.getInt(columnIndex8) != 1) {
                    z2 = false;
                }
                c16686b.m113870a(z2);
                c16686b.m113887e(cursor.getLong(columnIndex9));
                c16686b.m113884d(cursor.getString(columnIndex17));
                c16686b.m113888e(cursor.getString(columnIndex18));
                c16686b.m113891f(cursor.getString(columnIndex10));
                c16686b.m113878c(cursor.getInt(columnIndex11));
                c16686b.m113882d(cursor.getInt(columnIndex12));
                int i10 = columnIndex18;
                int i11 = columnIndex17;
                int i12 = i4;
                c16686b.m113873b(cursor.getLong(i12));
                i4 = i12;
                int i13 = i3;
                c16686b.m113879c(cursor.getLong(i13));
                i3 = i13;
                int i14 = columnIndex15;
                c16686b.m113883d(cursor.getLong(i14));
                columnIndex15 = i14;
                int i15 = columnIndex16;
                c16686b.m113864a(cursor.getDouble(i15));
                int i16 = columnIndex19;
                c16686b.m113886e(cursor.getInt(i16));
                columnIndex16 = i15;
                int i17 = columnIndex20;
                c16686b.m113894g(cursor.getString(i17));
                int i18 = columnIndex22;
                c16686b.m113904k(cursor.getInt(i18));
                columnIndex22 = i18;
                int i19 = columnIndex23;
                c16686b.m113872b(cursor.getInt(i19));
                columnIndex23 = i19;
                c16686b.m113865a(cursor.getInt(i5));
                columnIndex21 = columnIndex21;
                JSONObject jSONObject = JSONUtils.parse(cursor.getString(columnIndex21));
                c16686b.m113869a(jSONObject);
                arrayList2 = arrayList2;
                arrayList2.add(c16686b);
                CampaignUnit campaignUnit = AbstractC16378b.parseCampaignUnit(jSONObject, string);
                if (campaignUnit != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList<CampaignEx> ads = campaignUnit.getAds();
                    if (ads != null) {
                        MBridgeGlobalCommon.handlerCampaigns(c16686b.m113892g(), c16686b, ads, arrayList3);
                        c16686b.m113875b(ads);
                        c16686b.m113868a(arrayList3);
                    }
                }
                columnIndex20 = i17;
                columnIndex18 = i10;
                columnIndex17 = i11;
                columnIndex24 = i5;
                columnIndex = i6;
                columnIndex3 = i8;
                columnIndex4 = i9;
                columnIndex19 = i16;
                columnIndex2 = i7;
            }
            return arrayList2;
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("CampaignTable", "parseCampaignTable: ", e3);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private Runnable m114111b(final int i3, final String str, final String str2, final String str3, final int i4, final C16686b c16686b) {
        return new Runnable() { // from class: com.mbridge.msdk.newreward.function.d.a.5
            @Override // java.lang.Runnable
            public final void run() {
                C16686b c16686b2 = c16686b;
                if (c16686b2 == null) {
                    C16766a.this.m114122b(i3, str, str2, str3, i4);
                    return;
                }
                List<C16686b> listM114113a = C16766a.this.m114113a(c16686b2.m113877c(), c16686b.m113881d(), c16686b.m113885e(), c16686b.m113900i(), 0, c16686b.m113892g());
                if (c16686b.m113863a() <= 0 || listM114113a == null || listM114113a.isEmpty()) {
                    if (c16686b.m113863a() != 0 || listM114113a == null || listM114113a.isEmpty() || listM114113a.get(0).m113913t() <= 0) {
                        C16766a.this.m114122b(i3, str, str2, str3, i4);
                    }
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final List<C16686b> m114112a(int i3, String str, String str2, boolean z2) {
        Cursor cursorQuery;
        Cursor cursor = null;
        if (!DatabaseUtils.isDatabaseAvailable(this.f124828a)) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("CampaignTable", "find: database is not available");
            }
            return null;
        }
        synchronized (this.f124829b) {
            try {
                try {
                    cursorQuery = this.f124828a.query("campaign", null, "ad_type=? and app_id=? and placement_id=? and unit_id=? and header_bidding=? and state in (401,404,405)", new String[]{String.valueOf(i3), C16315c.m112030m().m111997k(), str, str2, String.valueOf(z2 ? 1 : 0)}, null, null, "load_start_time desc");
                    try {
                        try {
                            List<C16686b> listM114110a = m114110a(cursorQuery);
                            if (listM114110a == null || listM114110a.size() == 0) {
                                if (MBridgeConstans.DEBUG) {
                                    C16489af.m112967b("CampaignTable", "find: mBridgeCampaigns is null or empty");
                                }
                            }
                            DatabaseUtils.closeCursor(cursorQuery);
                            return listM114110a;
                        } catch (Exception e3) {
                            e = e3;
                            if (MBridgeConstans.DEBUG) {
                                C16489af.m112968b("CampaignTable", "find: ", e);
                            }
                            DatabaseUtils.closeCursor(cursorQuery);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        DatabaseUtils.closeCursor(cursor);
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (Exception e4) {
                e = e4;
                cursorQuery = null;
            } catch (Throwable th3) {
                th = th3;
                DatabaseUtils.closeCursor(cursor);
                throw th;
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0095: MOVE (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:30:0x0095 */
    /* JADX INFO: renamed from: a */
    public final List<C16686b> m114113a(int i3, String str, String str2, boolean z2, int i4, String str3) {
        Cursor cursorQuery;
        Cursor cursor;
        String str4;
        String[] strArr;
        Cursor cursor2 = null;
        if (!DatabaseUtils.isDatabaseAvailable(this.f124828a)) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("CampaignTable", "find: database is not available");
            }
            return null;
        }
        synchronized (this.f124829b) {
            try {
                try {
                    try {
                        String strValueOf = String.valueOf(z2 ? 1 : 0);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String strM111997k = C16315c.m112030m().m111997k();
                        if (TextUtils.isEmpty(str3)) {
                            str4 = "ad_type=? and app_id=? and placement_id=? and unit_id=? and header_bidding=? and state=? and invalid_time>?";
                            strArr = new String[]{String.valueOf(i3), strM111997k, str, str2, strValueOf, String.valueOf(3), String.valueOf(jCurrentTimeMillis)};
                        } else {
                            str4 = "local_id=? and ad_type=? and app_id=? and placement_id=? and unit_id=? and header_bidding=? and state=? and invalid_time>?";
                            strArr = new String[]{str3, String.valueOf(i3), strM111997k, str, str2, strValueOf, String.valueOf(3), String.valueOf(jCurrentTimeMillis)};
                        }
                        cursorQuery = this.f124828a.query("campaign", null, str4, strArr, null, null, "load_start_time desc", String.valueOf(i4 <= 0 ? Integer.MAX_VALUE : i4));
                        try {
                            List<C16686b> listM114110a = m114110a(cursorQuery);
                            if (listM114110a == null || listM114110a.size() == 0) {
                                if (MBridgeConstans.DEBUG) {
                                    C16489af.m112967b("CampaignTable", "find: mBridgeCampaigns is null or empty");
                                }
                            }
                            DatabaseUtils.closeCursor(cursorQuery);
                            return listM114110a;
                        } catch (Exception e3) {
                            e = e3;
                            if (MBridgeConstans.DEBUG) {
                                C16489af.m112968b("CampaignTable", "find: ", e);
                            }
                            DatabaseUtils.closeCursor(cursorQuery);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor2 = cursor;
                        DatabaseUtils.closeCursor(cursor2);
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    cursorQuery = null;
                } catch (Throwable th2) {
                    th = th2;
                    DatabaseUtils.closeCursor(cursor2);
                    throw th;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114114a(final int i3, final String str, final String str2) {
        MBridgeTaskManager.campaignTableExecute(new Runnable() { // from class: com.mbridge.msdk.newreward.function.d.a.6
            @Override // java.lang.Runnable
            public final void run() {
                C16766a.this.m114126d(i3, str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m114115a(int i3, String str, String str2, String str3, int i4) {
        MBridgeTaskManager.campaignTableExecute(m114111b(i3, str, str2, str3, i4, null));
    }

    /* JADX INFO: renamed from: a */
    public final void m114116a(int i3, String str, String str2, String str3, int i4, C16686b c16686b) {
        MBridgeTaskManager.campaignTableExecute(m114111b(i3, str, str2, str3, i4, c16686b));
    }

    /* JADX INFO: renamed from: a */
    public final void m114117a(final int i3, final String str, final String str2, final String str3, final boolean z2, final String str4, final long j3) {
        MBridgeTaskManager.campaignTableExecute(new Runnable() { // from class: com.mbridge.msdk.newreward.function.d.a.1
            @Override // java.lang.Runnable
            public final void run() {
                C16766a.this.m114123b(i3, str, str2, str3, z2, str4, j3);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m114118a(final int i3, final String str, final String str2, final boolean z2, final int i4, final InterfaceC16767b interfaceC16767b) {
        MBridgeTaskManager.campaignTableExecute(new Runnable() { // from class: com.mbridge.msdk.newreward.function.d.a.4
            @Override // java.lang.Runnable
            public final void run() {
                List<C16686b> listM114113a = C16766a.this.m114113a(i3, str, str2, z2, i4, "");
                if (listM114113a == null || listM114113a.size() == 0) {
                    InterfaceC16767b interfaceC16767b2 = interfaceC16767b;
                    if (interfaceC16767b2 != null) {
                        interfaceC16767b2.mo114080a();
                        return;
                    }
                    return;
                }
                InterfaceC16767b interfaceC16767b3 = interfaceC16767b;
                if (interfaceC16767b3 != null) {
                    interfaceC16767b3.mo114081a(listM114113a);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m114119a(final int i3, final String str, final String str2, final boolean z2, final InterfaceC16767b interfaceC16767b) {
        MBridgeTaskManager.campaignTableExecute(new Runnable() { // from class: com.mbridge.msdk.newreward.function.d.a.3
            @Override // java.lang.Runnable
            public final void run() {
                List<C16686b> listM114112a = C16766a.this.m114112a(i3, str, str2, z2);
                if (listM114112a == null || listM114112a.isEmpty()) {
                    InterfaceC16767b interfaceC16767b2 = interfaceC16767b;
                    if (interfaceC16767b2 != null) {
                        interfaceC16767b2.mo114080a();
                        return;
                    }
                    return;
                }
                InterfaceC16767b interfaceC16767b3 = interfaceC16767b;
                if (interfaceC16767b3 != null) {
                    interfaceC16767b3.mo114081a(listM114112a);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m114120a(final C16686b c16686b) {
        MBridgeTaskManager.campaignTableExecute(new Runnable() { // from class: com.mbridge.msdk.newreward.function.d.a.2
            @Override // java.lang.Runnable
            public final void run() {
                C16766a.this.m114124b(c16686b);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m114121b(final int i3, final String str, final String str2) {
        MBridgeTaskManager.campaignTableExecute(new Runnable() { // from class: com.mbridge.msdk.newreward.function.d.a.7
            @Override // java.lang.Runnable
            public final void run() {
                C16766a.this.m114125c(i3, str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m114122b(int i3, String str, String str2, String str3, int i4) {
        SQLiteDatabase sQLiteDatabase;
        if (!DatabaseUtils.isDatabaseAvailable(this.f124828a)) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("CampaignTable", "updateState: database is not available");
                return;
            }
            return;
        }
        synchronized (this.f124829b) {
            try {
                try {
                    DatabaseUtils.beginTransaction(this.f124828a);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("state", Integer.valueOf(i4));
                    int iUpdate = this.f124828a.update("campaign", contentValues, "ad_type=? and app_id=? and placement_id=? and unit_id=? and local_id=?", new String[]{String.valueOf(i3), C16315c.m112030m().m111997k(), str, str2, str3});
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112964a("CampaignTable", "updateState result:  " + iUpdate);
                    }
                    DatabaseUtils.setTransactionSuccessful(this.f124828a);
                    sQLiteDatabase = this.f124828a;
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112968b("CampaignTable", "updateState: ", e3);
                    }
                    sQLiteDatabase = this.f124828a;
                }
                DatabaseUtils.endTransaction(sQLiteDatabase);
            } catch (Throwable th) {
                DatabaseUtils.endTransaction(this.f124828a);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m114123b(int i3, String str, String str2, String str3, boolean z2, String str4, long j3) {
        SQLiteDatabase sQLiteDatabase;
        if (!DatabaseUtils.isDatabaseAvailable(this.f124828a)) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("CampaignTable", "insert: database is not available");
                return;
            }
            return;
        }
        double dM114223d = C16787c.m114223d(str4);
        synchronized (this.f124829b) {
            try {
                try {
                    Cursor cursorQuery = this.f124828a.query("campaign", null, "ad_type=? and app_id=? and placement_id=? and unit_id=? and local_id=?", new String[]{String.valueOf(i3), C16315c.m112030m().m111997k(), str, str2, str3}, null, null, null);
                    if (cursorQuery != null && cursorQuery.getCount() > 0) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112964a("CampaignTable", "insert:  already exist");
                        }
                        DatabaseUtils.closeCursor(cursorQuery);
                        DatabaseUtils.endTransaction(this.f124828a);
                        return;
                    }
                    DatabaseUtils.beginTransaction(this.f124828a);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("ad_type", Integer.valueOf(i3));
                    contentValues.put("app_id", C16315c.m112030m().m111997k());
                    contentValues.put("placement_id", str);
                    contentValues.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                    contentValues.put("local_id", str3);
                    contentValues.put("state", (Integer) 0);
                    contentValues.put("bid_token", str4);
                    contentValues.put("invalid_time", Long.valueOf(j3));
                    contentValues.put("header_bidding", Integer.valueOf(z2 ? 1 : 0));
                    contentValues.put("load_start_time", Long.valueOf(System.currentTimeMillis()));
                    contentValues.put("ecppv", Double.valueOf(dM114223d));
                    contentValues.put(AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, (Integer) 0);
                    contentValues.put(AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, (Integer) 0);
                    long jInsert = this.f124828a.insert("campaign", null, contentValues);
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112964a("CampaignTable", "insert result:  " + jInsert);
                    }
                    DatabaseUtils.setTransactionSuccessful(this.f124828a);
                    sQLiteDatabase = this.f124828a;
                    DatabaseUtils.endTransaction(sQLiteDatabase);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112968b("CampaignTable", "insert: ", e3);
                    }
                    sQLiteDatabase = this.f124828a;
                }
            } catch (Throwable th) {
                DatabaseUtils.endTransaction(this.f124828a);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m114124b(C16686b c16686b) {
        SQLiteDatabase sQLiteDatabase;
        if (c16686b == null) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("CampaignTable", "insert: mBridgeCampaigns is null");
                return;
            }
            return;
        }
        List<C16685a> listM113914u = c16686b.m113914u();
        if (listM113914u == null || listM113914u.isEmpty()) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("CampaignTable", "insert: campaignList is null or empty");
                return;
            }
            return;
        }
        if (!DatabaseUtils.isDatabaseAvailable(this.f124828a)) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("CampaignTable", "insert: database is not available");
                return;
            }
            return;
        }
        synchronized (this.f124829b) {
            try {
                try {
                    DatabaseUtils.beginTransaction(this.f124828a);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(CommonUrlParts.REQUEST_ID, c16686b.m113889f());
                    contentValues.put("session_id", c16686b.m113903k());
                    contentValues.put("system_id", c16686b.m113905l());
                    contentValues.put("backup_id", c16686b.m113906m());
                    contentValues.put("state", Integer.valueOf(c16686b.m113901j()));
                    contentValues.put("template", Integer.valueOf(c16686b.m113908o()));
                    contentValues.put("invalid_time", Long.valueOf(c16686b.m113909p()));
                    contentValues.put("invalid_time_2", Long.valueOf(c16686b.m113910q()));
                    contentValues.put("invalid_time_backup", Long.valueOf(c16686b.m113911r()));
                    contentValues.put("show_count", Integer.valueOf(c16686b.m113913t()));
                    contentValues.put(AbstractC16378b.JSON_KEY_PARENT_SESSION_ID, c16686b.m113907n());
                    contentValues.put("token_rule", Integer.valueOf(c16686b.m113858G()));
                    contentValues.put(AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, Integer.valueOf(c16686b.m113871b()));
                    contentValues.put(AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, Integer.valueOf(c16686b.m113863a()));
                    contentValues.put("data", c16686b.m113915v().toString());
                    long jUpdate = this.f124828a.update("campaign", contentValues, "ad_type=? and app_id=? and placement_id=? and unit_id=? and local_id=?", new String[]{String.valueOf(c16686b.m113877c()), C16315c.m112030m().m111997k(), c16686b.m113881d(), c16686b.m113885e(), c16686b.m113892g()});
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112964a("CampaignTable", "updateCampaign result:  " + jUpdate);
                    }
                    DatabaseUtils.setTransactionSuccessful(this.f124828a);
                    sQLiteDatabase = this.f124828a;
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112968b("CampaignTable", "updateCampaign: ", e3);
                    }
                    sQLiteDatabase = this.f124828a;
                }
                DatabaseUtils.endTransaction(sQLiteDatabase);
            } catch (Throwable th) {
                DatabaseUtils.endTransaction(this.f124828a);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m114125c(int i3, String str, String str2) {
        SQLiteDatabase sQLiteDatabase;
        if (!DatabaseUtils.isDatabaseAvailable(this.f124828a)) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("CampaignTable", "clearLoadCheckCampaigns: database is not available");
                return;
            }
            return;
        }
        synchronized (this.f124829b) {
            try {
                try {
                    DatabaseUtils.beginTransaction(this.f124828a);
                    int iDelete = this.f124828a.delete("campaign", "ad_type=? and app_id=? and placement_id=? and unit_id=? and state in (0,405,401,404)" + Word.TAGS_SPLITTER, new String[]{String.valueOf(i3), C16315c.m112030m().m111997k(), str, str2});
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112964a("CampaignTable", "clearLoadCheckCampaigns result:  " + iDelete);
                    }
                    DatabaseUtils.setTransactionSuccessful(this.f124828a);
                    sQLiteDatabase = this.f124828a;
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112968b("CampaignTable", "clearLoadCheckCampaigns: ", e3);
                    }
                    sQLiteDatabase = this.f124828a;
                }
                DatabaseUtils.endTransaction(sQLiteDatabase);
            } catch (Throwable th) {
                DatabaseUtils.endTransaction(this.f124828a);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m114126d(int i3, String str, String str2) {
        SQLiteDatabase sQLiteDatabase;
        if (!DatabaseUtils.isDatabaseAvailable(this.f124828a)) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("CampaignTable", "clearUnInvalidCampaign: database is not available");
                return;
            }
            return;
        }
        synchronized (this.f124829b) {
            try {
                try {
                    DatabaseUtils.beginTransaction(this.f124828a);
                    int iDelete = this.f124828a.delete("campaign", m114109a(), new String[]{String.valueOf(i3), C16315c.m112030m().m111997k(), str, str2, String.valueOf(System.currentTimeMillis())});
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112964a("CampaignTable", "clearUnInvalidCampaign result:  " + iDelete);
                    }
                    DatabaseUtils.setTransactionSuccessful(this.f124828a);
                    sQLiteDatabase = this.f124828a;
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112968b("CampaignTable", "clearUnInvalidCampaign: ", e3);
                    }
                    sQLiteDatabase = this.f124828a;
                }
                DatabaseUtils.endTransaction(sQLiteDatabase);
            } catch (Throwable th) {
                DatabaseUtils.endTransaction(this.f124828a);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final List<String> m114127e(int i3, String str, String str2) {
        Cursor cursor = null;
        if (!DatabaseUtils.isDatabaseAvailable(this.f124828a)) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("CampaignTable", "database is not available");
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this.f124829b) {
            try {
                try {
                    try {
                        Cursor cursorQuery = this.f124828a.query("campaign", null, m114109a(), new String[]{String.valueOf(i3), C16315c.m112030m().m111997k(), str, str2, String.valueOf(System.currentTimeMillis())}, null, null, null, null);
                        if (cursorQuery != null) {
                            try {
                                if (cursorQuery.getCount() > 0) {
                                    int columnIndex = cursorQuery.getColumnIndex("local_id");
                                    while (cursorQuery.moveToNext()) {
                                        String string = cursorQuery.getString(columnIndex);
                                        if (!TextUtils.isEmpty(string)) {
                                            arrayList.add(string);
                                        }
                                    }
                                    DatabaseUtils.closeCursor(cursorQuery);
                                }
                            } catch (Exception e3) {
                                e = e3;
                                cursor = cursorQuery;
                                if (MBridgeConstans.DEBUG) {
                                    C16489af.m112968b("CampaignTable", "find: ", e);
                                }
                                DatabaseUtils.closeCursor(cursor);
                            } catch (Throwable th) {
                                th = th;
                                cursor = cursorQuery;
                                DatabaseUtils.closeCursor(cursor);
                                throw th;
                            }
                            return arrayList;
                        }
                        DatabaseUtils.closeCursor(cursorQuery);
                        return null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }
}

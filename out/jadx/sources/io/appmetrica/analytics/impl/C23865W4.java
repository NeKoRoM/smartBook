package io.appmetrica.analytics.impl;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.p386db.DatabaseScript;
import okhttp3.internal.connection.RealConnection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.W4 */
/* JADX INFO: loaded from: classes14.dex */
public final class C23865W4 extends DatabaseScript {

    /* JADX INFO: renamed from: a */
    public final int f163993a = 2000;

    /* JADX INFO: renamed from: b */
    public final String f163994b = "number";

    /* JADX INFO: renamed from: c */
    public final String f163995c = "global_number";

    /* JADX INFO: renamed from: d */
    public final String f163996d = "number_of_type";

    /* JADX INFO: renamed from: e */
    public final String f163997e = "name";

    /* JADX INFO: renamed from: f */
    public final String f163998f = "value";

    /* JADX INFO: renamed from: g */
    public final String f163999g = "type";

    /* JADX INFO: renamed from: h */
    public final String f164000h = "time";

    /* JADX INFO: renamed from: i */
    public final String f164001i = "session_id";

    /* JADX INFO: renamed from: j */
    public final String f164002j = "error_environment";

    /* JADX INFO: renamed from: k */
    public final String f164003k = "session_type";

    /* JADX INFO: renamed from: l */
    public final String f164004l = "app_environment";

    /* JADX INFO: renamed from: m */
    public final String f164005m = "app_environment_revision";

    /* JADX INFO: renamed from: n */
    public final String f164006n = "truncated";

    /* JADX INFO: renamed from: o */
    public final String f164007o = "custom_type";

    /* JADX INFO: renamed from: p */
    public final String f164008p = "encrypting_mode";

    /* JADX INFO: renamed from: q */
    public final String f164009q = "profile_id";

    /* JADX INFO: renamed from: r */
    public final String f164010r = "first_occurrence_status";

    /* JADX INFO: renamed from: s */
    public final String f164011s = "source";

    /* JADX INFO: renamed from: t */
    public final String f164012t = "attribution_id_changed";

    /* JADX INFO: renamed from: u */
    public final String f164013u = "open_id";

    /* JADX INFO: renamed from: v */
    public final String f164014v = "extras";

    /* JADX INFO: renamed from: w */
    public final String f164015w = "reports";

    /* JADX INFO: renamed from: x */
    public final C24125g7 f164016x = new C24125g7(null, 1, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: a */
    public static boolean m144683a(C24098f7 c24098f7) {
        Long l2;
        EnumC23871Wa enumC23871Wa;
        Long l3;
        Long l4;
        Long l5;
        Integer num;
        Long l6 = c24098f7.f164774a;
        return (l6 == null || l6.longValue() < RealConnection.IDLE_CONNECTION_HEALTHY_NS || c24098f7.f164775b == null || (l2 = c24098f7.f164776c) == null || l2.longValue() < 0 || (enumC23871Wa = c24098f7.f164777d) == null || enumC23871Wa == EnumC23871Wa.EVENT_TYPE_UNDEFINED || (l3 = c24098f7.f164778e) == null || l3.longValue() < 0 || (l4 = c24098f7.f164779f) == null || l4.longValue() < 0 || ((l5 = c24098f7.f164780g.f164653d) != null && l5.longValue() < 0) || ((num = c24098f7.f164780g.f164658i) != null && num.intValue() < 0)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0115 A[PHI: r4
      0x0115: PHI (r4v7 io.appmetrica.analytics.impl.k9) = (r4v5 io.appmetrica.analytics.impl.k9), (r4v6 io.appmetrica.analytics.impl.k9) binds: [B:32:0x0113, B:35:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0118 A[Catch: all -> 0x0120, TRY_LEAVE, TryCatch #0 {all -> 0x0120, blocks: (B:31:0x0107, B:34:0x0118), top: B:57:0x0107, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x011d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0131  */
    /* JADX WARN: Code duplicated, block: B:50:0x014e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0151 A[Catch: all -> 0x016b, TryCatch #4 {all -> 0x016b, blocks: (B:3:0x0005, B:10:0x002a, B:20:0x00e0, B:44:0x0132, B:48:0x0142, B:52:0x0157, B:51:0x0151, B:38:0x0120, B:29:0x0103, B:13:0x00d4, B:16:0x00d9, B:6:0x0024, B:31:0x0107, B:34:0x0118, B:21:0x00ea, B:24:0x00fb, B:27:0x0100), top: B:65:0x0005, inners: #0, #3 }] */
    /* JADX INFO: renamed from: a */
    public final C24098f7 m144684a(Cursor cursor) {
        EnumC23928Yj enumC23928Yj;
        EnumC23438E8 enumC23438E8;
        EnumC23967aa enumC23967aa;
        EnumC23967aa enumC23967aa2;
        EnumC24234k9 enumC24234k9;
        int i3;
        int columnIndex;
        byte[] blob;
        int i4;
        EnumC24234k9 enumC24234k10;
        try {
            Long lValueOf = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.f164001i)));
            int i5 = cursor.getInt(cursor.getColumnIndexOrThrow(this.f164003k));
            EnumC23928Yj enumC23928Yj2 = EnumC23928Yj.FOREGROUND;
            if (i5 != 0) {
                enumC23928Yj2 = EnumC23928Yj.BACKGROUND;
                enumC23928Yj = i5 == 1 ? enumC23928Yj2 : null;
            }
            Long lValueOf2 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.f163994b)));
            EnumC23871Wa enumC23871WaM144697a = EnumC23871Wa.m144697a(cursor.getInt(cursor.getColumnIndexOrThrow(this.f163999g)));
            Long lValueOf3 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.f163995c)));
            Long lValueOf4 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.f164000h)));
            Integer numValueOf = Integer.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(this.f164007o)));
            String string = cursor.getString(cursor.getColumnIndexOrThrow(this.f163997e));
            String string2 = cursor.getString(cursor.getColumnIndexOrThrow(this.f163998f));
            Long lValueOf5 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.f163996d)));
            String string3 = cursor.getString(cursor.getColumnIndexOrThrow(this.f164002j));
            String string4 = cursor.getString(cursor.getColumnIndexOrThrow(this.f164004l));
            Long lValueOf6 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.f164005m)));
            Integer numValueOf2 = Integer.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(this.f164006n)));
            int i6 = cursor.getInt(cursor.getColumnIndexOrThrow(this.f164008p));
            EnumC23438E8 enumC23438E9 = EnumC23438E8.NONE;
            if (i6 == 0) {
                enumC23438E8 = enumC23438E9;
            } else {
                enumC23438E9 = EnumC23438E8.AES_VALUE_ENCRYPTION;
                if (i6 != 2) {
                    enumC23438E9 = EnumC23438E8.EXTERNALLY_ENCRYPTED_EVENT_CRYPTER;
                    if (i6 != 1) {
                        enumC23438E8 = null;
                    }
                }
                enumC23438E8 = enumC23438E9;
            }
            String string5 = cursor.getString(cursor.getColumnIndexOrThrow(this.f164009q));
            try {
                try {
                    try {
                        try {
                            int i7 = cursor.getInt(cursor.getColumnIndexOrThrow(this.f164010r));
                            EnumC23967aa enumC23967aa3 = EnumC23967aa.FIRST_OCCURRENCE;
                            if (i7 != 1) {
                                enumC23967aa3 = EnumC23967aa.NON_FIRST_OCCURENCE;
                                if (i7 != 2) {
                                    enumC23967aa = EnumC23967aa.UNKNOWN;
                                    enumC23967aa2 = enumC23967aa;
                                    i4 = cursor.getInt(cursor.getColumnIndexOrThrow(this.f164011s));
                                    enumC24234k10 = EnumC24234k9.NATIVE;
                                    if (i4 == 0) {
                                        enumC24234k9 = enumC24234k10;
                                    } else {
                                        enumC24234k10 = EnumC24234k9.JS;
                                        if (i4 == 1) {
                                            enumC24234k9 = enumC24234k10;
                                        } else {
                                            enumC24234k9 = null;
                                        }
                                    }
                                    boolean z2 = cursor.getInt(cursor.getColumnIndexOrThrow(this.f164012t)) == 1;
                                    Boolean boolValueOf = Boolean.valueOf(z2);
                                    i3 = cursor.getInt(cursor.getColumnIndexOrThrow(this.f164013u));
                                    Integer numValueOf3 = Integer.valueOf(i3);
                                    columnIndex = cursor.getColumnIndex(this.f164014v);
                                    if (columnIndex < 0) {
                                        blob = null;
                                    } else {
                                        blob = cursor.getBlob(columnIndex);
                                    }
                                    return new C24098f7(lValueOf, enumC23928Yj, lValueOf2, enumC23871WaM144697a, lValueOf3, lValueOf4, new C24071e7(numValueOf, string, string2, lValueOf5, null, string3, string4, lValueOf6, numValueOf2, null, null, enumC23438E8, string5, enumC23967aa2, enumC24234k9, boolValueOf, numValueOf3, blob));
                                }
                                return null;
                            }
                            enumC23967aa2 = enumC23967aa3;
                        } catch (Throwable unused) {
                            enumC23967aa = EnumC23967aa.UNKNOWN;
                        }
                        if (cursor.getInt(cursor.getColumnIndexOrThrow(this.f164012t)) == 1) {
                        }
                    } catch (Throwable unused2) {
                    }
                    i3 = cursor.getInt(cursor.getColumnIndexOrThrow(this.f164013u));
                } catch (Throwable unused3) {
                    i3 = -1;
                }
                i4 = cursor.getInt(cursor.getColumnIndexOrThrow(this.f164011s));
                enumC24234k10 = EnumC24234k9.NATIVE;
                if (i4 == 0) {
                    enumC24234k9 = enumC24234k10;
                } else {
                    enumC24234k10 = EnumC24234k9.JS;
                    if (i4 == 1) {
                        enumC24234k9 = enumC24234k10;
                    } else {
                        enumC24234k9 = null;
                    }
                }
            } catch (Throwable unused4) {
                enumC24234k9 = EnumC24234k9.NATIVE;
            }
            Boolean boolValueOf2 = Boolean.valueOf(z2);
            Integer numValueOf4 = Integer.valueOf(i3);
            columnIndex = cursor.getColumnIndex(this.f164014v);
            if (columnIndex < 0) {
                blob = null;
            } else {
                blob = cursor.getBlob(columnIndex);
            }
            return new C24098f7(lValueOf, enumC23928Yj, lValueOf2, enumC23871WaM144697a, lValueOf3, lValueOf4, new C24071e7(numValueOf, string, string2, lValueOf5, null, string3, string4, lValueOf6, numValueOf2, null, null, enumC23438E8, string5, enumC23967aa2, enumC24234k9, boolValueOf2, numValueOf4, blob));
        } catch (Throwable unused5) {
            return null;
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.p386db.DatabaseScript
    public final void runScript(@NotNull SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery;
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS events (id INTEGER PRIMARY KEY,session_id INTEGER,session_type INTEGER,number_in_session INTEGER,type INTEGER,global_number INTEGER,time INTEGER,event_description BLOB )");
        Cursor cursor = null;
        try {
            cursorQuery = sQLiteDatabase.query(this.f164015w, null, null, null, null, null, null, String.valueOf(this.f163993a));
            while (cursorQuery.moveToNext()) {
                try {
                    C24098f7 c24098f7M144684a = m144684a(cursorQuery);
                    if (c24098f7M144684a != null && m144683a(c24098f7M144684a)) {
                        try {
                            sQLiteDatabase.insertOrThrow("events", null, this.f164016x.fromModel(c24098f7M144684a));
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable unused2) {
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursorQuery = cursor;
                    }
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + this.f164015w);
                }
            }
        } catch (Throwable unused3) {
        }
        cursorQuery.close();
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + this.f164015w);
    }
}

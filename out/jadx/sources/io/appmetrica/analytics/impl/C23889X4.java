package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.p386db.DatabaseScript;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.X4 */
/* JADX INFO: loaded from: classes7.dex */
public final class C23889X4 extends DatabaseScript {

    /* JADX INFO: renamed from: a */
    public final String f164100a = "sessions";

    /* JADX INFO: renamed from: b */
    public final int f164101b = 200;

    /* JADX INFO: renamed from: c */
    public final String f164102c = "id";

    /* JADX INFO: renamed from: d */
    public final String f164103d = "start_time";

    /* JADX INFO: renamed from: e */
    public final String f164104e = "report_request_parameters";

    /* JADX INFO: renamed from: f */
    public final String f164105f = "server_time_offset";

    /* JADX INFO: renamed from: g */
    public final String f164106g = "type";

    /* JADX INFO: renamed from: h */
    public final String f164107h = "obtained_before_first_sync";

    /* JADX INFO: renamed from: i */
    public final C24492u7 f164108i = new C24492u7(null, 1, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: a */
    public final C24466t7 m144714a(Cursor cursor) {
        try {
            Long lValueOf = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.f164102c)));
            int i3 = cursor.getInt(cursor.getColumnIndexOrThrow(this.f164106g));
            EnumC23928Yj enumC23928Yj = EnumC23928Yj.FOREGROUND;
            boolean z2 = true;
            if (i3 != 0) {
                enumC23928Yj = EnumC23928Yj.BACKGROUND;
                if (i3 != 1) {
                    enumC23928Yj = null;
                }
            }
            String string = cursor.getString(cursor.getColumnIndexOrThrow(this.f164104e));
            Long lValueOf2 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.f164103d)));
            Long lValueOf3 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.f164105f)));
            if (cursor.getInt(cursor.getColumnIndexOrThrow(this.f164107h)) != 1) {
                z2 = false;
            }
            return new C24466t7(lValueOf, enumC23928Yj, string, new C24440s7(lValueOf2, lValueOf3, Boolean.valueOf(z2)));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    @Override // io.appmetrica.analytics.coreapi.internal.p386db.DatabaseScript
    public final void runScript(@NotNull SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery;
        Iterator it;
        Long l2;
        String str;
        Long l3;
        ArrayList arrayList = new ArrayList();
        try {
            cursorQuery = sQLiteDatabase.query(this.f164100a, null, null, null, null, null, null, String.valueOf(this.f164101b));
            while (cursorQuery.moveToNext()) {
                try {
                    C24466t7 c24466t7M144714a = m144714a(cursorQuery);
                    if (c24466t7M144714a != null && (l2 = c24466t7M144714a.f165759a) != null && l2.longValue() >= 0 && c24466t7M144714a.f165760b != null && (str = c24466t7M144714a.f165761c) != null && str.length() != 0 && (l3 = c24466t7M144714a.f165762d.f165672a) != null && l3.longValue() > 0) {
                        arrayList.add(this.f164108i.fromModel(c24466t7M144714a));
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null) {
                    }
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + this.f164100a);
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS sessions (id INTEGER,type INTEGER,report_request_parameters TEXT,session_description BLOB )");
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        try {
                            sQLiteDatabase.insertOrThrow("sessions", null, (ContentValues) it.next());
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
        cursorQuery.close();
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + this.f164100a);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS sessions (id INTEGER,type INTEGER,report_request_parameters TEXT,session_description BLOB )");
        it = arrayList.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.insertOrThrow("sessions", null, (ContentValues) it.next());
        }
    }
}

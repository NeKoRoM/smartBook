package com.yandex.metrica.impl.p356ob;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.C8 */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class C19902C8 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20127L8 f144932a;

    @VisibleForTesting
    C19902C8(@NonNull InterfaceC20127L8 interfaceC20127L8, @NonNull String str) {
        this.f144932a = interfaceC20127L8;
    }

    public C19902C8(C21098w8 c21098w8, @NonNull String str) {
        this(new C20177N8(c21098w8), str);
    }

    /* JADX INFO: renamed from: a */
    public void m130132a() {
        SQLiteDatabase sQLiteDatabaseMo130687a;
        try {
            sQLiteDatabaseMo130687a = this.f144932a.mo130687a();
            if (sQLiteDatabaseMo130687a != null) {
                try {
                    sQLiteDatabaseMo130687a.execSQL("DROP TABLE IF EXISTS permissions");
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            sQLiteDatabaseMo130687a = null;
        }
        this.f144932a.mo130688a(sQLiteDatabaseMo130687a);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public List<C20726ie> m130133b() {
        SQLiteDatabase sQLiteDatabaseMo130687a;
        Cursor cursorQuery;
        try {
            sQLiteDatabaseMo130687a = this.f144932a.mo130687a();
            if (sQLiteDatabaseMo130687a != null) {
                try {
                    cursorQuery = sQLiteDatabaseMo130687a.query("permissions", null, null, null, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                ArrayList arrayList = new ArrayList();
                                do {
                                    arrayList.add(new C20726ie(cursorQuery.getString(cursorQuery.getColumnIndex("name")), cursorQuery.getLong(cursorQuery.getColumnIndex("granted")) == 1));
                                } while (cursorQuery.moveToNext());
                                this.f144932a.mo130688a(sQLiteDatabaseMo130687a);
                                C20345U2.m131413a(cursorQuery);
                                return arrayList;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable unused2) {
                    cursorQuery = null;
                }
            } else {
                cursorQuery = null;
            }
        } catch (Throwable unused3) {
            sQLiteDatabaseMo130687a = null;
            cursorQuery = null;
        }
        this.f144932a.mo130688a(sQLiteDatabaseMo130687a);
        C20345U2.m131413a(cursorQuery);
        return null;
    }
}

package com.yandex.metrica.impl.p356ob;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G8 */
/* JADX INFO: loaded from: classes14.dex */
public class C20002G8 implements InterfaceC19977F8 {

    /* JADX INFO: renamed from: a */
    private final HashMap<String, List<String>> f145246a;

    public C20002G8(@NonNull String str, @NonNull HashMap<String, List<String>> map) {
        this.f145246a = map;
    }

    /* JADX INFO: renamed from: a */
    public boolean m130337a(SQLiteDatabase sQLiteDatabase) {
        try {
            boolean zEquals = true;
            for (Map.Entry<String, List<String>> entry : this.f145246a.entrySet()) {
                try {
                    Cursor cursorQuery = sQLiteDatabase.query(entry.getKey(), null, null, null, null, null, null);
                    if (cursorQuery == null) {
                        C20345U2.m131413a(cursorQuery);
                        return false;
                    }
                    entry.getKey();
                    List<String> value = entry.getValue();
                    List listAsList = Arrays.asList(cursorQuery.getColumnNames());
                    Collections.sort(listAsList);
                    zEquals &= value.equals(listAsList);
                    C20345U2.m131413a(cursorQuery);
                } catch (Throwable th) {
                    C20345U2.m131413a((Cursor) null);
                    throw th;
                }
            }
            return zEquals;
        } catch (Throwable unused) {
            return false;
        }
    }
}

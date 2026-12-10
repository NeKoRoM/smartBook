package io.appmetrica.analytics.impl;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.hm */
/* JADX INFO: loaded from: classes14.dex */
public final class C24167hm {

    /* JADX INFO: renamed from: a */
    public final HashMap f164991a;

    public C24167hm(@NonNull String str, @NonNull HashMap<String, List<String>> map) {
        this.f164991a = map;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final HashMap<String, List<String>> m145258a() {
        return this.f164991a;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m145259a(SQLiteDatabase sQLiteDatabase) {
        try {
            boolean zEquals = true;
            for (Map.Entry entry : this.f164991a.entrySet()) {
                try {
                    Cursor cursorQuery = sQLiteDatabase.query((String) entry.getKey(), null, null, null, null, null, null);
                    if (cursorQuery == null) {
                        AbstractC24168hn.m145262a(cursorQuery);
                        return false;
                    }
                    List list = (List) entry.getValue();
                    List listAsList = Arrays.asList(cursorQuery.getColumnNames());
                    Collections.sort(listAsList);
                    zEquals &= list.equals(listAsList);
                    AbstractC24168hn.m145262a(cursorQuery);
                } catch (Throwable th) {
                    AbstractC24168hn.m145262a((Cursor) null);
                    throw th;
                }
            }
            return zEquals;
        } catch (Throwable unused) {
            return false;
        }
    }
}

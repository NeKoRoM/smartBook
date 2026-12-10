package com.kursx.smartbook.p211db.extension;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u001a%\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00030\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Landroid/database/sqlite/SQLiteDatabase;", "", "query", "", "a", "(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;)Ljava/util/List;", "db_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final List m101525a(SQLiteDatabase sQLiteDatabase, String query) {
        Intrinsics.m151744j(sQLiteDatabase, "<this>");
        Intrinsics.m151744j(query, "query");
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery(query, null);
        try {
            ArrayList arrayList = new ArrayList();
            if (cursorRawQuery.moveToFirst()) {
                do {
                    IntRange intRangeU = RangesKt.m151920u(0, cursorRawQuery.getColumnCount());
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(intRangeU, 10));
                    Iterator<Integer> it = intRangeU.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(cursorRawQuery.getString(((IntIterator) it).mo2657a()));
                    }
                    arrayList.add(arrayList2);
                } while (cursorRawQuery.moveToNext());
            }
            CloseableKt.m151481a(cursorRawQuery, null);
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(cursorRawQuery, th);
                throw th2;
            }
        }
    }
}

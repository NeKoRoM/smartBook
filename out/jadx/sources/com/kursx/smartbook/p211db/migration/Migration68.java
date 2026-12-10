package com.kursx.smartbook.p211db.migration;

import android.database.sqlite.SQLiteDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/db/migration/Migration68;", "", "<init>", "()V", "Landroid/database/sqlite/SQLiteDatabase;", "database", "", "a", "(Landroid/database/sqlite/SQLiteDatabase;)V", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Migration68 {

    /* JADX INFO: renamed from: a */
    public static final Migration68 f107920a = new Migration68();

    private Migration68() {
    }

    /* JADX INFO: renamed from: a */
    public final void m101529a(SQLiteDatabase database) {
        Intrinsics.m151744j(database, "database");
        database.execSQL("UPDATE book SET config = '{\"chapters\":[{\"chapterName\":\"Single Chapter\"}]}' WHERE config IS NULL");
    }
}

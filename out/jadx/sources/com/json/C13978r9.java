package com.json;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.r9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, m150671d2 = {"Lcom/ironsource/r9;", "", "", "write", "Landroid/database/sqlite/SQLiteOpenHelper;", "sqliteOpenHelper", "Landroid/database/sqlite/SQLiteDatabase;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13978r9 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Object f102835b = new Object();

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ SQLiteDatabase m97701a(C13978r9 c13978r9, boolean z2, SQLiteOpenHelper sQLiteOpenHelper, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        return c13978r9.m97703a(z2, sQLiteOpenHelper);
    }

    @JvmOverloads
    @Nullable
    /* JADX INFO: renamed from: a */
    public final SQLiteDatabase m97702a(@NotNull SQLiteOpenHelper sqliteOpenHelper) {
        Intrinsics.m151744j(sqliteOpenHelper, "sqliteOpenHelper");
        return m97701a(this, false, sqliteOpenHelper, 1, null);
    }

    @JvmOverloads
    @Nullable
    /* JADX INFO: renamed from: a */
    public final SQLiteDatabase m97703a(boolean write, @NotNull SQLiteOpenHelper sqliteOpenHelper) {
        SQLiteDatabase writableDatabase;
        Intrinsics.m151744j(sqliteOpenHelper, "sqliteOpenHelper");
        synchronized (f102835b) {
            try {
                writableDatabase = write ? sqliteOpenHelper.getWritableDatabase() : sqliteOpenHelper.getReadableDatabase();
            } catch (Throwable th) {
                throw th;
            }
        }
        return writableDatabase;
    }
}

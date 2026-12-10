package com.google.android.exoplayer2.database;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class DefaultDatabaseProvider implements DatabaseProvider {

    /* JADX INFO: renamed from: b */
    private final SQLiteOpenHelper f75004b;

    @Override // com.google.android.exoplayer2.database.DatabaseProvider
    public SQLiteDatabase getReadableDatabase() {
        return this.f75004b.getReadableDatabase();
    }

    @Override // com.google.android.exoplayer2.database.DatabaseProvider
    public SQLiteDatabase getWritableDatabase() {
        return this.f75004b.getWritableDatabase();
    }
}

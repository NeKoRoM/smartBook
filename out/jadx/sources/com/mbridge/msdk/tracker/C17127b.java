package com.mbridge.msdk.tracker;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.b */
/* JADX INFO: loaded from: classes5.dex */
final class C17127b extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    private final String f125475a;

    public C17127b(Context context, String str, String str2) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        this.f125475a = str2;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (C17195y.m114871a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.execSQL(String.format(C17134i.f125498a, this.f125475a));
        } catch (Exception e3) {
            if (C17126a.f125474a) {
                Log.e("TrackManager", "create table error", e3);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        if (C17195y.m114871a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.execSQL(String.format(C17134i.f125499b, this.f125475a));
            sQLiteDatabase.execSQL(String.format(C17134i.f125498a, this.f125475a));
        } catch (Exception e3) {
            if (C17126a.f125474a) {
                Log.e("TrackManager", "downgrade table error", e3);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        if (C17195y.m114871a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.execSQL(String.format(C17134i.f125499b, this.f125475a));
            sQLiteDatabase.execSQL(String.format(C17134i.f125498a, this.f125475a));
        } catch (Exception e3) {
            if (C17126a.f125474a) {
                Log.e("TrackManager", "upgrade table error", e3);
            }
        }
    }
}

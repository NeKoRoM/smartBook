package com.mbridge.msdk.p244e;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: renamed from: com.mbridge.msdk.e.d */
/* JADX INFO: loaded from: classes9.dex */
public final class C16301d {
    /* JADX INFO: renamed from: a */
    public static boolean m111876a(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            return sQLiteDatabase.isOpen() && !sQLiteDatabase.isReadOnly();
        } catch (Exception unused) {
            return false;
        }
    }
}

package com.mbridge.msdk.foundation.p252db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C16489af;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.db.f */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC16328f {

    /* JADX INFO: renamed from: a */
    private a f122862a;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.db.f$a */
    private class a extends SQLiteOpenHelper {
        public a(Context context, String str, int i3) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, i3);
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a("DatabaseOpenHelper", "数据库： name :" + str + "  " + i3);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a("DatabaseOpenHelper", "数据库创建了");
            }
            AbstractC16328f.this.mo112183a(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
            AbstractC16328f.this.mo112184a(sQLiteDatabase, i3, i4);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a("DatabaseOpenHelper", "数据库升级了");
            }
            AbstractC16328f.this.mo112186b(sQLiteDatabase, i3, i4);
        }
    }

    public AbstractC16328f(Context context) {
        this.f122862a = new a(context, mo112182a(), mo112185b());
    }

    /* JADX INFO: renamed from: a */
    protected abstract String mo112182a();

    /* JADX INFO: renamed from: a */
    protected abstract void mo112183a(SQLiteDatabase sQLiteDatabase);

    /* JADX INFO: renamed from: a */
    protected abstract void mo112184a(SQLiteDatabase sQLiteDatabase, int i3, int i4);

    /* JADX INFO: renamed from: b */
    protected abstract int mo112185b();

    /* JADX INFO: renamed from: b */
    protected abstract void mo112186b(SQLiteDatabase sQLiteDatabase, int i3, int i4);

    /* JADX INFO: renamed from: c */
    public final SQLiteDatabase m112187c() {
        return this.f122862a.getReadableDatabase();
    }

    /* JADX INFO: renamed from: d */
    public final synchronized SQLiteDatabase m112188d() {
        SQLiteDatabase writableDatabase;
        try {
            writableDatabase = this.f122862a.getWritableDatabase();
        } catch (Exception unused) {
            writableDatabase = null;
        }
        return writableDatabase;
    }
}

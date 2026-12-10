package com.yandex.metrica.impl.p356ob;

import android.database.sqlite.SQLiteDatabase;
import java.sql.SQLException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o9 */
/* JADX INFO: loaded from: classes8.dex */
public class C20883o9 extends AbstractC20227P8 {
    @Override // com.yandex.metrica.impl.p356ob.AbstractC20227P8
    /* JADX INFO: renamed from: a */
    public void mo130028a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS preferences (key TEXT PRIMARY KEY,value TEXT,type INTEGER)");
        sQLiteDatabase.execSQL("ALTER TABLE reports ADD COLUMN wifi_access_point TEXT ");
    }
}

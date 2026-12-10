package com.yandex.metrica.impl.p356ob;

import android.database.sqlite.SQLiteDatabase;
import java.sql.SQLException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.v9 */
/* JADX INFO: loaded from: classes13.dex */
public class C21072v9 extends AbstractC20227P8 {
    @Override // com.yandex.metrica.impl.p356ob.AbstractC20227P8
    /* JADX INFO: renamed from: a */
    public void mo130028a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE sessions ADD COLUMN report_request_parameters TEXT DEFAULT ''");
    }
}

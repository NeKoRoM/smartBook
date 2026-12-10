package com.yandex.metrica.impl.p356ob;

import android.database.sqlite.SQLiteDatabase;
import java.sql.SQLException;
import org.json.JSONException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h9 */
/* JADX INFO: loaded from: classes11.dex */
public class C20694h9 extends AbstractC20227P8 {
    @Override // com.yandex.metrica.impl.p356ob.AbstractC20227P8
    /* JADX INFO: renamed from: a */
    public void mo130028a(SQLiteDatabase sQLiteDatabase) throws SQLException, JSONException {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS binary_data (data_key TEXT PRIMARY KEY,value BLOB)");
    }
}

package com.yandex.metrica.impl.p356ob;

import android.database.sqlite.SQLiteDatabase;
import java.sql.SQLException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Z8 */
/* JADX INFO: loaded from: classes.dex */
public class C20476Z8 extends AbstractC20227P8 {
    @Override // com.yandex.metrica.impl.p356ob.AbstractC20227P8
    /* JADX INFO: renamed from: a */
    public void mo130028a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS device_id_info");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS api_level_info");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS preferences");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS startup");
        sQLiteDatabase.execSQL(C20202O8.a.b.f145811b);
        sQLiteDatabase.execSQL(C20202O8.a.InterfaceC28381a.f145809b);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS permissions");
    }
}

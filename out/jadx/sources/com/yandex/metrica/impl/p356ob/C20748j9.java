package com.yandex.metrica.impl.p356ob;

import android.database.sqlite.SQLiteDatabase;
import java.sql.SQLException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j9 */
/* JADX INFO: loaded from: classes14.dex */
public class C20748j9 extends AbstractC20227P8 {
    @Override // com.yandex.metrica.impl.p356ob.AbstractC20227P8
    /* JADX INFO: renamed from: a */
    public void mo130028a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE reports ADD COLUMN environment TEXT ");
        sQLiteDatabase.execSQL("ALTER TABLE reports ADD COLUMN user_info TEXT ");
        StringBuilder sb = new StringBuilder();
        sb.append("ALTER TABLE ");
        sb.append("reports");
        sb.append(" ADD COLUMN ");
        sb.append("session_type");
        sb.append(" INTEGER DEFAULT ");
        EnumC21177z6 enumC21177z6 = EnumC21177z6.FOREGROUND;
        sb.append(enumC21177z6.m133524a());
        sQLiteDatabase.execSQL(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UPDATE ");
        sb2.append("reports");
        sb2.append(" SET ");
        sb2.append("session_type");
        sb2.append(" = ");
        EnumC21177z6 enumC21177z7 = EnumC21177z6.BACKGROUND;
        sb2.append(enumC21177z7.m133524a());
        sb2.append(" WHERE ");
        sb2.append("session_id");
        sb2.append(" = ");
        sb2.append(-2L);
        sQLiteDatabase.execSQL(sb2.toString());
        sQLiteDatabase.execSQL("ALTER TABLE sessions ADD COLUMN server_time_offset INTEGER ");
        sQLiteDatabase.execSQL("ALTER TABLE sessions ADD COLUMN type INTEGER DEFAULT " + enumC21177z6.m133524a());
        sQLiteDatabase.execSQL("UPDATE sessions SET type = " + enumC21177z7.m133524a() + " WHERE id = -2");
    }
}

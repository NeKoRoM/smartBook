package io.appmetrica.analytics.impl;

import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.p386db.DatabaseScript;
import java.sql.SQLException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.R6 */
/* JADX INFO: loaded from: classes13.dex */
public final class C23747R6 extends DatabaseScript {
    @Override // io.appmetrica.analytics.coreapi.internal.p386db.DatabaseScript
    public final void runScript(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS binary_data");
    }
}

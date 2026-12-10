package com.kursx.smartbook.p211db.migration;

import android.database.sqlite.SQLiteDatabase;
import com.kursx.smartbook.p211db.extension.ExtensionsKt;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/db/migration/Migration90;", "", "<init>", "()V", "Landroid/database/sqlite/SQLiteDatabase;", "database", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", "a", "(Landroid/database/sqlite/SQLiteDatabase;Lcom/kursx/smartbook/prefs/Preferences;)V", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Migration90 {

    /* JADX INFO: renamed from: a */
    public static final Migration90 f107924a = new Migration90();

    private Migration90() {
    }

    /* JADX INFO: renamed from: a */
    public final void m101534a(SQLiteDatabase database, Preferences prefs) {
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(prefs, "prefs");
        if (Integer.parseInt((String) CollectionsKt.m151148u0((List) CollectionsKt.m151148u0(ExtensionsKt.m101525a(database, "SELECT count(*) FROM book WHERE filename LIKE '%.fb2' OR filename LIKE '%.epub' OR filename LIKE '%.txt'")))) > 0) {
            prefs.m104963z(KeyValue.INSTANCE.m104924x(), true);
        }
    }
}

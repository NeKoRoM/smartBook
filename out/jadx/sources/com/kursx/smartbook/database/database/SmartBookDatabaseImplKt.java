package com.kursx.smartbook.database.database;

import app.cash.sqldelight.p011db.SqlDriver;
import app.cash.sqldelight.p011db.SqlSchema;
import com.kursx.smartbook.database.SmartBookDatabase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"*\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006*\b\u0012\u0004\u0012\u00020\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m150671d2 = {"Lkotlin/reflect/KClass;", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/reflect/KClass;Lapp/cash/sqldelight/db/SqlDriver;)Lcom/kursx/smartbook/database/SmartBookDatabase;", "Lapp/cash/sqldelight/db/SqlSchema;", "Lapp/cash/sqldelight/db/QueryResult$AsyncValue;", "", "a", "(Lkotlin/reflect/KClass;)Lapp/cash/sqldelight/db/SqlSchema;", "schema", "database_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SmartBookDatabaseImplKt {
    /* JADX INFO: renamed from: a */
    public static final SqlSchema m101230a(KClass kClass) {
        Intrinsics.m151744j(kClass, "<this>");
        return SmartBookDatabaseImpl.Schema.f107441a;
    }

    /* JADX INFO: renamed from: b */
    public static final SmartBookDatabase m101231b(KClass kClass, SqlDriver driver) {
        Intrinsics.m151744j(kClass, "<this>");
        Intrinsics.m151744j(driver, "driver");
        return new SmartBookDatabaseImpl(driver);
    }
}

package com.kursx.smartbook.database;

import app.cash.sqldelight.async.coroutines.SynchronousKt;
import app.cash.sqldelight.driver.android.AndroidSqliteDriver;
import app.cash.sqldelight.p011db.SqlDriver;
import app.cash.sqldelight.p011db.SqlSchema;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.koin.android.ext.koin.ModuleExtKt;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lorg/koin/core/scope/Scope;", "Lapp/cash/sqldelight/db/SqlSchema;", "Lapp/cash/sqldelight/db/QueryResult$AsyncValue;", "", "schema", "Lapp/cash/sqldelight/db/SqlDriver;", "a", "(Lorg/koin/core/scope/Scope;Lapp/cash/sqldelight/db/SqlSchema;)Lapp/cash/sqldelight/db/SqlDriver;", "database_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Database_androidKt {
    /* JADX INFO: renamed from: a */
    public static final SqlDriver m101122a(Scope scope, SqlSchema schema) {
        Intrinsics.m151744j(scope, "<this>");
        Intrinsics.m151744j(schema, "schema");
        return new AndroidSqliteDriver(SynchronousKt.m42617a(schema), ModuleExtKt.m164809a(scope), "smart_book.room.db", null, null, 0, false, null, 248, null);
    }
}

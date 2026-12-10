package com.kursx.smartbook.p214di.module;

import android.content.Context;
import app.cash.sqldelight.p011db.SqlDriver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideSqlDriverFactory implements Factory<SqlDriver> {

    /* JADX INFO: renamed from: a */
    private final Provider f108418a;

    /* JADX INFO: renamed from: b */
    public static SqlDriver m101976b(Context context) {
        return (SqlDriver) Preconditions.m143820e(DBModule.f108387a.m101930v(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SqlDriver get() {
        return m101976b((Context) this.f108418a.get());
    }
}

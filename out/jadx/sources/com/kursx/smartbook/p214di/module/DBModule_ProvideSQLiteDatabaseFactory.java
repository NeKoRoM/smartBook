package com.kursx.smartbook.p214di.module;

import android.database.sqlite.SQLiteDatabase;
import com.kursx.smartbook.p211db.DBHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideSQLiteDatabaseFactory implements Factory<SQLiteDatabase> {

    /* JADX INFO: renamed from: a */
    private final Provider f108417a;

    /* JADX INFO: renamed from: b */
    public static SQLiteDatabase m101974b(DBHelper dBHelper) {
        return (SQLiteDatabase) Preconditions.m143820e(DBModule.f108387a.m101929u(dBHelper));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SQLiteDatabase get() {
        return m101974b((DBHelper) this.f108417a.get());
    }
}

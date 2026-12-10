package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.p211db.DBHelper;
import com.kursx.smartbook.p211db.DatabaseHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideHelperFactory implements Factory<DatabaseHelper> {

    /* JADX INFO: renamed from: a */
    private final Provider f108401a;

    /* JADX INFO: renamed from: b */
    public static DatabaseHelper m101948b(DBHelper dBHelper) {
        return (DatabaseHelper) Preconditions.m143820e(DBModule.f108387a.m101916h(dBHelper));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DatabaseHelper get() {
        return m101948b((DBHelper) this.f108401a.get());
    }
}

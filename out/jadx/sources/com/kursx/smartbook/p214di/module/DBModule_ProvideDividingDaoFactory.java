package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.database.dao.DividingDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes13.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideDividingDaoFactory implements Factory<DividingDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f108392a;

    /* JADX INFO: renamed from: b */
    public static DividingDao m101940b(Context context) {
        return (DividingDao) Preconditions.m143820e(DBModule.f108387a.m101912d(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DividingDao get() {
        return m101940b((Context) this.f108392a.get());
    }
}

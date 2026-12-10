package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.database.dao.OfflineTranslationDao;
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
public final class DBModule_ProvideOfflineTranslationDaoFactory implements Factory<OfflineTranslationDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f108407a;

    /* JADX INFO: renamed from: b */
    public static OfflineTranslationDao m101960b(Context context) {
        return (OfflineTranslationDao) Preconditions.m143820e(DBModule.f108387a.m101922n(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public OfflineTranslationDao get() {
        return m101960b((Context) this.f108407a.get());
    }
}

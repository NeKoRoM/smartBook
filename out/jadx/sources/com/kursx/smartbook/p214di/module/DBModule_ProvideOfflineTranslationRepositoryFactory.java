package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideOfflineTranslationRepositoryFactory implements Factory<OfflineTranslationRepository> {

    /* JADX INFO: renamed from: a */
    private final Provider f108408a;

    /* JADX INFO: renamed from: b */
    public static OfflineTranslationRepository m101962b(Context context) {
        return (OfflineTranslationRepository) Preconditions.m143820e(DBModule.f108387a.m101923o(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public OfflineTranslationRepository get() {
        return m101962b((Context) this.f108408a.get());
    }
}

package com.kursx.smartbook.translation.usecase;

import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class OfflineTranslationResponseUseCaseImpl_Factory implements Factory<OfflineTranslationResponseUseCaseImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f120959a;

    /* JADX INFO: renamed from: b */
    private final Provider f120960b;

    /* JADX INFO: renamed from: b */
    public static OfflineTranslationResponseUseCaseImpl m110798b(OfflineTranslationRepository offlineTranslationRepository, TextTranslationRepository textTranslationRepository) {
        return new OfflineTranslationResponseUseCaseImpl(offlineTranslationRepository, textTranslationRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public OfflineTranslationResponseUseCaseImpl get() {
        return m110798b((OfflineTranslationRepository) this.f120959a.get(), (TextTranslationRepository) this.f120960b.get());
    }
}

package com.kursx.smartbook.server.usecase;

import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AiInitialFormUseCase_Factory implements Factory<AiInitialFormUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f115116a;

    /* JADX INFO: renamed from: b */
    private final Provider f115117b;

    /* JADX INFO: renamed from: b */
    public static AiInitialFormUseCase m106559b(TranslatorApiProvider translatorApiProvider, AnalyticsImpl analyticsImpl) {
        return new AiInitialFormUseCase(translatorApiProvider, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AiInitialFormUseCase get() {
        return m106559b((TranslatorApiProvider) this.f115116a.get(), (AnalyticsImpl) this.f115117b.get());
    }
}

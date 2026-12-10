package com.kursx.smartbook.server.usecase;

import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AiEtymologyUseCase_Factory implements Factory<AiEtymologyUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f115082a;

    /* JADX INFO: renamed from: b */
    private final Provider f115083b;

    /* JADX INFO: renamed from: b */
    public static AiEtymologyUseCase m106547b(TranslatorApiProvider translatorApiProvider, AnalyticsImpl analyticsImpl) {
        return new AiEtymologyUseCase(translatorApiProvider, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AiEtymologyUseCase get() {
        return m106547b((TranslatorApiProvider) this.f115082a.get(), (AnalyticsImpl) this.f115083b.get());
    }
}

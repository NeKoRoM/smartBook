package com.kursx.smartbook.server.usecase;

import com.kursx.smartbook.prefs.Preferences;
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
public final class AiExamplesUseCase_Factory implements Factory<AiExamplesUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f115090a;

    /* JADX INFO: renamed from: b */
    private final Provider f115091b;

    /* JADX INFO: renamed from: c */
    private final Provider f115092c;

    /* JADX INFO: renamed from: b */
    public static AiExamplesUseCase m106550b(TranslatorApiProvider translatorApiProvider, Preferences preferences, AnalyticsImpl analyticsImpl) {
        return new AiExamplesUseCase(translatorApiProvider, preferences, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AiExamplesUseCase get() {
        return m106550b((TranslatorApiProvider) this.f115090a.get(), (Preferences) this.f115091b.get(), (AnalyticsImpl) this.f115092c.get());
    }
}

package com.kursx.smartbook.server.usecase;

import com.kursx.smartbook.prefs.Preferences;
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
public final class AiTranscriptionUseCase_Factory implements Factory<AiTranscriptionUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f115133a;

    /* JADX INFO: renamed from: b */
    private final Provider f115134b;

    /* JADX INFO: renamed from: c */
    private final Provider f115135c;

    /* JADX INFO: renamed from: b */
    public static AiTranscriptionUseCase m106565b(TranslatorApiProvider translatorApiProvider, Preferences preferences, AnalyticsImpl analyticsImpl) {
        return new AiTranscriptionUseCase(translatorApiProvider, preferences, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AiTranscriptionUseCase get() {
        return m106565b((TranslatorApiProvider) this.f115133a.get(), (Preferences) this.f115134b.get(), (AnalyticsImpl) this.f115135c.get());
    }
}

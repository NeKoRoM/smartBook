package com.kursx.smartbook.server.usecase;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AiDefinitionsUseCase_Factory implements Factory<AiDefinitionsUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f115074a;

    /* JADX INFO: renamed from: b */
    private final Provider f115075b;

    /* JADX INFO: renamed from: c */
    private final Provider f115076c;

    /* JADX INFO: renamed from: b */
    public static AiDefinitionsUseCase m106544b(TranslatorApiProvider translatorApiProvider, Preferences preferences, AnalyticsImpl analyticsImpl) {
        return new AiDefinitionsUseCase(translatorApiProvider, preferences, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AiDefinitionsUseCase get() {
        return m106544b((TranslatorApiProvider) this.f115074a.get(), (Preferences) this.f115075b.get(), (AnalyticsImpl) this.f115076c.get());
    }
}

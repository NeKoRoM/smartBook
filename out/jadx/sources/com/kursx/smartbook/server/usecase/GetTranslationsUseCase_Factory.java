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
public final class GetTranslationsUseCase_Factory implements Factory<GetTranslationsUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f115166a;

    /* JADX INFO: renamed from: b */
    private final Provider f115167b;

    /* JADX INFO: renamed from: c */
    private final Provider f115168c;

    /* JADX INFO: renamed from: b */
    public static GetTranslationsUseCase m106576b(TranslatorApiProvider translatorApiProvider, Preferences preferences, AnalyticsImpl analyticsImpl) {
        return new GetTranslationsUseCase(translatorApiProvider, preferences, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public GetTranslationsUseCase get() {
        return m106576b((TranslatorApiProvider) this.f115166a.get(), (Preferences) this.f115167b.get(), (AnalyticsImpl) this.f115168c.get());
    }
}

package com.kursx.smartbook.server.usecase;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AiExplanationUseCase_Factory implements Factory<AiExplanationUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f115099a;

    /* JADX INFO: renamed from: b */
    private final Provider f115100b;

    /* JADX INFO: renamed from: c */
    private final Provider f115101c;

    /* JADX INFO: renamed from: b */
    public static AiExplanationUseCase m106553b(TranslatorApiProvider translatorApiProvider, Preferences preferences, AnalyticsImpl analyticsImpl) {
        return new AiExplanationUseCase(translatorApiProvider, preferences, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AiExplanationUseCase get() {
        return m106553b((TranslatorApiProvider) this.f115099a.get(), (Preferences) this.f115100b.get(), (AnalyticsImpl) this.f115101c.get());
    }
}

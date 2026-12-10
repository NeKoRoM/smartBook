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
public final class AiSynonymsUseCase_Factory implements Factory<AiSynonymsUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f115124a;

    /* JADX INFO: renamed from: b */
    private final Provider f115125b;

    /* JADX INFO: renamed from: c */
    private final Provider f115126c;

    /* JADX INFO: renamed from: b */
    public static AiSynonymsUseCase m106562b(TranslatorApiProvider translatorApiProvider, Preferences preferences, AnalyticsImpl analyticsImpl) {
        return new AiSynonymsUseCase(translatorApiProvider, preferences, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AiSynonymsUseCase get() {
        return m106562b((TranslatorApiProvider) this.f115124a.get(), (Preferences) this.f115125b.get(), (AnalyticsImpl) this.f115126c.get());
    }
}

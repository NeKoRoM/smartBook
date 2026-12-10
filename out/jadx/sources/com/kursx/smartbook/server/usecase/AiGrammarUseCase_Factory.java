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
public final class AiGrammarUseCase_Factory implements Factory<AiGrammarUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f115108a;

    /* JADX INFO: renamed from: b */
    private final Provider f115109b;

    /* JADX INFO: renamed from: c */
    private final Provider f115110c;

    /* JADX INFO: renamed from: b */
    public static AiGrammarUseCase m106556b(TranslatorApiProvider translatorApiProvider, Preferences preferences, AnalyticsImpl analyticsImpl) {
        return new AiGrammarUseCase(translatorApiProvider, preferences, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AiGrammarUseCase get() {
        return m106556b((TranslatorApiProvider) this.f115108a.get(), (Preferences) this.f115109b.get(), (AnalyticsImpl) this.f115110c.get());
    }
}

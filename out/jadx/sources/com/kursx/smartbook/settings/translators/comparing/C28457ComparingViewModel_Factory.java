package com.kursx.smartbook.settings.translators.comparing;

import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.server.usecase.GetTranslationsUseCase;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.settings.translators.comparing.ComparingViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28457ComparingViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f116760a;

    /* JADX INFO: renamed from: b */
    private final Provider f116761b;

    /* JADX INFO: renamed from: c */
    private final Provider f116762c;

    /* JADX INFO: renamed from: d */
    private final Provider f116763d;

    /* JADX INFO: renamed from: e */
    private final Provider f116764e;

    /* JADX INFO: renamed from: f */
    private final Provider f116765f;

    /* JADX INFO: renamed from: g */
    private final Provider f116766g;

    /* JADX INFO: renamed from: h */
    private final Provider f116767h;

    /* JADX INFO: renamed from: i */
    private final Provider f116768i;

    /* JADX INFO: renamed from: j */
    private final Provider f116769j;

    /* JADX INFO: renamed from: b */
    public static ComparingViewModel m107863b(StringResource stringResource, TranslatorApiProvider translatorApiProvider, PreferredLanguage preferredLanguage, StringResource stringResource2, NetworkManager networkManager, FirebaseRemoteConfig firebaseRemoteConfig, Preferences preferences, GetTranslationsUseCase getTranslationsUseCase, AnalyticsImpl analyticsImpl, EncrDataImpl encrDataImpl) {
        return new ComparingViewModel(stringResource, translatorApiProvider, preferredLanguage, stringResource2, networkManager, firebaseRemoteConfig, preferences, getTranslationsUseCase, analyticsImpl, encrDataImpl);
    }

    /* JADX INFO: renamed from: a */
    public ComparingViewModel m107864a() {
        return m107863b((StringResource) this.f116760a.get(), (TranslatorApiProvider) this.f116761b.get(), (PreferredLanguage) this.f116762c.get(), (StringResource) this.f116763d.get(), (NetworkManager) this.f116764e.get(), (FirebaseRemoteConfig) this.f116765f.get(), (Preferences) this.f116766g.get(), (GetTranslationsUseCase) this.f116767h.get(), (AnalyticsImpl) this.f116768i.get(), (EncrDataImpl) this.f116769j.get());
    }
}

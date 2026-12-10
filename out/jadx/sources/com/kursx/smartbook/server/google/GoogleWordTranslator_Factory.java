package com.kursx.smartbook.server.google;

import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class GoogleWordTranslator_Factory implements Factory<GoogleWordTranslator> {

    /* JADX INFO: renamed from: a */
    private final Provider f114835a;

    /* JADX INFO: renamed from: b */
    private final Provider f114836b;

    /* JADX INFO: renamed from: c */
    private final Provider f114837c;

    /* JADX INFO: renamed from: d */
    private final Provider f114838d;

    /* JADX INFO: renamed from: e */
    private final Provider f114839e;

    /* JADX INFO: renamed from: f */
    private final Provider f114840f;

    /* JADX INFO: renamed from: g */
    private final Provider f114841g;

    /* JADX INFO: renamed from: h */
    private final Provider f114842h;

    /* JADX INFO: renamed from: i */
    private final Provider f114843i;

    /* JADX INFO: renamed from: b */
    public static GoogleWordTranslator m106359b(CoroutineScope coroutineScope, TranslatorApiProvider translatorApiProvider, FirebaseRemoteConfig firebaseRemoteConfig, NetworkManager networkManager, GoogleJsonTranslationReceiver googleJsonTranslationReceiver, Server server, OfflineTranslationRepository offlineTranslationRepository, AnalyticsImpl analyticsImpl, EncrDataImpl encrDataImpl) {
        return new GoogleWordTranslator(coroutineScope, translatorApiProvider, firebaseRemoteConfig, networkManager, googleJsonTranslationReceiver, server, offlineTranslationRepository, analyticsImpl, encrDataImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public GoogleWordTranslator get() {
        return m106359b((CoroutineScope) this.f114835a.get(), (TranslatorApiProvider) this.f114836b.get(), (FirebaseRemoteConfig) this.f114837c.get(), (NetworkManager) this.f114838d.get(), (GoogleJsonTranslationReceiver) this.f114839e.get(), (Server) this.f114840f.get(), (OfflineTranslationRepository) this.f114841g.get(), (AnalyticsImpl) this.f114842h.get(), (EncrDataImpl) this.f114843i.get());
    }
}

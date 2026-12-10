package com.kursx.smartbook.reader.provider.translation;

import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.translation.TranslationManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class OnlineTranslationProvider_Factory implements Factory<OnlineTranslationProvider> {

    /* JADX INFO: renamed from: a */
    private final Provider f114049a;

    /* JADX INFO: renamed from: b */
    private final Provider f114050b;

    /* JADX INFO: renamed from: c */
    private final Provider f114051c;

    /* JADX INFO: renamed from: d */
    private final Provider f114052d;

    /* JADX INFO: renamed from: e */
    private final Provider f114053e;

    /* JADX INFO: renamed from: f */
    private final Provider f114054f;

    /* JADX INFO: renamed from: g */
    private final Provider f114055g;

    /* JADX INFO: renamed from: b */
    public static OnlineTranslationProvider m105869b(TranslateInspector translateInspector, Server server, NetworkManager networkManager, FirebaseRemoteConfig firebaseRemoteConfig, RecommendationsRepository recommendationsRepository, TranslationManager translationManager, StringResource stringResource) {
        return new OnlineTranslationProvider(translateInspector, server, networkManager, firebaseRemoteConfig, recommendationsRepository, translationManager, stringResource);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public OnlineTranslationProvider get() {
        return m105869b((TranslateInspector) this.f114049a.get(), (Server) this.f114050b.get(), (NetworkManager) this.f114051c.get(), (FirebaseRemoteConfig) this.f114052d.get(), (RecommendationsRepository) this.f114053e.get(), (TranslationManager) this.f114054f.get(), (StringResource) this.f114055g.get());
    }
}

package com.kursx.smartbook.translation.holder;

import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AiContextTranslationHolderFactory_Factory implements Factory<AiContextTranslationHolderFactory> {

    /* JADX INFO: renamed from: a */
    private final Provider f120476a;

    /* JADX INFO: renamed from: b */
    private final Provider f120477b;

    /* JADX INFO: renamed from: c */
    private final Provider f120478c;

    /* JADX INFO: renamed from: d */
    private final Provider f120479d;

    /* JADX INFO: renamed from: e */
    private final Provider f120480e;

    /* JADX INFO: renamed from: f */
    private final Provider f120481f;

    /* JADX INFO: renamed from: g */
    private final Provider f120482g;

    /* JADX INFO: renamed from: h */
    private final Provider f120483h;

    /* JADX INFO: renamed from: b */
    public static AiContextTranslationHolderFactory m110488b(StringResource stringResource, NetworkManager networkManager, RemoteConfig remoteConfig, UpdatesManager updatesManager, EncrDataImpl encrDataImpl, Router router, Colors colors, Preferences preferences) {
        return new AiContextTranslationHolderFactory(stringResource, networkManager, remoteConfig, updatesManager, encrDataImpl, router, colors, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AiContextTranslationHolderFactory get() {
        return m110488b((StringResource) this.f120476a.get(), (NetworkManager) this.f120477b.get(), (RemoteConfig) this.f120478c.get(), (UpdatesManager) this.f120479d.get(), (EncrDataImpl) this.f120480e.get(), (Router) this.f120481f.get(), (Colors) this.f120482g.get(), (Preferences) this.f120483h.get());
    }
}

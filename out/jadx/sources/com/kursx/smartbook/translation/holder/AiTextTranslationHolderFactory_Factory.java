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

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AiTextTranslationHolderFactory_Factory implements Factory<AiTextTranslationHolderFactory> {

    /* JADX INFO: renamed from: a */
    private final Provider f120510a;

    /* JADX INFO: renamed from: b */
    private final Provider f120511b;

    /* JADX INFO: renamed from: c */
    private final Provider f120512c;

    /* JADX INFO: renamed from: d */
    private final Provider f120513d;

    /* JADX INFO: renamed from: e */
    private final Provider f120514e;

    /* JADX INFO: renamed from: f */
    private final Provider f120515f;

    /* JADX INFO: renamed from: g */
    private final Provider f120516g;

    /* JADX INFO: renamed from: h */
    private final Provider f120517h;

    /* JADX INFO: renamed from: b */
    public static AiTextTranslationHolderFactory m110499b(StringResource stringResource, NetworkManager networkManager, RemoteConfig remoteConfig, UpdatesManager updatesManager, EncrDataImpl encrDataImpl, Router router, Colors colors, Preferences preferences) {
        return new AiTextTranslationHolderFactory(stringResource, networkManager, remoteConfig, updatesManager, encrDataImpl, router, colors, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AiTextTranslationHolderFactory get() {
        return m110499b((StringResource) this.f120510a.get(), (NetworkManager) this.f120511b.get(), (RemoteConfig) this.f120512c.get(), (UpdatesManager) this.f120513d.get(), (EncrDataImpl) this.f120514e.get(), (Router) this.f120515f.get(), (Colors) this.f120516g.get(), (Preferences) this.f120517h.get());
    }
}

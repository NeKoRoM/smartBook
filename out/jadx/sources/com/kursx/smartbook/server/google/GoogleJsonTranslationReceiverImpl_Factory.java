package com.kursx.smartbook.server.google;

import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.NetworkManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class GoogleJsonTranslationReceiverImpl_Factory implements Factory<GoogleJsonTranslationReceiverImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f114778a;

    /* JADX INFO: renamed from: b */
    private final Provider f114779b;

    /* JADX INFO: renamed from: c */
    private final Provider f114780c;

    /* JADX INFO: renamed from: b */
    public static GoogleJsonTranslationReceiverImpl m106309b(GoogleWordApi googleWordApi, NetworkManager networkManager, EncrDataImpl encrDataImpl) {
        return new GoogleJsonTranslationReceiverImpl(googleWordApi, networkManager, encrDataImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public GoogleJsonTranslationReceiverImpl get() {
        return m106309b((GoogleWordApi) this.f114778a.get(), (NetworkManager) this.f114779b.get(), (EncrDataImpl) this.f114780c.get());
    }
}

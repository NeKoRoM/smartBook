package com.kursx.smartbook.server.p220ai;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AiWordTranslatorFactory_Factory implements Factory<AiWordTranslatorFactory> {

    /* JADX INFO: renamed from: a */
    private final Provider f114688a;

    /* JADX INFO: renamed from: b */
    private final Provider f114689b;

    /* JADX INFO: renamed from: c */
    private final Provider f114690c;

    /* JADX INFO: renamed from: d */
    private final Provider f114691d;

    /* JADX INFO: renamed from: e */
    private final Provider f114692e;

    /* JADX INFO: renamed from: b */
    public static AiWordTranslatorFactory m106175b(Server server, NetworkManager networkManager, Preferences preferences, PurchasesChecker purchasesChecker, EncrDataImpl encrDataImpl) {
        return new AiWordTranslatorFactory(server, networkManager, preferences, purchasesChecker, encrDataImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AiWordTranslatorFactory get() {
        return m106175b((Server) this.f114688a.get(), (NetworkManager) this.f114689b.get(), (Preferences) this.f114690c.get(), (PurchasesChecker) this.f114691d.get(), (EncrDataImpl) this.f114692e.get());
    }
}

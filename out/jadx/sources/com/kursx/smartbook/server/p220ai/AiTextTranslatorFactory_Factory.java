package com.kursx.smartbook.server.p220ai;

import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AiTextTranslatorFactory_Factory implements Factory<AiTextTranslatorFactory> {

    /* JADX INFO: renamed from: a */
    private final Provider f114659a;

    /* JADX INFO: renamed from: b */
    private final Provider f114660b;

    /* JADX INFO: renamed from: c */
    private final Provider f114661c;

    /* JADX INFO: renamed from: d */
    private final Provider f114662d;

    /* JADX INFO: renamed from: b */
    public static AiTextTranslatorFactory m106167b(Server server, NetworkManager networkManager, PurchasesChecker purchasesChecker, EncrDataImpl encrDataImpl) {
        return new AiTextTranslatorFactory(server, networkManager, purchasesChecker, encrDataImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AiTextTranslatorFactory get() {
        return m106167b((Server) this.f114659a.get(), (NetworkManager) this.f114660b.get(), (PurchasesChecker) this.f114661c.get(), (EncrDataImpl) this.f114662d.get());
    }
}

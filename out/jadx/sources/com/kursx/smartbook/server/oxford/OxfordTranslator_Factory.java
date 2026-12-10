package com.kursx.smartbook.server.oxford;

import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class OxfordTranslator_Factory implements Factory<OxfordTranslator> {

    /* JADX INFO: renamed from: a */
    private final Provider f114908a;

    /* JADX INFO: renamed from: b */
    private final Provider f114909b;

    /* JADX INFO: renamed from: c */
    private final Provider f114910c;

    /* JADX INFO: renamed from: d */
    private final Provider f114911d;

    /* JADX INFO: renamed from: e */
    private final Provider f114912e;

    /* JADX INFO: renamed from: f */
    private final Provider f114913f;

    /* JADX INFO: renamed from: g */
    private final Provider f114914g;

    /* JADX INFO: renamed from: b */
    public static OxfordTranslator m106425b(CoroutineScope coroutineScope, OfflineTranslationRepository offlineTranslationRepository, Server server, NetworkManager networkManager, PurchasesChecker purchasesChecker, Preferences preferences, EncrDataImpl encrDataImpl) {
        return new OxfordTranslator(coroutineScope, offlineTranslationRepository, server, networkManager, purchasesChecker, preferences, encrDataImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public OxfordTranslator get() {
        return m106425b((CoroutineScope) this.f114908a.get(), (OfflineTranslationRepository) this.f114909b.get(), (Server) this.f114910c.get(), (NetworkManager) this.f114911d.get(), (PurchasesChecker) this.f114912e.get(), (Preferences) this.f114913f.get(), (EncrDataImpl) this.f114914g.get());
    }
}

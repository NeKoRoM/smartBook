package com.kursx.smartbook.server.google;

import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class GoogleTextTranslator_Factory implements Factory<GoogleTextTranslator> {

    /* JADX INFO: renamed from: a */
    private final Provider f114797a;

    /* JADX INFO: renamed from: b */
    private final Provider f114798b;

    /* JADX INFO: renamed from: c */
    private final Provider f114799c;

    /* JADX INFO: renamed from: d */
    private final Provider f114800d;

    /* JADX INFO: renamed from: b */
    public static GoogleTextTranslator m106319b(NetworkManager networkManager, GoogleJsonTranslationReceiver googleJsonTranslationReceiver, PurchasesChecker purchasesChecker, TextTranslationRepository textTranslationRepository) {
        return new GoogleTextTranslator(networkManager, googleJsonTranslationReceiver, purchasesChecker, textTranslationRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public GoogleTextTranslator get() {
        return m106319b((NetworkManager) this.f114797a.get(), (GoogleJsonTranslationReceiver) this.f114798b.get(), (PurchasesChecker) this.f114799c.get(), (TextTranslationRepository) this.f114800d.get());
    }
}

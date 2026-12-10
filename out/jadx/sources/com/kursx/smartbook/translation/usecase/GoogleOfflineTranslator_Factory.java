package com.kursx.smartbook.translation.usecase;

import com.kursx.smartbook.shared.EncrDataImpl;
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
public final class GoogleOfflineTranslator_Factory implements Factory<GoogleOfflineTranslator> {

    /* JADX INFO: renamed from: a */
    private final Provider f120952a;

    /* JADX INFO: renamed from: b */
    private final Provider f120953b;

    /* JADX INFO: renamed from: b */
    public static GoogleOfflineTranslator m110795b(PurchasesChecker purchasesChecker, EncrDataImpl encrDataImpl) {
        return new GoogleOfflineTranslator(purchasesChecker, encrDataImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public GoogleOfflineTranslator get() {
        return m110795b((PurchasesChecker) this.f120952a.get(), (EncrDataImpl) this.f120953b.get());
    }
}

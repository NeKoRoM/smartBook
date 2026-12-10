package com.kursx.smartbook.settings.adapter;

import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.routing.Router;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SettingsAdapter_Factory implements Factory<SettingsAdapter> {

    /* JADX INFO: renamed from: a */
    private final Provider f115651a;

    /* JADX INFO: renamed from: b */
    private final Provider f115652b;

    /* JADX INFO: renamed from: c */
    private final Provider f115653c;

    /* JADX INFO: renamed from: b */
    public static SettingsAdapter m106877b(PurchasesChecker purchasesChecker, Router router, EncrDataImpl encrDataImpl) {
        return new SettingsAdapter(purchasesChecker, router, encrDataImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SettingsAdapter get() {
        return m106877b((PurchasesChecker) this.f115651a.get(), (Router) this.f115652b.get(), (EncrDataImpl) this.f115653c.get());
    }
}

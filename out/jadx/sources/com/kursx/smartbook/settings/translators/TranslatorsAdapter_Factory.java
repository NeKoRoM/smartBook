package com.kursx.smartbook.settings.translators;

import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.PurchasesChecker;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class TranslatorsAdapter_Factory implements Factory<TranslatorsAdapter> {

    /* JADX INFO: renamed from: a */
    private final Provider f116656a;

    /* JADX INFO: renamed from: b */
    private final Provider f116657b;

    /* JADX INFO: renamed from: c */
    private final Provider f116658c;

    /* JADX INFO: renamed from: d */
    private final Provider f116659d;

    /* JADX INFO: renamed from: e */
    private final Provider f116660e;

    /* JADX INFO: renamed from: b */
    public static TranslatorsAdapter m107759b(RemoteConfig remoteConfig, Preferences preferences, PurchasesChecker purchasesChecker, LanguageStorage languageStorage, EncrDataImpl encrDataImpl) {
        return new TranslatorsAdapter(remoteConfig, preferences, purchasesChecker, languageStorage, encrDataImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public TranslatorsAdapter get() {
        return m107759b((RemoteConfig) this.f116656a.get(), (Preferences) this.f116657b.get(), (PurchasesChecker) this.f116658c.get(), (LanguageStorage) this.f116659d.get(), (EncrDataImpl) this.f116660e.get());
    }
}

package com.kursx.smartbook.store;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class RefreshPaymentTokensUseCas_Factory implements Factory<RefreshPaymentTokensUseCas> {

    /* JADX INFO: renamed from: a */
    private final Provider f119089a;

    /* JADX INFO: renamed from: b */
    private final Provider f119090b;

    /* JADX INFO: renamed from: c */
    private final Provider f119091c;

    /* JADX INFO: renamed from: b */
    public static RefreshPaymentTokensUseCas m109368b(Provider provider, Preferences preferences, AnalyticsImpl analyticsImpl) {
        return new RefreshPaymentTokensUseCas(provider, preferences, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RefreshPaymentTokensUseCas get() {
        return m109368b(this.f119089a, (Preferences) this.f119090b.get(), (AnalyticsImpl) this.f119091c.get());
    }
}

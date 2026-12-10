package com.kursx.smartbook.home.raffle;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class RafflesRepository_Factory implements Factory<RafflesRepository> {

    /* JADX INFO: renamed from: a */
    private final Provider f110106a;

    /* JADX INFO: renamed from: b */
    private final Provider f110107b;

    /* JADX INFO: renamed from: c */
    private final Provider f110108c;

    /* JADX INFO: renamed from: b */
    public static RafflesRepository m103347b(Api api, Preferences preferences, AnalyticsImpl analyticsImpl) {
        return new RafflesRepository(api, preferences, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RafflesRepository get() {
        return m103347b((Api) this.f110106a.get(), (Preferences) this.f110107b.get(), (AnalyticsImpl) this.f110108c.get());
    }
}

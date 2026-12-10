package com.kursx.smartbook.store;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.Profile;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SendPaymentsUseCase_Factory implements Factory<SendPaymentsUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f119123a;

    /* JADX INFO: renamed from: b */
    private final Provider f119124b;

    /* JADX INFO: renamed from: c */
    private final Provider f119125c;

    /* JADX INFO: renamed from: d */
    private final Provider f119126d;

    /* JADX INFO: renamed from: b */
    public static SendPaymentsUseCase m109380b(Preferences preferences, Provider provider, Profile profile, AnalyticsImpl analyticsImpl) {
        return new SendPaymentsUseCase(preferences, provider, profile, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SendPaymentsUseCase get() {
        return m109380b((Preferences) this.f119123a.get(), this.f119124b, (Profile) this.f119125c.get(), (AnalyticsImpl) this.f119126d.get());
    }
}

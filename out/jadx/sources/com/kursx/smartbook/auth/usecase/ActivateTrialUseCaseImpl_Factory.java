package com.kursx.smartbook.auth.usecase;

import com.kursx.smartbook.auth.server.AuthApi;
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
public final class ActivateTrialUseCaseImpl_Factory implements Factory<ActivateTrialUseCaseImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f105879a;

    /* JADX INFO: renamed from: b */
    private final Provider f105880b;

    /* JADX INFO: renamed from: b */
    public static ActivateTrialUseCaseImpl m100178b(Profile profile, AuthApi authApi) {
        return new ActivateTrialUseCaseImpl(profile, authApi);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivateTrialUseCaseImpl get() {
        return m100178b((Profile) this.f105879a.get(), (AuthApi) this.f105880b.get());
    }
}

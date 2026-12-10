package com.kursx.smartbook.auth.usecase;

import com.kursx.smartbook.auth.server.AuthApi;
import com.kursx.smartbook.shared.Profile;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class RegistrationUseCaseImpl_Factory implements Factory<RegistrationUseCaseImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f105924a;

    /* JADX INFO: renamed from: b */
    private final Provider f105925b;

    /* JADX INFO: renamed from: b */
    public static RegistrationUseCaseImpl m100193b(AuthApi authApi, Profile profile) {
        return new RegistrationUseCaseImpl(authApi, profile);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RegistrationUseCaseImpl get() {
        return m100193b((AuthApi) this.f105924a.get(), (Profile) this.f105925b.get());
    }
}

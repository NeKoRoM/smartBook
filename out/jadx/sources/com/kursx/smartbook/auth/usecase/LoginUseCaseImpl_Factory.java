package com.kursx.smartbook.auth.usecase;

import com.kursx.smartbook.auth.server.AuthApi;
import com.kursx.smartbook.shared.Profile;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class LoginUseCaseImpl_Factory implements Factory<LoginUseCaseImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f105907a;

    /* JADX INFO: renamed from: b */
    private final Provider f105908b;

    /* JADX INFO: renamed from: b */
    public static LoginUseCaseImpl m100187b(AuthApi authApi, Profile profile) {
        return new LoginUseCaseImpl(authApi, profile);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public LoginUseCaseImpl get() {
        return m100187b((AuthApi) this.f105907a.get(), (Profile) this.f105908b.get());
    }
}

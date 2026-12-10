package com.kursx.smartbook.auth.usecase;

import com.kursx.smartbook.auth.server.AuthApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ResetPasswordUseCaseImpl_Factory implements Factory<ResetPasswordUseCaseImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f105930a;

    /* JADX INFO: renamed from: b */
    public static ResetPasswordUseCaseImpl m100196b(AuthApi authApi) {
        return new ResetPasswordUseCaseImpl(authApi);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ResetPasswordUseCaseImpl get() {
        return m100196b((AuthApi) this.f105930a.get());
    }
}

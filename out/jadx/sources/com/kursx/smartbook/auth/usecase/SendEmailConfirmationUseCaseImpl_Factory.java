package com.kursx.smartbook.auth.usecase;

import com.kursx.smartbook.auth.server.AuthApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SendEmailConfirmationUseCaseImpl_Factory implements Factory<SendEmailConfirmationUseCaseImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f105936a;

    /* JADX INFO: renamed from: b */
    public static SendEmailConfirmationUseCaseImpl m100199b(AuthApi authApi) {
        return new SendEmailConfirmationUseCaseImpl(authApi);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SendEmailConfirmationUseCaseImpl get() {
        return m100199b((AuthApi) this.f105936a.get());
    }
}

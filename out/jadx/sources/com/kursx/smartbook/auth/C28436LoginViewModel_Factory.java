package com.kursx.smartbook.auth;

import com.kursx.smartbook.auth.usecase.GoogleAuthUseCase;
import com.kursx.smartbook.auth.usecase.LoginUseCase;
import com.kursx.smartbook.auth.usecase.ResetPasswordUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.auth.LoginViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28436LoginViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f105777a;

    /* JADX INFO: renamed from: b */
    private final Provider f105778b;

    /* JADX INFO: renamed from: c */
    private final Provider f105779c;

    /* JADX INFO: renamed from: b */
    public static LoginViewModel m100138b(GoogleAuthUseCase googleAuthUseCase, LoginUseCase loginUseCase, ResetPasswordUseCase resetPasswordUseCase) {
        return new LoginViewModel(googleAuthUseCase, loginUseCase, resetPasswordUseCase);
    }

    /* JADX INFO: renamed from: a */
    public LoginViewModel m100139a() {
        return m100138b((GoogleAuthUseCase) this.f105777a.get(), (LoginUseCase) this.f105778b.get(), (ResetPasswordUseCase) this.f105779c.get());
    }
}

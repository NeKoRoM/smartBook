package com.kursx.smartbook.auth;

import com.kursx.smartbook.auth.usecase.RegistrationUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.auth.RegistrationViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28437RegistrationViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f105817a;

    /* JADX INFO: renamed from: b */
    public static RegistrationViewModel m100141b(RegistrationUseCase registrationUseCase) {
        return new RegistrationViewModel(registrationUseCase);
    }

    /* JADX INFO: renamed from: a */
    public RegistrationViewModel m100142a() {
        return m100141b((RegistrationUseCase) this.f105817a.get());
    }
}

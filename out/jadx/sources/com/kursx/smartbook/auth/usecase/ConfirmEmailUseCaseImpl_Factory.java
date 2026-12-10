package com.kursx.smartbook.auth.usecase;

import com.kursx.smartbook.auth.server.AuthApi;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.Profile;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ConfirmEmailUseCaseImpl_Factory implements Factory<ConfirmEmailUseCaseImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f105888a;

    /* JADX INFO: renamed from: b */
    private final Provider f105889b;

    /* JADX INFO: renamed from: c */
    private final Provider f105890c;

    /* JADX INFO: renamed from: b */
    public static ConfirmEmailUseCaseImpl m100181b(AuthApi authApi, Profile profile, Preferences preferences) {
        return new ConfirmEmailUseCaseImpl(authApi, profile, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ConfirmEmailUseCaseImpl get() {
        return m100181b((AuthApi) this.f105888a.get(), (Profile) this.f105889b.get(), (Preferences) this.f105890c.get());
    }
}

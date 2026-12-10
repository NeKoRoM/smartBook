package com.kursx.smartbook.auth.usecase;

import com.kursx.smartbook.auth.server.AuthApi;
import com.kursx.smartbook.prefs.Preferences;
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
public final class GoogleAuthUseCaseImpl_Factory implements Factory<GoogleAuthUseCaseImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f105898a;

    /* JADX INFO: renamed from: b */
    private final Provider f105899b;

    /* JADX INFO: renamed from: c */
    private final Provider f105900c;

    /* JADX INFO: renamed from: b */
    public static GoogleAuthUseCaseImpl m100184b(AuthApi authApi, Profile profile, Preferences preferences) {
        return new GoogleAuthUseCaseImpl(authApi, profile, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public GoogleAuthUseCaseImpl get() {
        return m100184b((AuthApi) this.f105898a.get(), (Profile) this.f105899b.get(), (Preferences) this.f105900c.get());
    }
}

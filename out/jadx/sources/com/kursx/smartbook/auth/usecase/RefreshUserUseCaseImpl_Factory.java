package com.kursx.smartbook.auth.usecase;

import com.kursx.smartbook.shared.Profile;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class RefreshUserUseCaseImpl_Factory implements Factory<RefreshUserUseCaseImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f105916a;

    /* JADX INFO: renamed from: b */
    private final Provider f105917b;

    /* JADX INFO: renamed from: b */
    public static RefreshUserUseCaseImpl m100190b(Provider provider, Profile profile) {
        return new RefreshUserUseCaseImpl(provider, profile);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RefreshUserUseCaseImpl get() {
        return m100190b(this.f105916a, (Profile) this.f105917b.get());
    }
}

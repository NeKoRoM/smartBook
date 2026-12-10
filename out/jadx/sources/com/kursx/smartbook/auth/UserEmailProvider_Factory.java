package com.kursx.smartbook.auth;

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
public final class UserEmailProvider_Factory implements Factory<UserEmailProvider> {

    /* JADX INFO: renamed from: a */
    private final Provider f105830a;

    /* JADX INFO: renamed from: b */
    public static UserEmailProvider m100154b(Profile profile) {
        return new UserEmailProvider(profile);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public UserEmailProvider get() {
        return m100154b((Profile) this.f105830a.get());
    }
}

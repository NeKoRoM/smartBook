package com.kursx.smartbook.server;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.RegionManagerImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class Backends_Factory implements Factory<Backends> {

    /* JADX INFO: renamed from: a */
    private final Provider f114466a;

    /* JADX INFO: renamed from: b */
    private final Provider f114467b;

    /* JADX INFO: renamed from: c */
    private final Provider f114468c;

    /* JADX INFO: renamed from: d */
    private final Provider f114469d;

    /* JADX INFO: renamed from: b */
    public static Backends m106047b(FirebaseRemoteConfig firebaseRemoteConfig, Preferences preferences, RegionManagerImpl regionManagerImpl, Provider provider) {
        return new Backends(firebaseRemoteConfig, preferences, regionManagerImpl, provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Backends get() {
        return m106047b((FirebaseRemoteConfig) this.f114466a.get(), (Preferences) this.f114467b.get(), (RegionManagerImpl) this.f114468c.get(), this.f114469d);
    }
}

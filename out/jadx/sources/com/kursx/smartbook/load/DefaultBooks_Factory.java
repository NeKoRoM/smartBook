package com.kursx.smartbook.load;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DefaultBooks_Factory implements Factory<DefaultBooks> {

    /* JADX INFO: renamed from: a */
    private final Provider f111017a;

    /* JADX INFO: renamed from: b */
    private final Provider f111018b;

    /* JADX INFO: renamed from: b */
    public static DefaultBooks m103951b(FirebaseRemoteConfig firebaseRemoteConfig, Preferences preferences) {
        return new DefaultBooks(firebaseRemoteConfig, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DefaultBooks get() {
        return m103951b((FirebaseRemoteConfig) this.f111017a.get(), (Preferences) this.f111018b.get());
    }
}

package com.kursx.smartbook.shared;

import android.content.Context;
import com.kursx.smartbook.common.InstalledFrom;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class FirebaseRemoteConfig_Factory implements Factory<FirebaseRemoteConfig> {

    /* JADX INFO: renamed from: a */
    private final Provider f117332a;

    /* JADX INFO: renamed from: b */
    private final Provider f117333b;

    /* JADX INFO: renamed from: b */
    public static FirebaseRemoteConfig m108302b(Context context, InstalledFrom installedFrom) {
        return new FirebaseRemoteConfig(context, installedFrom);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public FirebaseRemoteConfig get() {
        return m108302b((Context) this.f117332a.get(), (InstalledFrom) this.f117333b.get());
    }
}

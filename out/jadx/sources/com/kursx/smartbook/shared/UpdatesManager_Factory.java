package com.kursx.smartbook.shared;

import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class UpdatesManager_Factory implements Factory<UpdatesManager> {

    /* JADX INFO: renamed from: a */
    private final Provider f118025a;

    /* JADX INFO: renamed from: b */
    private final Provider f118026b;

    /* JADX INFO: renamed from: c */
    private final Provider f118027c;

    /* JADX INFO: renamed from: d */
    private final Provider f118028d;

    /* JADX INFO: renamed from: e */
    private final Provider f118029e;

    /* JADX INFO: renamed from: b */
    public static UpdatesManager m108572b(FragmentActivity fragmentActivity, AnalyticsImpl analyticsImpl, FirebaseRemoteConfig firebaseRemoteConfig, InstalledFrom installedFrom, Preferences preferences) {
        return new UpdatesManager(fragmentActivity, analyticsImpl, firebaseRemoteConfig, installedFrom, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public UpdatesManager get() {
        return m108572b((FragmentActivity) this.f118025a.get(), (AnalyticsImpl) this.f118026b.get(), (FirebaseRemoteConfig) this.f118027c.get(), (InstalledFrom) this.f118028d.get(), (Preferences) this.f118029e.get());
    }
}

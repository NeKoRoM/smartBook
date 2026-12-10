package com.kursx.smartbook.shared;

import android.content.Context;
import com.kursx.smartbook.onyx.EInkApi;
import com.kursx.smartbook.onyx.OnyxApi;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ABTesting_Factory implements Factory<ABTesting> {

    /* JADX INFO: renamed from: a */
    private final Provider f117206a;

    /* JADX INFO: renamed from: b */
    private final Provider f117207b;

    /* JADX INFO: renamed from: c */
    private final Provider f117208c;

    /* JADX INFO: renamed from: d */
    private final Provider f117209d;

    /* JADX INFO: renamed from: e */
    private final Provider f117210e;

    /* JADX INFO: renamed from: f */
    private final Provider f117211f;

    /* JADX INFO: renamed from: g */
    private final Provider f117212g;

    /* JADX INFO: renamed from: b */
    public static ABTesting m108129b(Context context, Preferences preferences, FirebaseRemoteConfig firebaseRemoteConfig, PurchasesChecker purchasesChecker, EInkApi eInkApi, OnyxApi onyxApi, AnalyticsImpl analyticsImpl) {
        return new ABTesting(context, preferences, firebaseRemoteConfig, purchasesChecker, eInkApi, onyxApi, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ABTesting get() {
        return m108129b((Context) this.f117206a.get(), (Preferences) this.f117207b.get(), (FirebaseRemoteConfig) this.f117208c.get(), (PurchasesChecker) this.f117209d.get(), (EInkApi) this.f117210e.get(), (OnyxApi) this.f117211f.get(), (AnalyticsImpl) this.f117212g.get());
    }
}

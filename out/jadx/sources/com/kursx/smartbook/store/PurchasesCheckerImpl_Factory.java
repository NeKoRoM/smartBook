package com.kursx.smartbook.store;

import android.content.Context;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.RegionManagerImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class PurchasesCheckerImpl_Factory implements Factory<PurchasesCheckerImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f119024a;

    /* JADX INFO: renamed from: b */
    private final Provider f119025b;

    /* JADX INFO: renamed from: c */
    private final Provider f119026c;

    /* JADX INFO: renamed from: d */
    private final Provider f119027d;

    /* JADX INFO: renamed from: e */
    private final Provider f119028e;

    /* JADX INFO: renamed from: f */
    private final Provider f119029f;

    /* JADX INFO: renamed from: g */
    private final Provider f119030g;

    /* JADX INFO: renamed from: b */
    public static PurchasesCheckerImpl m109364b(CoroutineScope coroutineScope, Context context, EncrDataImpl encrDataImpl, Profile profile, Preferences preferences, RegionManagerImpl regionManagerImpl, FirebaseRemoteConfig firebaseRemoteConfig) {
        return new PurchasesCheckerImpl(coroutineScope, context, encrDataImpl, profile, preferences, regionManagerImpl, firebaseRemoteConfig);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public PurchasesCheckerImpl get() {
        return m109364b((CoroutineScope) this.f119024a.get(), (Context) this.f119025b.get(), (EncrDataImpl) this.f119026c.get(), (Profile) this.f119027d.get(), (Preferences) this.f119028e.get(), (RegionManagerImpl) this.f119029f.get(), (FirebaseRemoteConfig) this.f119030g.get());
    }
}

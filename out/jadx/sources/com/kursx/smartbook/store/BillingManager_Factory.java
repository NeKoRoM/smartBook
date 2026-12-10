package com.kursx.smartbook.store;

import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.routing.Router;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class BillingManager_Factory implements Factory<BillingManager> {

    /* JADX INFO: renamed from: a */
    private final Provider f118853a;

    /* JADX INFO: renamed from: b */
    private final Provider f118854b;

    /* JADX INFO: renamed from: c */
    private final Provider f118855c;

    /* JADX INFO: renamed from: d */
    private final Provider f118856d;

    /* JADX INFO: renamed from: e */
    private final Provider f118857e;

    /* JADX INFO: renamed from: f */
    private final Provider f118858f;

    /* JADX INFO: renamed from: g */
    private final Provider f118859g;

    /* JADX INFO: renamed from: h */
    private final Provider f118860h;

    /* JADX INFO: renamed from: i */
    private final Provider f118861i;

    /* JADX INFO: renamed from: j */
    private final Provider f118862j;

    /* JADX INFO: renamed from: k */
    private final Provider f118863k;

    /* JADX INFO: renamed from: l */
    private final Provider f118864l;

    /* JADX INFO: renamed from: m */
    private final Provider f118865m;

    /* JADX INFO: renamed from: b */
    public static BillingManager m109287b(FragmentActivity fragmentActivity, CoroutineScope coroutineScope, EncrDataImpl encrDataImpl, AnalyticsImpl analyticsImpl, StringResource stringResource, InstalledFrom installedFrom, FirebaseRemoteConfig firebaseRemoteConfig, SendPaymentsUseCase sendPaymentsUseCase, RegionManagerImpl regionManagerImpl, Profile profile, NetworkManager networkManager, Router router, PurchasesChecker purchasesChecker) {
        return new BillingManager(fragmentActivity, coroutineScope, encrDataImpl, analyticsImpl, stringResource, installedFrom, firebaseRemoteConfig, sendPaymentsUseCase, regionManagerImpl, profile, networkManager, router, purchasesChecker);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BillingManager get() {
        return m109287b((FragmentActivity) this.f118853a.get(), (CoroutineScope) this.f118854b.get(), (EncrDataImpl) this.f118855c.get(), (AnalyticsImpl) this.f118856d.get(), (StringResource) this.f118857e.get(), (InstalledFrom) this.f118858f.get(), (FirebaseRemoteConfig) this.f118859g.get(), (SendPaymentsUseCase) this.f118860h.get(), (RegionManagerImpl) this.f118861i.get(), (Profile) this.f118862j.get(), (NetworkManager) this.f118863k.get(), (Router) this.f118864l.get(), (PurchasesChecker) this.f118865m.get());
    }
}

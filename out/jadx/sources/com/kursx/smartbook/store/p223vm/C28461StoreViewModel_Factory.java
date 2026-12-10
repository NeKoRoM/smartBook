package com.kursx.smartbook.store.p223vm;

import android.content.Context;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.interfaces.RefreshUserUseCase;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.store.BillingManager;
import com.kursx.smartbook.store.RefreshPaymentTokens;
import com.kursx.smartbook.store.SendPaymentToken;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.store.vm.StoreViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28461StoreViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f119484a;

    /* JADX INFO: renamed from: b */
    private final Provider f119485b;

    /* JADX INFO: renamed from: c */
    private final Provider f119486c;

    /* JADX INFO: renamed from: d */
    private final Provider f119487d;

    /* JADX INFO: renamed from: e */
    private final Provider f119488e;

    /* JADX INFO: renamed from: f */
    private final Provider f119489f;

    /* JADX INFO: renamed from: g */
    private final Provider f119490g;

    /* JADX INFO: renamed from: h */
    private final Provider f119491h;

    /* JADX INFO: renamed from: i */
    private final Provider f119492i;

    /* JADX INFO: renamed from: j */
    private final Provider f119493j;

    /* JADX INFO: renamed from: k */
    private final Provider f119494k;

    /* JADX INFO: renamed from: l */
    private final Provider f119495l;

    /* JADX INFO: renamed from: m */
    private final Provider f119496m;

    /* JADX INFO: renamed from: n */
    private final Provider f119497n;

    /* JADX INFO: renamed from: o */
    private final Provider f119498o;

    /* JADX INFO: renamed from: p */
    private final Provider f119499p;

    /* JADX INFO: renamed from: b */
    public static StoreViewModel m109626b(RefreshPaymentTokens refreshPaymentTokens, SendPaymentToken sendPaymentToken, RefreshUserUseCase refreshUserUseCase, RegionManagerImpl regionManagerImpl, Preferences preferences, AnalyticsImpl analyticsImpl, PurchasesChecker purchasesChecker, FirebaseRemoteConfig firebaseRemoteConfig, StringResource stringResource, BillingManager billingManager, InstalledFrom installedFrom, Router router, EncrDataImpl encrDataImpl, Profile profile, TranslateInspector translateInspector, Context context) {
        return new StoreViewModel(refreshPaymentTokens, sendPaymentToken, refreshUserUseCase, regionManagerImpl, preferences, analyticsImpl, purchasesChecker, firebaseRemoteConfig, stringResource, billingManager, installedFrom, router, encrDataImpl, profile, translateInspector, context);
    }

    /* JADX INFO: renamed from: a */
    public StoreViewModel m109627a() {
        return m109626b((RefreshPaymentTokens) this.f119484a.get(), (SendPaymentToken) this.f119485b.get(), (RefreshUserUseCase) this.f119486c.get(), (RegionManagerImpl) this.f119487d.get(), (Preferences) this.f119488e.get(), (AnalyticsImpl) this.f119489f.get(), (PurchasesChecker) this.f119490g.get(), (FirebaseRemoteConfig) this.f119491h.get(), (StringResource) this.f119492i.get(), (BillingManager) this.f119493j.get(), (InstalledFrom) this.f119494k.get(), (Router) this.f119495l.get(), (EncrDataImpl) this.f119496m.get(), (Profile) this.f119497n.get(), (TranslateInspector) this.f119498o.get(), (Context) this.f119499p.get());
    }
}

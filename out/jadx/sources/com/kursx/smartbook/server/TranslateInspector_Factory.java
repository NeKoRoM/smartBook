package com.kursx.smartbook.server;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.routing.Router;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class TranslateInspector_Factory implements Factory<TranslateInspector> {

    /* JADX INFO: renamed from: a */
    private final Provider f114630a;

    /* JADX INFO: renamed from: b */
    private final Provider f114631b;

    /* JADX INFO: renamed from: c */
    private final Provider f114632c;

    /* JADX INFO: renamed from: d */
    private final Provider f114633d;

    /* JADX INFO: renamed from: e */
    private final Provider f114634e;

    /* JADX INFO: renamed from: b */
    public static TranslateInspector m106147b(Preferences preferences, PurchasesChecker purchasesChecker, FirebaseRemoteConfig firebaseRemoteConfig, AnalyticsImpl analyticsImpl, Router router) {
        return new TranslateInspector(preferences, purchasesChecker, firebaseRemoteConfig, analyticsImpl, router);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public TranslateInspector get() {
        return m106147b((Preferences) this.f114630a.get(), (PurchasesChecker) this.f114631b.get(), (FirebaseRemoteConfig) this.f114632c.get(), (AnalyticsImpl) this.f114633d.get(), (Router) this.f114634e.get());
    }
}

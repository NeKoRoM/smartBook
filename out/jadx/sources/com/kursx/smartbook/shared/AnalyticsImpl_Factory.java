package com.kursx.smartbook.shared;

import android.content.Context;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AnalyticsImpl_Factory implements Factory<AnalyticsImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f117228a;

    /* JADX INFO: renamed from: b */
    private final Provider f117229b;

    /* JADX INFO: renamed from: c */
    private final Provider f117230c;

    /* JADX INFO: renamed from: d */
    private final Provider f117231d;

    /* JADX INFO: renamed from: e */
    private final Provider f117232e;

    /* JADX INFO: renamed from: f */
    private final Provider f117233f;

    /* JADX INFO: renamed from: g */
    private final Provider f117234g;

    /* JADX INFO: renamed from: b */
    public static AnalyticsImpl m108166b(Context context, CoroutineScope coroutineScope, Preferences preferences, FirebaseRemoteConfig firebaseRemoteConfig, PurchasesChecker purchasesChecker, PreferredLanguage preferredLanguage, InstalledFrom installedFrom) {
        return new AnalyticsImpl(context, coroutineScope, preferences, firebaseRemoteConfig, purchasesChecker, preferredLanguage, installedFrom);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AnalyticsImpl get() {
        return m108166b((Context) this.f117228a.get(), (CoroutineScope) this.f117229b.get(), (Preferences) this.f117230c.get(), (FirebaseRemoteConfig) this.f117231d.get(), (PurchasesChecker) this.f117232e.get(), (PreferredLanguage) this.f117233f.get(), (InstalledFrom) this.f117234g.get());
    }
}

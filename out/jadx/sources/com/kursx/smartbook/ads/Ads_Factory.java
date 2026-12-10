package com.kursx.smartbook.ads;

import android.content.Context;
import com.kursx.smartbook.onyx.EInkApi;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class Ads_Factory implements Factory<Ads> {

    /* JADX INFO: renamed from: a */
    private final Provider f105680a;

    /* JADX INFO: renamed from: b */
    private final Provider f105681b;

    /* JADX INFO: renamed from: c */
    private final Provider f105682c;

    /* JADX INFO: renamed from: d */
    private final Provider f105683d;

    /* JADX INFO: renamed from: e */
    private final Provider f105684e;

    /* JADX INFO: renamed from: f */
    private final Provider f105685f;

    /* JADX INFO: renamed from: b */
    public static Ads m100084b(Context context, Preferences preferences, PurchasesChecker purchasesChecker, FirebaseRemoteConfig firebaseRemoteConfig, EInkApi eInkApi, Profile profile) {
        return new Ads(context, preferences, purchasesChecker, firebaseRemoteConfig, eInkApi, profile);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Ads get() {
        return m100084b((Context) this.f105680a.get(), (Preferences) this.f105681b.get(), (PurchasesChecker) this.f105682c.get(), (FirebaseRemoteConfig) this.f105683d.get(), (EInkApi) this.f105684e.get(), (Profile) this.f105685f.get());
    }
}

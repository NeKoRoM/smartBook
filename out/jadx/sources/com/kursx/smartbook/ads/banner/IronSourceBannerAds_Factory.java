package com.kursx.smartbook.ads.banner;

import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.ads.IronSourceAds;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class IronSourceBannerAds_Factory implements Factory<IronSourceBannerAds> {

    /* JADX INFO: renamed from: a */
    private final Provider f105713a;

    /* JADX INFO: renamed from: b */
    private final Provider f105714b;

    /* JADX INFO: renamed from: c */
    private final Provider f105715c;

    /* JADX INFO: renamed from: d */
    private final Provider f105716d;

    /* JADX INFO: renamed from: e */
    private final Provider f105717e;

    /* JADX INFO: renamed from: f */
    private final Provider f105718f;

    /* JADX INFO: renamed from: g */
    private final Provider f105719g;

    /* JADX INFO: renamed from: h */
    private final Provider f105720h;

    /* JADX INFO: renamed from: b */
    public static IronSourceBannerAds m100099b(FragmentActivity fragmentActivity, Ads ads, NetworkManager networkManager, Preferences preferences, PurchasesChecker purchasesChecker, FirebaseRemoteConfig firebaseRemoteConfig, IronSourceAds ironSourceAds, YandexBannerAds yandexBannerAds) {
        return new IronSourceBannerAds(fragmentActivity, ads, networkManager, preferences, purchasesChecker, firebaseRemoteConfig, ironSourceAds, yandexBannerAds);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public IronSourceBannerAds get() {
        return m100099b((FragmentActivity) this.f105713a.get(), (Ads) this.f105714b.get(), (NetworkManager) this.f105715c.get(), (Preferences) this.f105716d.get(), (PurchasesChecker) this.f105717e.get(), (FirebaseRemoteConfig) this.f105718f.get(), (IronSourceAds) this.f105719g.get(), (YandexBannerAds) this.f105720h.get());
    }
}

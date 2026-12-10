package com.kursx.smartbook.ads.banner;

import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class YandexBannerAds_Factory implements Factory<YandexBannerAds> {

    /* JADX INFO: renamed from: a */
    private final Provider f105726a;

    /* JADX INFO: renamed from: b */
    private final Provider f105727b;

    /* JADX INFO: renamed from: c */
    private final Provider f105728c;

    /* JADX INFO: renamed from: d */
    private final Provider f105729d;

    /* JADX INFO: renamed from: e */
    private final Provider f105730e;

    /* JADX INFO: renamed from: f */
    private final Provider f105731f;

    /* JADX INFO: renamed from: g */
    private final Provider f105732g;

    /* JADX INFO: renamed from: b */
    public static YandexBannerAds m100101b(FragmentActivity fragmentActivity, Ads ads, NetworkManager networkManager, Preferences preferences, PurchasesChecker purchasesChecker, FirebaseRemoteConfig firebaseRemoteConfig, AnalyticsImpl analyticsImpl) {
        return new YandexBannerAds(fragmentActivity, ads, networkManager, preferences, purchasesChecker, firebaseRemoteConfig, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public YandexBannerAds get() {
        return m100101b((FragmentActivity) this.f105726a.get(), (Ads) this.f105727b.get(), (NetworkManager) this.f105728c.get(), (Preferences) this.f105729d.get(), (PurchasesChecker) this.f105730e.get(), (FirebaseRemoteConfig) this.f105731f.get(), (AnalyticsImpl) this.f105732g.get());
    }
}

package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.ads.banner.BannerAds;
import com.kursx.smartbook.ads.banner.IronSourceBannerAds;
import com.kursx.smartbook.ads.banner.YandexBannerAds;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ActivityModule_ProvideAdsFactory implements Factory<BannerAds> {

    /* JADX INFO: renamed from: a */
    private final Provider f108366a;

    /* JADX INFO: renamed from: b */
    private final Provider f108367b;

    /* JADX INFO: renamed from: c */
    private final Provider f108368c;

    /* JADX INFO: renamed from: b */
    public static BannerAds m101864b(FirebaseRemoteConfig firebaseRemoteConfig, IronSourceBannerAds ironSourceBannerAds, YandexBannerAds yandexBannerAds) {
        return (BannerAds) Preconditions.m143820e(ActivityModule.f108364a.m101860b(firebaseRemoteConfig, ironSourceBannerAds, yandexBannerAds));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BannerAds get() {
        return m101864b((FirebaseRemoteConfig) this.f108366a.get(), (IronSourceBannerAds) this.f108367b.get(), (YandexBannerAds) this.f108368c.get());
    }
}

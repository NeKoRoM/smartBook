package com.kursx.smartbook.ads.interstitial;

import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.ads.IronSourceAds;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class IronSourceInterstitialAds_Factory implements Factory<IronSourceInterstitialAds> {

    /* JADX INFO: renamed from: a */
    private final Provider f105737a;

    /* JADX INFO: renamed from: b */
    private final Provider f105738b;

    /* JADX INFO: renamed from: c */
    private final Provider f105739c;

    /* JADX INFO: renamed from: b */
    public static IronSourceInterstitialAds m100105b(FragmentActivity fragmentActivity, Ads ads, IronSourceAds ironSourceAds) {
        return new IronSourceInterstitialAds(fragmentActivity, ads, ironSourceAds);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public IronSourceInterstitialAds get() {
        return m100105b((FragmentActivity) this.f105737a.get(), (Ads) this.f105738b.get(), (IronSourceAds) this.f105739c.get());
    }
}

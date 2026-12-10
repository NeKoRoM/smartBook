package com.kursx.smartbook.ads.video;

import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.ads.IronSourceAds;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class IronSourceVideoAds_Factory implements Factory<IronSourceVideoAds> {

    /* JADX INFO: renamed from: a */
    private final Provider f105749a;

    /* JADX INFO: renamed from: b */
    private final Provider f105750b;

    /* JADX INFO: renamed from: c */
    private final Provider f105751c;

    /* JADX INFO: renamed from: b */
    public static IronSourceVideoAds m100115b(FragmentActivity fragmentActivity, Ads ads, IronSourceAds ironSourceAds) {
        return new IronSourceVideoAds(fragmentActivity, ads, ironSourceAds);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public IronSourceVideoAds get() {
        return m100115b((FragmentActivity) this.f105749a.get(), (Ads) this.f105750b.get(), (IronSourceAds) this.f105751c.get());
    }
}

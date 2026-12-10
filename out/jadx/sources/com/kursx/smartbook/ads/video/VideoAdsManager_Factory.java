package com.kursx.smartbook.ads.video;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class VideoAdsManager_Factory implements Factory<VideoAdsManager> {

    /* JADX INFO: renamed from: a */
    private final Provider f105761a;

    /* JADX INFO: renamed from: b */
    public static VideoAdsManager m100124b(IronSourceVideoAds ironSourceVideoAds) {
        return new VideoAdsManager(ironSourceVideoAds);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public VideoAdsManager get() {
        return m100124b((IronSourceVideoAds) this.f105761a.get());
    }
}

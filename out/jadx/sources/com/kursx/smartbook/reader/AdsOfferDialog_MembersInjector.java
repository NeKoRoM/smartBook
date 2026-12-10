package com.kursx.smartbook.reader;

import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.ads.video.VideoAdsManager;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class AdsOfferDialog_MembersInjector implements MembersInjector<AdsOfferDialog> {
    /* JADX INFO: renamed from: a */
    public static void m105011a(AdsOfferDialog adsOfferDialog, Ads ads) {
        adsOfferDialog.ads = ads;
    }

    /* JADX INFO: renamed from: b */
    public static void m105012b(AdsOfferDialog adsOfferDialog, AnalyticsImpl analyticsImpl) {
        adsOfferDialog.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: c */
    public static void m105013c(AdsOfferDialog adsOfferDialog, Preferences preferences) {
        adsOfferDialog.prefs = preferences;
    }

    /* JADX INFO: renamed from: d */
    public static void m105014d(AdsOfferDialog adsOfferDialog, RegionManagerImpl regionManagerImpl) {
        adsOfferDialog.regionManager = regionManagerImpl;
    }

    /* JADX INFO: renamed from: e */
    public static void m105015e(AdsOfferDialog adsOfferDialog, RemoteConfig remoteConfig) {
        adsOfferDialog.remoteConfig = remoteConfig;
    }

    /* JADX INFO: renamed from: f */
    public static void m105016f(AdsOfferDialog adsOfferDialog, Router router) {
        adsOfferDialog.router = router;
    }

    /* JADX INFO: renamed from: g */
    public static void m105017g(AdsOfferDialog adsOfferDialog, VideoAdsManager videoAdsManager) {
        adsOfferDialog.videoAdsManager = videoAdsManager;
    }
}

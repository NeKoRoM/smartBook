package com.kursx.smartbook.ads.video;

import com.kursx.smartbook.ads.Ads;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/ads/video/VideoAds;", "", "Lcom/kursx/smartbook/ads/Ads;", AbstractC16378b.JSON_KEY_ADS, "<init>", "(Lcom/kursx/smartbook/ads/Ads;)V", "", "forceReload", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Z)V", "a", "Lcom/kursx/smartbook/ads/Ads;", "()Lcom/kursx/smartbook/ads/Ads;", "ads_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class VideoAds {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Ads ads;

    public VideoAds(Ads ads) {
        Intrinsics.m151744j(ads, "ads");
        this.ads = ads;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m100117c(VideoAds videoAds, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        videoAds.mo100110b(z2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Ads getAds() {
        return this.ads;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo100110b(boolean forceReload);
}

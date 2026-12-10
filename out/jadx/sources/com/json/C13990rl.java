package com.json;

import com.json.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.json.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.json.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.rl */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u001a\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/rl;", "Lcom/ironsource/e2;", "Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "adapterNativeAdData", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "nativeAdViewBinder", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;", "adInfo", "", "a", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/mediationsdk/model/Placement;", "placement", "Lcom/ironsource/mediationsdk/ads/nativead/internal/InternalNativeAdListener;", "Lcom/ironsource/mediationsdk/ads/nativead/internal/InternalNativeAdListener;", "mNativeAdListener", "<init>", "(Lcom/ironsource/mediationsdk/ads/nativead/internal/InternalNativeAdListener;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13990rl extends AbstractC13420e2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InternalNativeAdListener mNativeAdListener;

    public C13990rl(@NotNull InternalNativeAdListener mNativeAdListener) {
        Intrinsics.m151744j(mNativeAdListener, "mNativeAdListener");
        this.mNativeAdListener = mNativeAdListener;
    }

    @Override // com.json.AbstractC13420e2
    /* JADX INFO: renamed from: a */
    public void mo94354a(@NotNull AdapterNativeAdData adapterNativeAdData, @NotNull AdapterNativeAdViewBinder nativeAdViewBinder, @Nullable AdInfo adInfo) {
        Intrinsics.m151744j(adapterNativeAdData, "adapterNativeAdData");
        Intrinsics.m151744j(nativeAdViewBinder, "nativeAdViewBinder");
        this.mNativeAdListener.onNativeAdLoaded(adInfo, adapterNativeAdData, nativeAdViewBinder);
    }

    @Override // com.json.AbstractC13420e2
    /* JADX INFO: renamed from: a */
    public void mo94356a(@Nullable IronSourceError error) {
        this.mNativeAdListener.onNativeAdLoadFailed(error);
    }

    @Override // com.json.AbstractC13420e2
    /* JADX INFO: renamed from: a */
    public void mo94358a(@NotNull Placement placement, @Nullable AdInfo adInfo) {
        Intrinsics.m151744j(placement, "placement");
        this.mNativeAdListener.onNativeAdClicked(adInfo);
    }

    @Override // com.json.AbstractC13420e2
    /* JADX INFO: renamed from: d */
    public void mo94364d(@Nullable AdInfo adInfo) {
        this.mNativeAdListener.onNativeAdImpression(adInfo);
    }
}

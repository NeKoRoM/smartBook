package com.json;

import com.json.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.json.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ua */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J \u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0016"}, m150671d2 = {"Lcom/ironsource/ua;", "Lcom/ironsource/e2;", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;", "adInfo", "", "c", "Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "adapterNativeAdData", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "nativeAdViewBinder", "a", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "", "adAvailable", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/mediationsdk/model/Placement;", "placement", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14135ua extends AbstractC13420e2 {
    @Override // com.json.AbstractC13420e2
    /* JADX INFO: renamed from: a */
    public void mo94353a() {
    }

    @Override // com.json.AbstractC13420e2
    /* JADX INFO: renamed from: a */
    public void mo94354a(@NotNull AdapterNativeAdData adapterNativeAdData, @NotNull AdapterNativeAdViewBinder nativeAdViewBinder, @NotNull AdInfo adInfo) {
        Intrinsics.m151744j(adapterNativeAdData, "adapterNativeAdData");
        Intrinsics.m151744j(nativeAdViewBinder, "nativeAdViewBinder");
        Intrinsics.m151744j(adInfo, "adInfo");
    }

    @Override // com.json.AbstractC13420e2
    /* JADX INFO: renamed from: a */
    public void mo94355a(@NotNull AdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
    }

    @Override // com.json.AbstractC13420e2
    /* JADX INFO: renamed from: a */
    public void mo94356a(@Nullable IronSourceError error) {
    }

    @Override // com.json.AbstractC13420e2
    /* JADX INFO: renamed from: a */
    public void mo94357a(@NotNull IronSourceError error, @NotNull AdInfo adInfo) {
        Intrinsics.m151744j(error, "error");
        Intrinsics.m151744j(adInfo, "adInfo");
    }

    @Override // com.json.AbstractC13420e2
    /* JADX INFO: renamed from: a */
    public void mo94358a(@NotNull Placement placement, @NotNull AdInfo adInfo) {
        Intrinsics.m151744j(placement, "placement");
        Intrinsics.m151744j(adInfo, "adInfo");
    }

    @Override // com.json.AbstractC13420e2
    /* JADX INFO: renamed from: a */
    public void mo94359a(boolean adAvailable, @NotNull AdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
    }

    @Override // com.json.AbstractC13420e2
    /* JADX INFO: renamed from: b */
    public void mo94360b() {
    }

    @Override // com.json.AbstractC13420e2
    /* JADX INFO: renamed from: b */
    public void mo94362b(@NotNull Placement placement, @NotNull AdInfo adInfo) {
        Intrinsics.m151744j(placement, "placement");
        Intrinsics.m151744j(adInfo, "adInfo");
    }

    @Override // com.json.AbstractC13420e2
    /* JADX INFO: renamed from: c */
    public void mo94363c(@NotNull AdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
    }

    @Override // com.json.AbstractC13420e2
    /* JADX INFO: renamed from: d */
    public void mo94364d(@NotNull AdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
    }

    @Override // com.json.AbstractC13420e2
    /* JADX INFO: renamed from: g */
    public void mo94367g(@NotNull AdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
    }
}

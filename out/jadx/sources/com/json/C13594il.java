package com.json;

import com.json.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.json.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.il */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0003\u0010\u0007R$\u0010\r\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\u000b\"\u0004\b\u0003\u0010\f¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/il;", "", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "a", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "(Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;)V", "nativeAdViewBinder", "Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "()Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "(Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;)V", "nativeAdData", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13594il {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private AdapterNativeAdViewBinder nativeAdViewBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private AdapterNativeAdData nativeAdData;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final AdapterNativeAdData getNativeAdData() {
        return this.nativeAdData;
    }

    /* JADX INFO: renamed from: a */
    public final void m95369a(@Nullable AdapterNativeAdData adapterNativeAdData) {
        this.nativeAdData = adapterNativeAdData;
    }

    /* JADX INFO: renamed from: a */
    public final void m95370a(@Nullable AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        this.nativeAdViewBinder = adapterNativeAdViewBinder;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final AdapterNativeAdViewBinder getNativeAdViewBinder() {
        return this.nativeAdViewBinder;
    }
}

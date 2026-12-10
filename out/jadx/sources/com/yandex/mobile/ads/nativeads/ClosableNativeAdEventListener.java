package com.yandex.mobile.ads.nativeads;

import androidx.annotation.MainThread;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/ClosableNativeAdEventListener;", "Lcom/yandex/mobile/ads/nativeads/NativeAdEventListener;", "closeNativeAd", "", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@MainThread
public interface ClosableNativeAdEventListener extends NativeAdEventListener {
    void closeNativeAd();
}

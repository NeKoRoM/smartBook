package com.yandex.mobile.ads.nativeads;

import androidx.annotation.MainThread;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/SliderAd;", "", "nativeAds", "", "Lcom/yandex/mobile/ads/nativeads/NativeAd;", "getNativeAds", "()Ljava/util/List;", "bindSliderAd", "", "viewBinder", "Lcom/yandex/mobile/ads/nativeads/NativeAdViewBinder;", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@MainThread
public interface SliderAd {
    void bindSliderAd(@NotNull NativeAdViewBinder viewBinder) throws NativeAdException;

    @NotNull
    List<NativeAd> getNativeAds();
}

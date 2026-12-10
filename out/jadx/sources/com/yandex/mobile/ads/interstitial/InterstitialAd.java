package com.yandex.mobile.ads.interstitial;

import android.app.Activity;
import androidx.annotation.MainThread;
import com.json.C13467f5;
import com.yandex.mobile.ads.common.AdInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\r"}, m150671d2 = {"Lcom/yandex/mobile/ads/interstitial/InterstitialAd;", "", "info", "Lcom/yandex/mobile/ads/common/AdInfo;", "getInfo", "()Lcom/yandex/mobile/ads/common/AdInfo;", "setAdEventListener", "", "interstitialAdEventListener", "Lcom/yandex/mobile/ads/interstitial/InterstitialAdEventListener;", C13467f5.f100134u, "activity", "Landroid/app/Activity;", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@MainThread
public interface InterstitialAd {
    @NotNull
    AdInfo getInfo();

    void setAdEventListener(@Nullable InterstitialAdEventListener interstitialAdEventListener);

    void show(@NotNull Activity activity);
}

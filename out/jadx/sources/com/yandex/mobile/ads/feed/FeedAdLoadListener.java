package com.yandex.mobile.ads.feed;

import androidx.annotation.MainThread;
import com.json.C13337bt;
import com.yandex.mobile.ads.common.AdRequestError;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/mobile/ads/feed/FeedAdLoadListener;", "", "onAdFailedToLoad", "", "error", "Lcom/yandex/mobile/ads/common/AdRequestError;", C13337bt.f99463j, "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@MainThread
public interface FeedAdLoadListener {
    void onAdFailedToLoad(@NotNull AdRequestError error);

    void onAdLoaded();
}

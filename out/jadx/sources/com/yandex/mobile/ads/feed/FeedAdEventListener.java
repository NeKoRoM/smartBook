package com.yandex.mobile.ads.feed;

import com.json.C13337bt;
import com.yandex.mobile.ads.common.ImpressionData;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/mobile/ads/feed/FeedAdEventListener;", "", C13337bt.f99459f, "", "onImpression", "impressionData", "Lcom/yandex/mobile/ads/common/ImpressionData;", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface FeedAdEventListener {
    void onAdClicked();

    void onImpression(@Nullable ImpressionData impressionData);
}

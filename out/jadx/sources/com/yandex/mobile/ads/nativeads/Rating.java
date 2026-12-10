package com.yandex.mobile.ads.nativeads;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.mobile.ads.impl.bh1;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/Rating;", "Lcom/yandex/mobile/ads/impl/bh1;", "", "getRating", "()F", CampaignEx.JSON_KEY_STAR, "", "setRating", "(F)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public interface Rating extends bh1 {
    float getRating();

    @Override // com.yandex.mobile.ads.impl.bh1
    void setRating(float rating);
}

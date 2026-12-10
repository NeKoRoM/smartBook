package com.yandex.mobile.ads.instream;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/yandex/mobile/ads/instream/InstreamAdBreak;", "", "adBreakPosition", "Lcom/yandex/mobile/ads/instream/InstreamAdBreakPosition;", "getAdBreakPosition", "()Lcom/yandex/mobile/ads/instream/InstreamAdBreakPosition;", "type", "", "getType", "()Ljava/lang/String;", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface InstreamAdBreak {
    @NotNull
    InstreamAdBreakPosition getAdBreakPosition();

    @NotNull
    String getType();
}

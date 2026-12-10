package com.yandex.mobile.ads.instream.pauseroll;

import android.content.Context;
import androidx.annotation.MainThread;
import com.yandex.mobile.ads.impl.C22458sq;
import com.yandex.mobile.ads.impl.C22904zq;
import com.yandex.mobile.ads.impl.fp0;
import com.yandex.mobile.ads.impl.sa1;
import com.yandex.mobile.ads.impl.zd2;
import com.yandex.mobile.ads.impl.ze2;
import com.yandex.mobile.ads.instream.InstreamAd;
import com.yandex.mobile.ads.instream.InstreamAdBreakQueue;
import com.yandex.mobile.ads.instream.InstreamAdBreakType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\r"}, m150671d2 = {"Lcom/yandex/mobile/ads/instream/pauseroll/PauserollQueueProvider;", "", "Lcom/yandex/mobile/ads/instream/InstreamAdBreakQueue;", "Lcom/yandex/mobile/ads/instream/pauseroll/Pauseroll;", "getQueue", "()Lcom/yandex/mobile/ads/instream/InstreamAdBreakQueue;", "queue", "Landroid/content/Context;", "context", "Lcom/yandex/mobile/ads/instream/InstreamAd;", "instreamAd", "<init>", "(Landroid/content/Context;Lcom/yandex/mobile/ads/instream/InstreamAd;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
@MainThread
public final class PauserollQueueProvider {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final sa1 f162114a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final fp0<Pauseroll> f162115b;

    public PauserollQueueProvider(@NotNull Context context, @NotNull InstreamAd instreamAd) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(instreamAd, "instreamAd");
        ze2 ze2Var = new ze2(context);
        C22458sq c22458sqM143602a = C22904zq.m143602a(instreamAd);
        this.f162114a = new sa1();
        this.f162115b = new fp0<>(context, ze2Var, c22458sqM143602a);
    }

    @NotNull
    public final InstreamAdBreakQueue<Pauseroll> getQueue() {
        return new zd2(this.f162115b.m136265a(this.f162114a, InstreamAdBreakType.PAUSEROLL));
    }
}

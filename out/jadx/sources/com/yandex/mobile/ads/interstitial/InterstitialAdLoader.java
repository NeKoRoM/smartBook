package com.yandex.mobile.ads.interstitial;

import android.content.Context;
import androidx.annotation.MainThread;
import com.yandex.mobile.ads.common.AdRequestConfiguration;
import com.yandex.mobile.ads.impl.C21495dr;
import com.yandex.mobile.ads.impl.hd2;
import com.yandex.mobile.ads.impl.je2;
import com.yandex.mobile.ads.impl.ze2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0011"}, m150671d2 = {"Lcom/yandex/mobile/ads/interstitial/InterstitialAdLoader;", "", "Lcom/yandex/mobile/ads/interstitial/InterstitialAdLoadListener;", "loadListener", "", "setAdLoadListener", "(Lcom/yandex/mobile/ads/interstitial/InterstitialAdLoadListener;)V", "Lcom/yandex/mobile/ads/common/AdRequestConfiguration;", "adRequestConfiguration", "loadAd", "(Lcom/yandex/mobile/ads/common/AdRequestConfiguration;)V", "cancelLoading", "()V", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
@MainThread
public final class InterstitialAdLoader {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hd2 f162120a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21495dr f162121b;

    public InterstitialAdLoader(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        ze2 ze2Var = new ze2(context);
        this.f162120a = new hd2();
        this.f162121b = new C21495dr(context, ze2Var);
    }

    public final void cancelLoading() {
        this.f162121b.m135537a();
    }

    public final void loadAd(@NotNull AdRequestConfiguration adRequestConfiguration) {
    }

    public final void setAdLoadListener(@Nullable InterstitialAdLoadListener loadListener) {
        this.f162121b.m135538a(new je2(loadListener));
    }
}

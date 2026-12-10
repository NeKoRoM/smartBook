package com.yandex.mobile.ads.common;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.yandex.mobile.ads.banner.BannerAdSize;
import com.yandex.mobile.ads.banner.C21222a;
import com.yandex.mobile.ads.impl.C21279aj;
import com.yandex.mobile.ads.impl.C22737xa;
import com.yandex.mobile.ads.impl.C22874z4;
import com.yandex.mobile.ads.impl.C22895zi;
import com.yandex.mobile.ads.impl.EnumC21747hq;
import com.yandex.mobile.ads.impl.c20;
import com.yandex.mobile.ads.impl.dp1;
import com.yandex.mobile.ads.impl.g91;
import com.yandex.mobile.ads.impl.gw1;
import com.yandex.mobile.ads.impl.i91;
import com.yandex.mobile.ads.impl.ms1;
import com.yandex.mobile.ads.impl.pn1;
import com.yandex.mobile.ads.impl.qd2;
import com.yandex.mobile.ads.impl.rd2;
import com.yandex.mobile.ads.impl.rn1;
import com.yandex.mobile.ads.impl.ze2;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/mobile/ads/common/BidderTokenLoader;", "", "()V", "loadBidderToken", "", "context", "Landroid/content/Context;", "bidderTokenRequestConfiguration", "Lcom/yandex/mobile/ads/common/BidderTokenRequestConfiguration;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/yandex/mobile/ads/common/BidderTokenLoadListener;", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class BidderTokenLoader {
    static {
        new BidderTokenLoader();
    }

    private BidderTokenLoader() {
    }

    @JvmStatic
    public static final void loadBidderToken(@NotNull Context context, @NotNull BidderTokenRequestConfiguration bidderTokenRequestConfiguration, @NotNull BidderTokenLoadListener listener) {
        EnumC21747hq enumC21747hq;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(bidderTokenRequestConfiguration, "bidderTokenRequestConfiguration");
        Intrinsics.m151744j(listener, "listener");
        ze2 ze2Var = new ze2(context);
        qd2 qd2Var = new qd2(listener);
        Intrinsics.m151744j(bidderTokenRequestConfiguration, "request");
        switch (rd2.f157691a[bidderTokenRequestConfiguration.getAdType().ordinal()]) {
            case 1:
                enumC21747hq = null;
                break;
            case 2:
                enumC21747hq = EnumC21747hq.f153291d;
                break;
            case 3:
                enumC21747hq = EnumC21747hq.f153292e;
                break;
            case 4:
                enumC21747hq = EnumC21747hq.f153293f;
                break;
            case 5:
                enumC21747hq = EnumC21747hq.f153294g;
                break;
            case 6:
                enumC21747hq = EnumC21747hq.f153297j;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        BannerAdSize bannerAdSize = bidderTokenRequestConfiguration.getBannerAdSize();
        ms1 ms1VarM135467a = bannerAdSize != null ? C21222a.m133641a(bannerAdSize).m135467a() : null;
        Map<String, String> parameters = bidderTokenRequestConfiguration.getParameters();
        if (parameters == null) {
            parameters = MapsKt.m151206k();
        }
        C21279aj c21279aj = new C21279aj(enumC21747hq, ms1VarM135467a, parameters);
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        Intrinsics.m151743i(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        C22874z4 c22874z4 = new C22874z4();
        int i3 = c20.f150733e;
        c20 c20VarM134688a = c20.C21384a.m134688a(applicationContext);
        C22737xa c22737xa = new C22737xa();
        dp1 dp1Var = new dp1(applicationContext, ze2Var, executorServiceNewCachedThreadPool, c22874z4, c20VarM134688a, c22737xa);
        int i4 = gw1.f153014d;
        new rn1(context, ze2Var, executorServiceNewCachedThreadPool, applicationContext, c22874z4, c20VarM134688a, c22737xa, dp1Var, gw1.C21703a.m136856a(), new pn1(c22874z4), new i91(c22874z4, ze2Var.mo138625b(), new C22895zi(), new g91(c22874z4)), CoroutineScopeKt.m158407a(ExecutorsKt.m158507c(executorServiceNewCachedThreadPool).plus(SupervisorKt.m158647b(null, 1, null))), Dispatchers.m158455c().mo158676G0()).m140427a(c21279aj, qd2Var);
    }
}

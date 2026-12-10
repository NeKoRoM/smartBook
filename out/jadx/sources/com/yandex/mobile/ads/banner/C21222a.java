package com.yandex.mobile.ads.banner;

import com.yandex.mobile.ads.impl.C22141nq;
import com.yandex.mobile.ads.impl.ms1;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.banner.a */
/* JADX INFO: loaded from: classes14.dex */
public final class C21222a {
    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C22141nq m133641a(@NotNull BannerAdSize adSize) {
        Intrinsics.m151744j(adSize, "adSize");
        ms1 f149552b = adSize.getF149552b();
        Intrinsics.m151743i(f149552b, "getSizeInfo(...)");
        return new C22141nq(f149552b);
    }
}

package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class w22 implements sj1<m22> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final sj1<List<v32>> f160400a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final z22 f160401b;

    @JvmOverloads
    public w22(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull r22 adsRequestListener, @NotNull z22 verificationResourcesLoader) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adsRequestListener, "adsRequestListener");
        Intrinsics.m151744j(verificationResourcesLoader, "verificationResourcesLoader");
        this.f160400a = adsRequestListener;
        this.f160401b = verificationResourcesLoader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m142285a(w22 this$0, List videoAds) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(videoAds, "$videoAds");
        this$0.f160400a.mo135244a(videoAds);
    }

    @Override // com.yandex.mobile.ads.impl.sj1
    /* JADX INFO: renamed from: a */
    public final void mo135243a(@NotNull b42 error) {
        Intrinsics.m151744j(error, "error");
        this.f160400a.mo135243a(error);
    }

    @Override // com.yandex.mobile.ads.impl.sj1
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final void mo135244a(@NotNull m22 result) {
        Intrinsics.m151744j(result, "result");
        final List<v32> listM136880b = result.m138790b().m136880b();
        this.f160401b.m143486a(listM136880b, new l32() { // from class: com.yandex.mobile.ads.impl.vv2
            @Override // com.yandex.mobile.ads.impl.l32
            /* JADX INFO: renamed from: b */
            public final void mo135689b() {
                w22.m142285a(this.f160325a, listM136880b);
            }
        });
    }
}

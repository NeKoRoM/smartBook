package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vp */
/* JADX INFO: loaded from: classes13.dex */
public final class C22642vp {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21805in f160032a;

    public C22642vp(@NotNull C21805in closeButtonControllerProvider) {
        Intrinsics.m151744j(closeButtonControllerProvider, "closeButtonControllerProvider");
        this.f160032a = closeButtonControllerProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC22574up m142104a(@NotNull FrameLayout closeButton, @NotNull C21976l7 adResponse, @NotNull InterfaceC22269pt debugEventsReporter, boolean z2, boolean z3) {
        InterfaceC21743hn c22659vw;
        Intrinsics.m151744j(closeButton, "closeButton");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
        this.f160032a.getClass();
        Intrinsics.m151744j(closeButton, "closeButton");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
        Long lM138432u = adResponse.m138432u();
        if (z2 && lM138432u == null) {
            c22659vw = new ix0(closeButton, new o12(), new Handler(Looper.getMainLooper()));
        } else {
            c22659vw = new C22659vw(closeButton, new da2(), debugEventsReporter, lM138432u != null ? lM138432u.longValue() : 0L, new C22326qn());
        }
        return z3 ? new b90(c22659vw) : new s70(c22659vw);
    }
}

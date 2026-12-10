package com.yandex.mobile.ads.impl;

import androidx.media3.common.util.Util;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.aa */
/* JADX INFO: loaded from: classes3.dex */
public final class C21255aa {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21934kj f149840a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21714h5 f149841b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final q62 f149842c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final sd1 f149843d;

    /* JADX INFO: renamed from: e */
    private boolean f149844e;

    public C21255aa(@NotNull C21934kj bindingControllerHolder, @NotNull C21714h5 adPlaybackStateController, @NotNull q62 videoDurationHolder, @NotNull sd1 positionProviderHolder) {
        Intrinsics.m151744j(bindingControllerHolder, "bindingControllerHolder");
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        this.f149840a = bindingControllerHolder;
        this.f149841b = adPlaybackStateController;
        this.f149842c = videoDurationHolder;
        this.f149843d = positionProviderHolder;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m133875a() {
        return this.f149844e;
    }

    /* JADX INFO: renamed from: b */
    public final void m133876b() {
        C21676gj c21676gjM138231a = this.f149840a.m138231a();
        if (c21676gjM138231a != null) {
            nc1 nc1VarM140699b = this.f149843d.m140699b();
            if (nc1VarM140699b == null) {
                dl0.m135497b(new Object[0]);
                return;
            }
            this.f149844e = true;
            int iM31737f = this.f149841b.m136899a().m31737f(Util.m32936G0(nc1VarM140699b.mo139112a()), Util.m32936G0(this.f149842c.m139979a()));
            if (iM31737f == -1) {
                c21676gjM138231a.m136714a();
            } else if (iM31737f == this.f149841b.m136899a().f38791c) {
                this.f149840a.m138234c();
            } else {
                c21676gjM138231a.m136714a();
            }
        }
    }
}

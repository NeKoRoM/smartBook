package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.util.Util;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ba */
/* JADX INFO: loaded from: classes10.dex */
public final class C21319ba {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22007lj f150256a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21771i5 f150257b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final r62 f150258c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final td1 f150259d;

    /* JADX INFO: renamed from: e */
    private boolean f150260e;

    public C21319ba(@NotNull C22007lj bindingControllerHolder, @NotNull C21771i5 adPlaybackStateController, @NotNull r62 videoDurationHolder, @NotNull td1 positionProviderHolder) {
        Intrinsics.m151744j(bindingControllerHolder, "bindingControllerHolder");
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        this.f150256a = bindingControllerHolder;
        this.f150257b = adPlaybackStateController;
        this.f150258c = videoDurationHolder;
        this.f150259d = positionProviderHolder;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m134260a() {
        return this.f150260e;
    }

    /* JADX INFO: renamed from: b */
    public final void m134261b() {
        C21737hj c21737hjM138589a = this.f150256a.m138589a();
        if (c21737hjM138589a != null) {
            oc1 oc1VarM141066b = this.f150259d.m141066b();
            if (oc1VarM141066b == null) {
                dl0.m135497b(new Object[0]);
                return;
            }
            this.f150260e = true;
            int iM71052f = this.f150257b.m137226a().m71052f(Util.m73960B0(oc1VarM141066b.mo139405a()), Util.m73960B0(this.f150258c.m140257a()));
            if (iM71052f == -1) {
                c21737hjM138589a.m137030a();
            } else if (iM71052f == this.f150257b.m137226a().f77320c) {
                this.f150256a.m138592c();
            } else {
                c21737hjM138589a.m137030a();
            }
        }
    }
}

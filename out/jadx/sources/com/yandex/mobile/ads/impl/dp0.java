package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class dp0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f151630a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22577uq f151631b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22349r2 f151632c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final hp0 f151633d;

    /* JADX INFO: renamed from: e */
    private final Context f151634e;

    public dp0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C22577uq instreamAdBreak, @NotNull C22349r2 adBreakStatusController, @NotNull hp0 manualPlaybackEventListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(instreamAdBreak, "instreamAdBreak");
        Intrinsics.m151744j(adBreakStatusController, "adBreakStatusController");
        Intrinsics.m151744j(manualPlaybackEventListener, "manualPlaybackEventListener");
        this.f151630a = sdkEnvironmentModule;
        this.f151631b = instreamAdBreak;
        this.f151632c = adBreakStatusController;
        this.f151633d = manualPlaybackEventListener;
        this.f151634e = context.getApplicationContext();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final cp0 m135526a(@NotNull ce2 instreamAdPlayer) {
        Intrinsics.m151744j(instreamAdPlayer, "instreamAdPlayer");
        zh0 zh0Var = new zh0(instreamAdPlayer);
        Context context = this.f151634e;
        Intrinsics.m151743i(context, "context");
        lo1 lo1Var = this.f151630a;
        C22577uq c22577uq = this.f151631b;
        C22349r2 c22349r2 = this.f151632c;
        hp0 hp0Var = this.f151633d;
        int i3 = ip0.f153883d;
        ip0 ip0VarM137567a = ip0.C21810a.m137567a();
        si0 si0Var = new si0();
        return new cp0(context, lo1Var, c22577uq, zh0Var, c22349r2, hp0Var, ip0VarM137567a, si0Var, new C22035m2(context, c22577uq, zh0Var, new oi0(context, lo1Var, si0Var, new jp0(zh0Var, c22577uq), zh0Var), si0Var, c22349r2));
    }
}

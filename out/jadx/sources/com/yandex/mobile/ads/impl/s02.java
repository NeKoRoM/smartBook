package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class s02 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f158164a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final qh0 f158165b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final oj0 f158166c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s02(lo1 lo1Var, qh0 qh0Var) {
        this(lo1Var, qh0Var, oj0.C22192a.m139485a());
        int i3 = oj0.f156346f;
    }

    public s02(@NotNull lo1 sdkEnvironmentModule, @NotNull qh0 customUiElementsHolder, @NotNull oj0 instreamSettings) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(customUiElementsHolder, "customUiElementsHolder");
        Intrinsics.m151744j(instreamSettings, "instreamSettings");
        this.f158164a = sdkEnvironmentModule;
        this.f158165b = customUiElementsHolder;
        this.f158166c = instreamSettings;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final r02 m140594a(@NotNull Context context, @NotNull C22577uq coreInstreamAdBreak, @NotNull i42 videoAdInfo, @NotNull qj0 instreamVastAdPlayer, @NotNull n82 videoTracker, @NotNull we1 imageProvider, @NotNull w32 playbackListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(coreInstreamAdBreak, "coreInstreamAdBreak");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(instreamVastAdPlayer, "instreamVastAdPlayer");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(playbackListener, "playbackListener");
        if (!this.f158166c.m139483d()) {
            lo1 lo1Var = this.f158164a;
            C21686gs c21686gs = new C21686gs();
            ak0 ak0Var = new ak0(c21686gs);
            j62 j62VarM134008a = ak0Var.m134008a(videoAdInfo.m137220b(), null);
            return new C21941km(context, lo1Var, coreInstreamAdBreak, instreamVastAdPlayer, videoAdInfo, videoTracker, playbackListener, c21686gs, ak0Var, j62VarM134008a, new pi0(context, lo1Var, coreInstreamAdBreak, videoAdInfo, videoTracker, playbackListener, j62VarM134008a), new C22812y5(instreamVastAdPlayer));
        }
        lo1 lo1Var2 = this.f158164a;
        qh0 qh0Var = this.f158165b;
        C21358bq c21358bq = new C21358bq(context, instreamVastAdPlayer, coreInstreamAdBreak, videoAdInfo, videoTracker, playbackListener);
        yi0 yi0Var = new yi0();
        xi0 xi0VarM143256a = yi0.m143256a(context, videoAdInfo);
        C21404cf c21404cf = new C21404cf(context, lo1Var2, videoAdInfo, coreInstreamAdBreak, videoTracker, playbackListener, imageProvider, xi0VarM143256a);
        List<vi0> listM134896a = c21404cf.m134896a();
        C21867jf c21867jf = new C21867jf(listM134896a);
        qi0 qi0Var = new qi0();
        gj0 gj0Var = new gj0();
        int i3 = wp1.f160607l;
        fj0 fj0VarM136719a = gj0.m136719a(wp1.C22708a.m142505a().m142488a(context));
        return new C21291aq(context, lo1Var2, qh0Var, instreamVastAdPlayer, coreInstreamAdBreak, videoAdInfo, videoTracker, imageProvider, playbackListener, c21358bq, yi0Var, xi0VarM143256a, c21404cf, listM134896a, c21867jf, qi0Var, gj0Var, fj0VarM136719a, new ni0(qh0Var, fj0VarM136719a));
    }
}

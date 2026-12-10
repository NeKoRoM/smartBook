package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class pi0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i42<tj0> f156753a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final n82 f156754b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final yj0 f156755c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final j62 f156756d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final i12 f156757e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final j91 f156758f;

    public /* synthetic */ pi0(Context context, lo1 lo1Var, C22577uq c22577uq, i42 i42Var, n82 n82Var, yj0 yj0Var, j62 j62Var) {
        this(context, lo1Var, c22577uq, i42Var, n82Var, yj0Var, j62Var, new mj0(context, lo1Var, c22577uq, i42Var), new i12(context));
    }

    @JvmOverloads
    public pi0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C22577uq coreInstreamAdBreak, @NotNull i42<tj0> videoAdInfo, @NotNull n82 videoTracker, @NotNull yj0 playbackListener, @NotNull j62 videoClicks, @NotNull mj0 openUrlHandlerProvider, @NotNull i12 urlModifier) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(coreInstreamAdBreak, "coreInstreamAdBreak");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(playbackListener, "playbackListener");
        Intrinsics.m151744j(videoClicks, "videoClicks");
        Intrinsics.m151744j(openUrlHandlerProvider, "openUrlHandlerProvider");
        Intrinsics.m151744j(urlModifier, "urlModifier");
        this.f156753a = videoAdInfo;
        this.f156754b = videoTracker;
        this.f156755c = playbackListener;
        this.f156756d = videoClicks;
        this.f156757e = urlModifier;
        this.f156758f = openUrlHandlerProvider.m138899a();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@NotNull View v2) {
        Intrinsics.m151744j(v2, "v");
        this.f156754b.mo137460m();
        this.f156755c.mo137021h(this.f156753a.m137222d());
        String strM137689a = this.f156756d.m137689a();
        if (strM137689a == null || strM137689a.length() == 0) {
            return;
        }
        this.f156758f.mo135475a(this.f156757e.m137182a(strM137689a));
    }
}

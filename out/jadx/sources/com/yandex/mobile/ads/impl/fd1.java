package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class fd1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i72 f152358a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22349r2 f152359b;

    public fd1(@NotNull i72 videoPlayerController, @NotNull C22349r2 adBreakStatusController) {
        Intrinsics.m151744j(videoPlayerController, "videoPlayerController");
        Intrinsics.m151744j(adBreakStatusController, "adBreakStatusController");
        this.f152358a = videoPlayerController;
        this.f152359b = adBreakStatusController;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ed1 m136139a(@NotNull ei0 instreamAdPlaylist, @NotNull gd1 listener) {
        Intrinsics.m151744j(instreamAdPlaylist, "instreamAdPlaylist");
        Intrinsics.m151744j(listener, "listener");
        s72 s72Var = new s72(this.f152358a, new Handler(Looper.getMainLooper()));
        zm1 zm1Var = new zm1(instreamAdPlaylist);
        return new ed1(s72Var, new nh1(zm1Var, this.f152359b), new mh1(zm1Var, this.f152359b), listener);
    }
}

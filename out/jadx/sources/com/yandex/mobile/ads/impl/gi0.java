package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class gi0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22458sq f152804a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final fi0 f152805b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private ei0 f152806c;

    public /* synthetic */ gi0(C22458sq c22458sq, i72 i72Var) {
        this(c22458sq, i72Var, new fi0(i72Var));
    }

    @JvmOverloads
    public gi0(@NotNull C22458sq instreamVideoAd, @NotNull i72 videoPlayerController, @NotNull fi0 instreamAdPlaylistCreator) {
        Intrinsics.m151744j(instreamVideoAd, "instreamVideoAd");
        Intrinsics.m151744j(videoPlayerController, "videoPlayerController");
        Intrinsics.m151744j(instreamAdPlaylistCreator, "instreamAdPlaylistCreator");
        this.f152804a = instreamVideoAd;
        this.f152805b = instreamAdPlaylistCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ei0 m136711a() {
        ei0 ei0Var = this.f152806c;
        if (ei0Var != null) {
            return ei0Var;
        }
        ei0 ei0VarM136184a = this.f152805b.m136184a(this.f152804a.m140811a());
        this.f152806c = ei0VarM136184a;
        return ei0VarM136184a;
    }
}

package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class y22<T> implements h52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final n82 f161242a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final b52<T> f161243b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final u82 f161244c;

    /* JADX INFO: renamed from: d */
    private boolean f161245d;

    public /* synthetic */ y22(t82 t82Var, o82 o82Var, b52 b52Var) {
        this(t82Var, o82Var, b52Var, new u82(t82Var));
    }

    public y22(@NotNull t82 videoViewProvider, @NotNull o82 videoTracker, @NotNull b52 videoAdPlayer, @NotNull u82 singlePercentAreaValidator) {
        Intrinsics.m151744j(videoViewProvider, "videoViewProvider");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(videoAdPlayer, "videoAdPlayer");
        Intrinsics.m151744j(singlePercentAreaValidator, "singlePercentAreaValidator");
        this.f161242a = videoTracker;
        this.f161243b = videoAdPlayer;
        this.f161244c = singlePercentAreaValidator;
    }

    @Override // com.yandex.mobile.ads.impl.h52
    /* JADX INFO: renamed from: a */
    public final void mo134281a(long j3, long j4) {
        if (this.f161245d || j4 <= 0 || !this.f161244c.m141371a()) {
            return;
        }
        this.f161245d = true;
        this.f161242a.mo137444a(this.f161243b.getVolume(), j3);
    }
}

package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class hi0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ws1 f153219a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final of1 f153220b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final kk0 f153221c;

    public /* synthetic */ hi0(tj0 tj0Var, ik0 ik0Var, qj0 qj0Var, si0 si0Var, v52 v52Var) {
        this(tj0Var, ik0Var, qj0Var, si0Var, v52Var, new ws1(si0Var, tj0Var), new of1(si0Var), new kk0(qj0Var, ik0Var, v52Var));
    }

    @JvmOverloads
    public hi0(@NotNull tj0 instreamVideoAd, @NotNull ik0 videoViewProvider, @NotNull qj0 videoAdPlayer, @NotNull si0 adViewsHolderManager, @NotNull v52 adStatusController, @NotNull ws1 skipDisplayTracker, @NotNull of1 progressDisplayTracker, @NotNull kk0 visibilityTracker) {
        Intrinsics.m151744j(instreamVideoAd, "instreamVideoAd");
        Intrinsics.m151744j(videoViewProvider, "videoViewProvider");
        Intrinsics.m151744j(videoAdPlayer, "videoAdPlayer");
        Intrinsics.m151744j(adViewsHolderManager, "adViewsHolderManager");
        Intrinsics.m151744j(adStatusController, "adStatusController");
        Intrinsics.m151744j(skipDisplayTracker, "skipDisplayTracker");
        Intrinsics.m151744j(progressDisplayTracker, "progressDisplayTracker");
        Intrinsics.m151744j(visibilityTracker, "visibilityTracker");
        this.f153219a = skipDisplayTracker;
        this.f153220b = progressDisplayTracker;
        this.f153221c = visibilityTracker;
    }

    /* JADX INFO: renamed from: a */
    public final void m137027a(@NotNull i52 progressEventsObservable) {
        Intrinsics.m151744j(progressEventsObservable, "progressEventsObservable");
        progressEventsObservable.m137232a(this.f153219a, this.f153220b, this.f153221c);
    }
}

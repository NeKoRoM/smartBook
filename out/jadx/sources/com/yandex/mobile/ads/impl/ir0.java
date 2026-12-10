package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.LayoutRes;
import com.monetization.ads.nativeads.video.view.CorePlaybackControlsContainer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ir0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hr0 f153892a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final rm1<CorePlaybackControlsContainer> f153893b;

    public /* synthetic */ ir0() {
        this(new hr0(), new rm1());
    }

    public ir0(@NotNull hr0 controlsAvailabilityChecker, @NotNull rm1<CorePlaybackControlsContainer> safeLayoutInflater) {
        Intrinsics.m151744j(controlsAvailabilityChecker, "controlsAvailabilityChecker");
        Intrinsics.m151744j(safeLayoutInflater, "safeLayoutInflater");
        this.f153892a = controlsAvailabilityChecker;
        this.f153893b = safeLayoutInflater;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final jr0 m137583a(@NotNull Context context, @LayoutRes int i3, @NotNull jr0 controls) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(controls, "customControls");
        this.f153892a.getClass();
        Intrinsics.m151744j(controls, "controls");
        if (controls.getMuteControl() != null || controls.getVideoProgress() != null || controls.getCountDownProgress() != null) {
            return new C22857ys(controls.getMuteControl(), controls.getVideoProgress(), controls.getCountDownProgress());
        }
        this.f153893b.getClass();
        return (jr0) rm1.m140390a(context, CorePlaybackControlsContainer.class, i3, null);
    }
}

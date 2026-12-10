package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.ProgressBar;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class nh0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final qj0 f155912a;

    public nh0(@NotNull qj0 instreamVastAdPlayer) {
        Intrinsics.m151744j(instreamVastAdPlayer, "instreamVastAdPlayer");
        this.f155912a = instreamVastAdPlayer;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final bj0 m139127a(@NotNull x32 uiElements, @NotNull bj0 initialControlsState) {
        Intrinsics.m151744j(uiElements, "uiElements");
        Intrinsics.m151744j(initialControlsState, "initialControlsState");
        boolean z2 = this.f155912a.getVolume() == 0.0f;
        View viewM142620l = uiElements.m142620l();
        Float fValueOf = null;
        Boolean boolValueOf = viewM142620l != null ? Boolean.valueOf(viewM142620l.isEnabled()) : null;
        ProgressBar progressBarM142618j = uiElements.m142618j();
        if (progressBarM142618j != null) {
            int progress = progressBarM142618j.getProgress();
            int max = progressBarM142618j.getMax();
            if (max != 0) {
                fValueOf = Float.valueOf(progress / max);
            }
        }
        bj0.C21347a c21347a = new bj0.C21347a();
        c21347a.m134506b(z2);
        if (boolValueOf != null) {
            c21347a.m134504a(boolValueOf.booleanValue());
        }
        if (fValueOf != null) {
            c21347a.m134507b(fValueOf.floatValue());
        }
        c21347a.m134502a(initialControlsState.m134498a());
        return new bj0(c21347a);
    }
}

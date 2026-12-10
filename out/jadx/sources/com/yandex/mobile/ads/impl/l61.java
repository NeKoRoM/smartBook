package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class l61 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final f51 f154903a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final z62 f154904b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l61$a */
    @SourceDebugExtension
    private static final class ViewOnClickListenerC21975a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final CheckBox f154905a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final j51 f154906b;

        /* JADX INFO: renamed from: c */
        private boolean f154907c;

        /* JADX INFO: renamed from: d */
        private final double f154908d;

        /* JADX WARN: Code duplicated, block: B:13:0x003f  */
        public ViewOnClickListenerC21975a(@NotNull f51 player, @NotNull CheckBox muteControl, @NotNull z62 videoOptions) {
            double dDoubleValue;
            Intrinsics.m151744j(player, "player");
            Intrinsics.m151744j(muteControl, "muteControl");
            Intrinsics.m151744j(videoOptions, "videoOptions");
            this.f154905a = muteControl;
            this.f154906b = new j51(player);
            this.f154907c = videoOptions.m143514e();
            Double dM143510a = videoOptions.m143510a();
            if (dM143510a == null) {
                dDoubleValue = 1.0d;
            } else {
                dM143510a = (dM143510a.doubleValue() > 0.0d ? 1 : (dM143510a.doubleValue() == 0.0d ? 0 : -1)) == 0 ? null : dM143510a;
                if (dM143510a != null) {
                    dDoubleValue = dM143510a.doubleValue();
                } else {
                    dDoubleValue = 1.0d;
                }
            }
            this.f154908d = dDoubleValue;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(@NotNull View muteControl) {
            Intrinsics.m151744j(muteControl, "muteControl");
            boolean z2 = !this.f154907c;
            this.f154907c = z2;
            this.f154905a.setChecked(z2);
            Double dValueOf = Double.valueOf(this.f154908d);
            if (this.f154907c) {
                dValueOf = null;
            }
            this.f154906b.m137683a(Double.valueOf(dValueOf != null ? dValueOf.doubleValue() : 0.0d));
        }
    }

    public l61(@NotNull f51 nativeVideoAdPlayer, @NotNull z62 videoOptions) {
        Intrinsics.m151744j(nativeVideoAdPlayer, "nativeVideoAdPlayer");
        Intrinsics.m151744j(videoOptions, "videoOptions");
        this.f154903a = nativeVideoAdPlayer;
        this.f154904b = videoOptions;
    }

    /* JADX INFO: renamed from: a */
    public final void m138393a(@Nullable jr0 jr0Var) {
        if (jr0Var != null) {
            CheckBox muteControl = jr0Var.getMuteControl();
            if (muteControl != null) {
                muteControl.setOnClickListener(new ViewOnClickListenerC21975a(this.f154903a, muteControl, this.f154904b));
                muteControl.setVisibility(this.f154904b.m143513d() ? 0 : 8);
            }
            ProgressBar videoProgress = jr0Var.getVideoProgress();
            if (videoProgress != null) {
                videoProgress.setVisibility(this.f154904b.m143511b() ? 8 : 0);
            }
            TextView countDownProgress = jr0Var.getCountDownProgress();
            if (countDownProgress != null) {
                countDownProgress.setText("");
                countDownProgress.setVisibility(0);
            }
        }
    }
}

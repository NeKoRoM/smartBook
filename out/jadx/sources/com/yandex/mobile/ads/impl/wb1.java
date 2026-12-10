package com.yandex.mobile.ads.impl;

import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class wb1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final s82 f160474a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final s42 f160475b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final l61 f160476c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final q72 f160477d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22682a f160478e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wb1$a */
    /* JADX INFO: loaded from: classes3.dex */
    private final class C22682a implements y42 {

        /* JADX INFO: renamed from: a */
        @Nullable
        private y42 f160479a;

        public C22682a() {
        }

        @Override // com.yandex.mobile.ads.impl.y42
        /* JADX INFO: renamed from: a */
        public final void mo142390a() {
            y42 y42Var = this.f160479a;
            if (y42Var != null) {
                y42Var.mo142390a();
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m142391a(@Nullable y42 y42Var) {
            this.f160479a = y42Var;
        }

        @Override // com.yandex.mobile.ads.impl.y42
        /* JADX INFO: renamed from: b */
        public final void mo142392b() {
            j61 j61VarM142356b = wb1.this.f160474a.m142356b();
            if (j61VarM142356b != null) {
                d51 d51VarM137686a = j61VarM142356b.m137686a();
                l61 l61Var = wb1.this.f160476c;
                jr0 jr0VarM135232a = d51VarM137686a.m135232a();
                l61Var.getClass();
                if (jr0VarM135232a != null) {
                    CheckBox muteControl = jr0VarM135232a.getMuteControl();
                    if (muteControl != null) {
                        muteControl.setOnClickListener(null);
                        muteControl.setVisibility(8);
                    }
                    ProgressBar videoProgress = jr0VarM135232a.getVideoProgress();
                    if (videoProgress != null) {
                        videoProgress.setProgress(0);
                        videoProgress.setVisibility(8);
                    }
                    TextView countDownProgress = jr0VarM135232a.getCountDownProgress();
                    if (countDownProgress != null) {
                        countDownProgress.setText("");
                        countDownProgress.setVisibility(8);
                    }
                }
            }
            y42 y42Var = this.f160479a;
            if (y42Var != null) {
                y42Var.mo142392b();
            }
        }

        @Override // com.yandex.mobile.ads.impl.y42
        /* JADX INFO: renamed from: c */
        public final void mo142393c() {
            j61 j61VarM142356b = wb1.this.f160474a.m142356b();
            if (j61VarM142356b != null) {
                wb1.this.f160477d.m139988a(j61VarM142356b);
            }
            y42 y42Var = this.f160479a;
            if (y42Var != null) {
                y42Var.mo142393c();
            }
        }
    }

    public wb1(@NotNull s82 videoViewAdapter, @NotNull s42 playbackController, @NotNull l61 controlsConfigurator, @NotNull hf1 progressBarConfigurator) {
        Intrinsics.m151744j(videoViewAdapter, "videoViewAdapter");
        Intrinsics.m151744j(playbackController, "playbackController");
        Intrinsics.m151744j(controlsConfigurator, "controlsConfigurator");
        Intrinsics.m151744j(progressBarConfigurator, "progressBarConfigurator");
        this.f160474a = videoViewAdapter;
        this.f160475b = playbackController;
        this.f160476c = controlsConfigurator;
        this.f160477d = new q72(controlsConfigurator, progressBarConfigurator);
        this.f160478e = new C22682a();
    }

    /* JADX INFO: renamed from: a */
    public final void m142387a() {
        this.f160475b.mo134946a(this.f160478e);
        this.f160475b.play();
    }

    /* JADX INFO: renamed from: a */
    public final void m142388a(@NotNull j61 videoView) {
        Intrinsics.m151744j(videoView, "videoView");
        this.f160475b.stop();
        d51 d51VarM137686a = videoView.m137686a();
        l61 l61Var = this.f160476c;
        jr0 jr0VarM135232a = d51VarM137686a.m135232a();
        l61Var.getClass();
        if (jr0VarM135232a != null) {
            CheckBox muteControl = jr0VarM135232a.getMuteControl();
            if (muteControl != null) {
                muteControl.setOnClickListener(null);
                muteControl.setVisibility(8);
            }
            ProgressBar videoProgress = jr0VarM135232a.getVideoProgress();
            if (videoProgress != null) {
                videoProgress.setProgress(0);
                videoProgress.setVisibility(8);
            }
            TextView countDownProgress = jr0VarM135232a.getCountDownProgress();
            if (countDownProgress != null) {
                countDownProgress.setText("");
                countDownProgress.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m142389a(@Nullable y42 y42Var) {
        this.f160478e.m142391a(y42Var);
    }
}

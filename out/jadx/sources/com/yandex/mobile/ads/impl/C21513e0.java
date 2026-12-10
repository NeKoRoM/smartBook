package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e0 */
/* JADX INFO: loaded from: classes7.dex */
public final class C21513e0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final yi1 f151772a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ir0 f151773b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21444d0 f151774c;

    public /* synthetic */ C21513e0() {
        this(new yi1(), new ir0(), new C21444d0());
    }

    public C21513e0(@NotNull yi1 replayActionViewCreator, @NotNull ir0 controlsContainerCreator, @NotNull C21444d0 mediaControlsContainerConfigurator) {
        Intrinsics.m151744j(replayActionViewCreator, "replayActionViewCreator");
        Intrinsics.m151744j(controlsContainerCreator, "controlsContainerCreator");
        Intrinsics.m151744j(mediaControlsContainerConfigurator, "mediaControlsContainerConfigurator");
        this.f151772a = replayActionViewCreator;
        this.f151773b = controlsContainerCreator;
        this.f151774c = mediaControlsContainerConfigurator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final d51 m135621a(@NotNull Context context, @NotNull z62 videoOptions, @NotNull jr0 customControls, @LayoutRes int i3) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(videoOptions, "videoOptions");
        Intrinsics.m151744j(customControls, "customControls");
        d51 actionViewsContainer = new d51(context, this.f151772a.m143257a(context), this.f151773b.m137583a(context, i3, customControls));
        this.f151774c.getClass();
        Intrinsics.m151744j(actionViewsContainer, "actionViewsContainer");
        Intrinsics.m151744j(videoOptions, "videoOptions");
        jr0 jr0VarM135232a = actionViewsContainer.m135232a();
        actionViewsContainer.m135233b().setVisibility(8);
        CheckBox muteControl = jr0VarM135232a != null ? jr0VarM135232a.getMuteControl() : null;
        if (muteControl != null) {
            muteControl.setVisibility(8);
        }
        ProgressBar videoProgress = jr0VarM135232a != null ? jr0VarM135232a.getVideoProgress() : null;
        if (videoProgress != null) {
            videoProgress.setVisibility(8);
        }
        TextView countDownProgress = jr0VarM135232a != null ? jr0VarM135232a.getCountDownProgress() : null;
        if (countDownProgress != null) {
            countDownProgress.setVisibility(8);
        }
        CheckBox muteControl2 = jr0VarM135232a != null ? jr0VarM135232a.getMuteControl() : null;
        if (muteControl2 != null) {
            muteControl2.setChecked(videoOptions.m143514e());
        }
        return actionViewsContainer;
    }
}

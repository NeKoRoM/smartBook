package com.yandex.mobile.ads.impl;

import androidx.media3.common.Timeline;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class tc1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Timeline.Period f158738a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private Timeline f158739b;

    /* JADX INFO: renamed from: c */
    private boolean f158740c;

    public /* synthetic */ tc1() {
        Timeline.Period period = new Timeline.Period();
        Timeline EMPTY = Timeline.f39464b;
        Intrinsics.m151743i(EMPTY, "EMPTY");
        this(period, EMPTY, false);
    }

    @JvmOverloads
    public tc1(@NotNull Timeline.Period period, @NotNull Timeline timeline, boolean z2) {
        Intrinsics.m151744j(period, "period");
        Intrinsics.m151744j(timeline, "timeline");
        this.f158738a = period;
        this.f158739b = timeline;
        this.f158740c = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Timeline.Period m141045a() {
        return this.f158738a;
    }

    /* JADX INFO: renamed from: a */
    public final void m141046a(@NotNull Timeline timeline) {
        Intrinsics.m151744j(timeline, "<set-?>");
        this.f158739b = timeline;
    }

    /* JADX INFO: renamed from: a */
    public final void m141047a(boolean z2) {
        this.f158740c = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Timeline m141048b() {
        return this.f158739b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m141049c() {
        return this.f158740c;
    }
}

package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.Timeline;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class uc1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Timeline.Period f159175a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private Timeline f159176b;

    /* JADX INFO: renamed from: c */
    private boolean f159177c;

    public /* synthetic */ uc1() {
        Timeline.Period period = new Timeline.Period();
        Timeline EMPTY = Timeline.f74221b;
        Intrinsics.m151743i(EMPTY, "EMPTY");
        this(period, EMPTY, false);
    }

    @JvmOverloads
    public uc1(@NotNull Timeline.Period period, @NotNull Timeline timeline, boolean z2) {
        Intrinsics.m151744j(period, "period");
        Intrinsics.m151744j(timeline, "timeline");
        this.f159175a = period;
        this.f159176b = timeline;
        this.f159177c = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Timeline.Period m141387a() {
        return this.f159175a;
    }

    /* JADX INFO: renamed from: a */
    public final void m141388a(@NotNull Timeline timeline) {
        Intrinsics.m151744j(timeline, "<set-?>");
        this.f159176b = timeline;
    }

    /* JADX INFO: renamed from: a */
    public final void m141389a(boolean z2) {
        this.f159177c = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Timeline m141390b() {
        return this.f159176b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m141391c() {
        return this.f159177c;
    }
}

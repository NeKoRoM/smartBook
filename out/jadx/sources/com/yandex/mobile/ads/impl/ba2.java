package com.yandex.mobile.ads.impl;

import android.os.SystemClock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ba2<T> implements h52, j52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i42<T> f150267a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final v52 f150268b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final n82 f150269c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final u42<T> f150270d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final y52 f150271e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private Long f150272f;

    /* JADX INFO: renamed from: g */
    private boolean f150273g;

    public /* synthetic */ ba2(i42 i42Var, t82 t82Var, v52 v52Var, o82 o82Var, u42 u42Var) {
        this(i42Var, t82Var, v52Var, o82Var, u42Var, new v82(t82Var));
    }

    public ba2(@NotNull i42 videoAdInfo, @NotNull t82 videoViewProvider, @NotNull v52 videoAdStatusController, @NotNull o82 videoTracker, @NotNull u42 videoAdPlaybackEventsListener, @NotNull y52 videoAdVisibilityValidator) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoViewProvider, "videoViewProvider");
        Intrinsics.m151744j(videoAdStatusController, "videoAdStatusController");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(videoAdPlaybackEventsListener, "videoAdPlaybackEventsListener");
        Intrinsics.m151744j(videoAdVisibilityValidator, "videoAdVisibilityValidator");
        this.f150267a = videoAdInfo;
        this.f150268b = videoAdStatusController;
        this.f150269c = videoTracker;
        this.f150270d = videoAdPlaybackEventsListener;
        this.f150271e = videoAdVisibilityValidator;
    }

    @Override // com.yandex.mobile.ads.impl.j52
    /* JADX INFO: renamed from: a */
    public final void mo134280a() {
        this.f150272f = null;
    }

    @Override // com.yandex.mobile.ads.impl.h52
    /* JADX INFO: renamed from: a */
    public final void mo134281a(long j3, long j4) {
        if (this.f150273g) {
            return;
        }
        Unit unit = null;
        if (!this.f150271e.mo141952a() || this.f150268b.m141913a() != u52.f159126e) {
            this.f150272f = null;
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l2 = this.f150272f;
        if (l2 != null) {
            if (jElapsedRealtime - l2.longValue() >= 2000) {
                this.f150273g = true;
                this.f150270d.mo134193k(this.f150267a);
                this.f150269c.mo137461n();
            }
            unit = Unit.f175455a;
        }
        if (unit == null) {
            this.f150272f = Long.valueOf(jElapsedRealtime);
            this.f150270d.mo134194l(this.f150267a);
        }
    }

    @Override // com.yandex.mobile.ads.impl.j52
    /* JADX INFO: renamed from: b */
    public final void mo134282b() {
        this.f150272f = null;
    }
}

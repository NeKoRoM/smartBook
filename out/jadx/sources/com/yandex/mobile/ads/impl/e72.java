package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class e72 implements InterfaceC21293as {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i72 f151851a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ek0 f151852b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final h82 f151853c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private g72 f151854d;

    public e72(@NotNull i72 videoPlayerController, @NotNull ek0 instreamVideoPresenter) {
        Intrinsics.m151744j(videoPlayerController, "videoPlayerController");
        Intrinsics.m151744j(instreamVideoPresenter, "instreamVideoPresenter");
        this.f151851a = videoPlayerController;
        this.f151852b = instreamVideoPresenter;
        this.f151853c = videoPlayerController.m137368a();
    }

    /* JADX INFO: renamed from: a */
    public final void m135715a() {
        int iOrdinal = this.f151853c.m136917a().ordinal();
        if (iOrdinal == 0) {
            this.f151852b.m135850g();
            return;
        }
        if (iOrdinal == 7) {
            this.f151852b.m135848e();
            return;
        }
        if (iOrdinal == 4) {
            this.f151851a.m137372d();
            this.f151852b.m135852i();
        } else {
            if (iOrdinal != 5) {
                return;
            }
            this.f151852b.m135845b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m135716a(@Nullable g72 g72Var) {
        this.f151854d = g72Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m135717b() {
        int iOrdinal = this.f151853c.m136917a().ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 6 || iOrdinal == 7) {
            this.f151853c.m136918a(g82.f152717b);
            g72 g72Var = this.f151854d;
            if (g72Var != null) {
                g72Var.mo136616a();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m135718c() {
        int iOrdinal = this.f151853c.m136917a().ordinal();
        if (iOrdinal == 2 || iOrdinal == 3) {
            this.f151851a.m137372d();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m135719d() {
        this.f151853c.m136918a(g82.f152718c);
        this.f151851a.m137373e();
    }

    /* JADX INFO: renamed from: e */
    public final void m135720e() {
        int iOrdinal = this.f151853c.m136917a().ordinal();
        if (iOrdinal == 2 || iOrdinal == 6) {
            this.f151851a.m137374f();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m135721f() {
        int iOrdinal = this.f151853c.m136917a().ordinal();
        if (iOrdinal == 1) {
            this.f151853c.m136918a(g82.f152717b);
        } else if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 6) {
            this.f151853c.m136918a(g82.f152721f);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21293as
    public final void onVideoCompleted() {
        this.f151853c.m136918a(g82.f152722g);
        g72 g72Var = this.f151854d;
        if (g72Var != null) {
            g72Var.onVideoCompleted();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21293as
    public final void onVideoError() {
        this.f151853c.m136918a(g82.f152724i);
        g72 g72Var = this.f151854d;
        if (g72Var != null) {
            g72Var.onVideoError();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21293as
    public final void onVideoPaused() {
        this.f151853c.m136918a(g82.f152723h);
        g72 g72Var = this.f151854d;
        if (g72Var != null) {
            g72Var.onVideoPaused();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21293as
    public final void onVideoPrepared() {
        if (g82.f152718c == this.f151853c.m136917a()) {
            this.f151853c.m136918a(g82.f152719d);
            this.f151852b.m135849f();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21293as
    public final void onVideoResumed() {
        this.f151853c.m136918a(g82.f152720e);
        g72 g72Var = this.f151854d;
        if (g72Var != null) {
            g72Var.onVideoResumed();
        }
    }
}

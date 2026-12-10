package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class y21 implements u51 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final p51 f161240a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private x62 f161241b;

    public y21(@NotNull p51 nativeVideoController, @NotNull s62 videoLifecycleListener, @Nullable x62 x62Var) {
        Intrinsics.m151744j(nativeVideoController, "nativeVideoController");
        Intrinsics.m151744j(videoLifecycleListener, "videoLifecycleListener");
        this.f161240a = nativeVideoController;
        this.f161241b = x62Var;
    }

    @Override // com.yandex.mobile.ads.impl.u51
    /* JADX INFO: renamed from: a */
    public final void mo134726a() {
    }

    @Override // com.yandex.mobile.ads.impl.u51
    /* JADX INFO: renamed from: a */
    public final void mo134727a(long j3, long j4) {
    }

    @Override // com.yandex.mobile.ads.impl.u51
    /* JADX INFO: renamed from: b */
    public final void mo134728b() {
        x62 x62Var = this.f161241b;
        if (x62Var != null) {
            x62Var.onVideoComplete();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m143073c() {
        this.f161240a.m139747b(this);
        this.f161241b = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m143074d() {
        this.f161240a.m139746a(this);
    }
}

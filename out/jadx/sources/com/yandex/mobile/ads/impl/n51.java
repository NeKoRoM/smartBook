package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class n51 implements y80, u51 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final p51 f155800a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22257pn f155801b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final Long f155802c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22326qn f155803d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final InterfaceC21285an f155804e;

    public n51(@NotNull C21976l7<?> adResponse, @NotNull p51 nativeVideoController, @NotNull InterfaceC22257pn closeShowListener, @NotNull ay1 timeProviderContainer, @Nullable Long l2, @NotNull C22326qn closeTimerProgressIncrementer, @NotNull InterfaceC21285an closableAdChecker) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeVideoController, "nativeVideoController");
        Intrinsics.m151744j(closeShowListener, "closeShowListener");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        Intrinsics.m151744j(closeTimerProgressIncrementer, "closeTimerProgressIncrementer");
        Intrinsics.m151744j(closableAdChecker, "closableAdChecker");
        this.f155800a = nativeVideoController;
        this.f155801b = closeShowListener;
        this.f155802c = l2;
        this.f155803d = closeTimerProgressIncrementer;
        this.f155804e = closableAdChecker;
    }

    @Override // com.yandex.mobile.ads.impl.u51
    /* JADX INFO: renamed from: a */
    public final void mo134726a() {
        this.f155801b.mo139843a();
        this.f155800a.m139747b(this);
    }

    @Override // com.yandex.mobile.ads.impl.u51
    /* JADX INFO: renamed from: a */
    public final void mo134727a(long j3, long j4) {
        if (this.f155804e.mo134030a()) {
            this.f155803d.mo136858a(j3 - j4, j4);
            long jM140099a = this.f155803d.m140099a() + j4;
            Long l2 = this.f155802c;
            if (l2 == null || jM140099a < l2.longValue()) {
                return;
            }
            this.f155801b.mo139843a();
            this.f155800a.m139747b(this);
        }
    }

    @Override // com.yandex.mobile.ads.impl.u51
    /* JADX INFO: renamed from: b */
    public final void mo134728b() {
        if (this.f155804e.mo134030a()) {
            this.f155801b.mo139843a();
            this.f155800a.m139747b(this);
        }
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void invalidate() {
        this.f155800a.m139747b(this);
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void pause() {
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void resume() {
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void start() {
        this.f155800a.m139746a(this);
        if (!this.f155804e.mo134030a() || this.f155802c == null || this.f155803d.m140099a() < this.f155802c.longValue()) {
            return;
        }
        this.f155801b.mo139843a();
        this.f155800a.m139747b(this);
    }
}

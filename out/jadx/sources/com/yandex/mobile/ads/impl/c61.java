package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class c61 implements y80, u51 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final p51 f150827a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final sf1 f150828b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final rf1 f150829c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final InterfaceC22417s1 f150830d;

    @JvmOverloads
    public c61(@NotNull p51 nativeVideoController, @NotNull sf1 progressListener, @NotNull ay1 timeProviderContainer, @NotNull rf1 progressIncrementer, @NotNull InterfaceC22417s1 adBlockDurationProvider) {
        Intrinsics.m151744j(nativeVideoController, "nativeVideoController");
        Intrinsics.m151744j(progressListener, "progressListener");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        Intrinsics.m151744j(progressIncrementer, "progressIncrementer");
        Intrinsics.m151744j(adBlockDurationProvider, "adBlockDurationProvider");
        this.f150827a = nativeVideoController;
        this.f150828b = progressListener;
        this.f150829c = progressIncrementer;
        this.f150830d = adBlockDurationProvider;
    }

    @Override // com.yandex.mobile.ads.impl.u51
    /* JADX INFO: renamed from: a */
    public final void mo134726a() {
        this.f150828b.mo135875a();
        this.f150827a.m139747b(this);
    }

    @Override // com.yandex.mobile.ads.impl.u51
    /* JADX INFO: renamed from: a */
    public final void mo134727a(long j3, long j4) {
        long jM140300a = this.f150829c.m140300a() + j4;
        long jMo133842a = this.f150830d.mo133842a(j3);
        if (jM140300a < jMo133842a) {
            this.f150828b.mo135876a(jMo133842a, jM140300a);
        } else {
            this.f150827a.m139747b(this);
            this.f150828b.mo135875a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.u51
    /* JADX INFO: renamed from: b */
    public final void mo134728b() {
        this.f150828b.mo135875a();
        this.f150827a.m139747b(this);
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void invalidate() {
        this.f150827a.m139747b(this);
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void pause() {
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void resume() {
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void start() {
        this.f150827a.m139746a(this);
    }
}

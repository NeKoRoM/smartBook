package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class o51 implements y80, u51 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final p51 f156168a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final Long f156169b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private InterfaceC21386c3 f156170c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private sf1 f156171d;

    @JvmOverloads
    public o51(@NotNull C21976l7<?> adResponse, @NotNull p51 nativeVideoController, @NotNull InterfaceC21386c3 adCompleteListener, @NotNull sf1 progressListener, @Nullable Long l2) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeVideoController, "nativeVideoController");
        Intrinsics.m151744j(adCompleteListener, "adCompleteListener");
        Intrinsics.m151744j(progressListener, "progressListener");
        this.f156168a = nativeVideoController;
        this.f156169b = l2;
        this.f156170c = adCompleteListener;
        this.f156171d = progressListener;
    }

    @Override // com.yandex.mobile.ads.impl.u51
    /* JADX INFO: renamed from: a */
    public final void mo134726a() {
        InterfaceC21386c3 interfaceC21386c3 = this.f156170c;
        if (interfaceC21386c3 != null) {
            interfaceC21386c3.mo134695a();
        }
        this.f156170c = null;
    }

    @Override // com.yandex.mobile.ads.impl.u51
    /* JADX INFO: renamed from: a */
    public final void mo134727a(long j3, long j4) {
        sf1 sf1Var = this.f156171d;
        if (sf1Var != null) {
            sf1Var.mo135876a(j3, j4);
        }
        Long l2 = this.f156169b;
        if (l2 == null || j4 <= l2.longValue()) {
            return;
        }
        sf1 sf1Var2 = this.f156171d;
        if (sf1Var2 != null) {
            sf1Var2.mo135875a();
        }
        InterfaceC21386c3 interfaceC21386c3 = this.f156170c;
        if (interfaceC21386c3 != null) {
            interfaceC21386c3.mo134696b();
        }
        this.f156168a.m139747b(this);
        this.f156170c = null;
        this.f156171d = null;
    }

    @Override // com.yandex.mobile.ads.impl.u51
    /* JADX INFO: renamed from: b */
    public final void mo134728b() {
        sf1 sf1Var = this.f156171d;
        if (sf1Var != null) {
            sf1Var.mo135875a();
        }
        InterfaceC21386c3 interfaceC21386c3 = this.f156170c;
        if (interfaceC21386c3 != null) {
            interfaceC21386c3.mo134696b();
        }
        this.f156168a.m139747b(this);
        this.f156170c = null;
        this.f156171d = null;
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void invalidate() {
        this.f156168a.m139747b(this);
        this.f156170c = null;
        this.f156171d = null;
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void pause() {
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void resume() {
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void start() {
        this.f156168a.m139746a(this);
    }
}

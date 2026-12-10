package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class l72 implements InterfaceC21293as {

    /* JADX INFO: renamed from: a */
    @Nullable
    private InterfaceC21293as f155010a;

    /* JADX INFO: renamed from: a */
    public final void m138492a(@Nullable n72 n72Var) {
        this.f155010a = n72Var;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21293as
    public final void onVideoCompleted() {
        InterfaceC21293as interfaceC21293as = this.f155010a;
        if (interfaceC21293as != null) {
            interfaceC21293as.onVideoCompleted();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21293as
    public final void onVideoError() {
        InterfaceC21293as interfaceC21293as = this.f155010a;
        if (interfaceC21293as != null) {
            interfaceC21293as.onVideoError();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21293as
    public final void onVideoPaused() {
        InterfaceC21293as interfaceC21293as = this.f155010a;
        if (interfaceC21293as != null) {
            interfaceC21293as.onVideoPaused();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21293as
    public final void onVideoPrepared() {
        InterfaceC21293as interfaceC21293as = this.f155010a;
        if (interfaceC21293as != null) {
            interfaceC21293as.onVideoPrepared();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21293as
    public final void onVideoResumed() {
        InterfaceC21293as interfaceC21293as = this.f155010a;
        if (interfaceC21293as != null) {
            interfaceC21293as.onVideoResumed();
        }
    }
}

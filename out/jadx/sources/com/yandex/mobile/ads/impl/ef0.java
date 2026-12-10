package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes9.dex */
final class ef0 implements Runnable {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ff0 f151930b;

    ef0(ff0 ff0Var) {
        this.f151930b = ff0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (ff0.C21601a c21601a : this.f151930b.f152374d.values()) {
            for (ff0.C21603c c21603c : c21601a.f152380d) {
                ff0.InterfaceC21604d interfaceC21604d = c21603c.f152382b;
                if (interfaceC21604d != null) {
                    sa2 sa2Var = c21601a.f152379c;
                    if (sa2Var == null) {
                        c21603c.f152381a = c21601a.f152378b;
                        interfaceC21604d.mo134407a(c21603c, false);
                    } else {
                        interfaceC21604d.mo133953a(sa2Var);
                    }
                }
            }
        }
        this.f151930b.f152374d.clear();
        this.f151930b.f152376f = null;
    }
}

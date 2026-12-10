package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.c4 */
/* JADX INFO: loaded from: classes10.dex */
public class C4237c4 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4570l3 f53524a;

    /* JADX INFO: renamed from: b */
    private boolean f53525b;

    public C4237c4() {
        this(InterfaceC4570l3.f55957a);
    }

    public C4237c4(InterfaceC4570l3 interfaceC4570l3) {
        this.f53524a = interfaceC4570l3;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m46760a() {
        while (!this.f53525b) {
            wait();
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m46761b() {
        boolean z2 = false;
        while (!this.f53525b) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z2 = true;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized boolean m46762c() {
        boolean z2;
        z2 = this.f53525b;
        this.f53525b = false;
        return z2;
    }

    /* JADX INFO: renamed from: d */
    public synchronized boolean m46763d() {
        return this.f53525b;
    }

    /* JADX INFO: renamed from: e */
    public synchronized boolean m46764e() {
        if (this.f53525b) {
            return false;
        }
        this.f53525b = true;
        notifyAll();
        return true;
    }
}

package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.t5 */
/* JADX INFO: loaded from: classes10.dex */
public class C5120t5 implements InterfaceC4937s4 {

    /* JADX INFO: renamed from: b */
    private final long f59174b = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: a */
    private final long f59173a = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: c */
    private final boolean f59175c = false;

    /* JADX INFO: renamed from: a */
    private static void m52567a(InterfaceC4876qh interfaceC4876qh, long j3) {
        long currentPosition = interfaceC4876qh.getCurrentPosition() + j3;
        long duration = interfaceC4876qh.getDuration();
        if (duration != C16907C.TIME_UNSET) {
            currentPosition = Math.min(currentPosition, duration);
        }
        interfaceC4876qh.mo47055a(Math.max(currentPosition, 0L));
    }

    @Override // com.applovin.impl.InterfaceC4937s4
    /* JADX INFO: renamed from: a */
    public boolean mo51403a() {
        return !this.f59175c || this.f59174b > 0;
    }

    @Override // com.applovin.impl.InterfaceC4937s4
    /* JADX INFO: renamed from: a */
    public boolean mo51404a(InterfaceC4876qh interfaceC4876qh) {
        interfaceC4876qh.mo47058u();
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4937s4
    /* JADX INFO: renamed from: a */
    public boolean mo51405a(InterfaceC4876qh interfaceC4876qh, int i3) {
        interfaceC4876qh.mo46474a(i3);
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4937s4
    /* JADX INFO: renamed from: a */
    public boolean mo51406a(InterfaceC4876qh interfaceC4876qh, int i3, long j3) {
        interfaceC4876qh.mo46475a(i3, j3);
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4937s4
    /* JADX INFO: renamed from: a */
    public boolean mo51407a(InterfaceC4876qh interfaceC4876qh, boolean z2) {
        interfaceC4876qh.mo46492b(z2);
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4937s4
    /* JADX INFO: renamed from: b */
    public boolean mo51408b() {
        return !this.f59175c || this.f59173a > 0;
    }

    @Override // com.applovin.impl.InterfaceC4937s4
    /* JADX INFO: renamed from: b */
    public boolean mo51409b(InterfaceC4876qh interfaceC4876qh) {
        interfaceC4876qh.mo46488b();
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4937s4
    /* JADX INFO: renamed from: b */
    public boolean mo51410b(InterfaceC4876qh interfaceC4876qh, boolean z2) {
        interfaceC4876qh.mo46485a(z2);
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4937s4
    /* JADX INFO: renamed from: c */
    public boolean mo51411c(InterfaceC4876qh interfaceC4876qh) {
        if (!this.f59175c) {
            interfaceC4876qh.mo47042B();
            return true;
        }
        if (!mo51408b() || !interfaceC4876qh.mo47060y()) {
            return true;
        }
        m52567a(interfaceC4876qh, -this.f59173a);
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4937s4
    /* JADX INFO: renamed from: d */
    public boolean mo51412d(InterfaceC4876qh interfaceC4876qh) {
        if (!this.f59175c) {
            interfaceC4876qh.mo47059w();
            return true;
        }
        if (!mo51403a() || !interfaceC4876qh.mo47060y()) {
            return true;
        }
        m52567a(interfaceC4876qh, this.f59174b);
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4937s4
    /* JADX INFO: renamed from: e */
    public boolean mo51413e(InterfaceC4876qh interfaceC4876qh) {
        interfaceC4876qh.mo47043D();
        return true;
    }
}

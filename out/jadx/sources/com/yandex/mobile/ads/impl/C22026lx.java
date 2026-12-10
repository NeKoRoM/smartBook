package com.yandex.mobile.ads.impl;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lx */
/* JADX INFO: loaded from: classes3.dex */
public final class C22026lx implements pq0.InterfaceC22263b {
    @Override // com.yandex.mobile.ads.impl.pq0.InterfaceC22263b
    /* JADX INFO: renamed from: a */
    public final pq0 mo138199a(pq0.C22262a c22262a) throws IOException {
        int i3 = u12.f159069a;
        if (i3 < 23 || i3 < 31) {
            return new uw1.C22590a().mo138199a(c22262a);
        }
        int iM142843c = xv0.m142843c(c22262a.f156825c.f154455m);
        oo0.m139505c("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + u12.m141319d(iM142843c));
        return new C21928kf.a(iM142843c).mo138199a(c22262a);
    }
}

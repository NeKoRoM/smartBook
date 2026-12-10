package com.yandex.mobile.ads.impl;

import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface xr0 extends tq1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xr0$a */
    /* JADX INFO: loaded from: classes13.dex */
    public interface InterfaceC22778a extends tq1.InterfaceC22518a<xr0> {
        /* JADX INFO: renamed from: a */
        void mo133767a(xr0 xr0Var);
    }

    /* JADX INFO: renamed from: a */
    long mo140801a(long j3, mq1 mq1Var);

    /* JADX INFO: renamed from: a */
    long mo140802a(o30[] o30VarArr, boolean[] zArr, wm1[] wm1VarArr, boolean[] zArr2, long j3);

    /* JADX INFO: renamed from: a */
    void mo140806a(InterfaceC22778a interfaceC22778a, long j3);

    void discardBuffer(long j3, boolean z2);

    sy1 getTrackGroups();

    void maybeThrowPrepareError() throws IOException;

    long readDiscontinuity();

    long seekToUs(long j3);
}

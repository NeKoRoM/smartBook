package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.EK */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7926EK {
    public final float A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final DownloadAction A04;
    public final Throwable A05;

    public C7926EK(int i3, DownloadAction downloadAction, int i4, float f3, long j3, Throwable th) {
        this.A02 = i3;
        this.A04 = downloadAction;
        this.A01 = i4;
        this.A00 = f3;
        this.A03 = j3;
        this.A05 = th;
    }

    public /* synthetic */ C7926EK(int i3, DownloadAction downloadAction, int i4, float f3, long j3, Throwable th, RunnableC7918EA runnableC7918EA) {
        this(i3, downloadAction, i4, f3, j3, th);
    }
}

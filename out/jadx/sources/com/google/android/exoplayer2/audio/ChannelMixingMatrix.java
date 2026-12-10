package com.google.android.exoplayer2.audio;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class ChannelMixingMatrix {

    /* JADX INFO: renamed from: a */
    private final int f74718a;

    /* JADX INFO: renamed from: b */
    private final int f74719b;

    /* JADX INFO: renamed from: c */
    private final float[] f74720c;

    /* JADX INFO: renamed from: d */
    private final boolean f74721d;

    /* JADX INFO: renamed from: a */
    public int m68801a() {
        return this.f74718a;
    }

    /* JADX INFO: renamed from: b */
    public float m68802b(int i3, int i4) {
        return this.f74720c[(i3 * this.f74719b) + i4];
    }

    /* JADX INFO: renamed from: c */
    public int m68803c() {
        return this.f74719b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m68804d() {
        return this.f74721d;
    }
}

package com.google.android.exoplayer2;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.google.android.exoplayer2.n3 */
/* JADX INFO: loaded from: classes13.dex */
public abstract /* synthetic */ class AbstractC9988n3 {
    static {
        SimpleBasePlayer.PositionSupplier positionSupplier = SimpleBasePlayer.PositionSupplier.f74123a;
    }

    /* JADX INFO: renamed from: a */
    public static SimpleBasePlayer.PositionSupplier m70439a(final long j3) {
        return new SimpleBasePlayer.PositionSupplier() { // from class: com.google.android.exoplayer2.m3
            @Override // com.google.android.exoplayer2.SimpleBasePlayer.PositionSupplier
            public final long get() {
                return AbstractC9988n3.m70441c(j3);
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static SimpleBasePlayer.PositionSupplier m70440b(final long j3, final float f3) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        return new SimpleBasePlayer.PositionSupplier() { // from class: com.google.android.exoplayer2.l3
            @Override // com.google.android.exoplayer2.SimpleBasePlayer.PositionSupplier
            public final long get() {
                return AbstractC9988n3.m70442d(j3, jElapsedRealtime, f3);
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ long m70441c(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ long m70442d(long j3, long j4, float f3) {
        return j3 + ((long) ((SystemClock.elapsedRealtime() - j4) * f3));
    }
}

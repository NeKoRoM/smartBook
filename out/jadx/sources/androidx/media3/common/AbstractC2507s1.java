package androidx.media3.common;

import android.os.SystemClock;

/* JADX INFO: renamed from: androidx.media3.common.s1 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2507s1 {
    static {
        SimpleBasePlayer.PositionSupplier positionSupplier = SimpleBasePlayer.PositionSupplier.f39365a;
    }

    /* JADX INFO: renamed from: a */
    public static SimpleBasePlayer.PositionSupplier m32610a(final long j3) {
        return new SimpleBasePlayer.PositionSupplier() { // from class: androidx.media3.common.r1
            @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
            public final long get() {
                return AbstractC2507s1.m32612c(j3);
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static SimpleBasePlayer.PositionSupplier m32611b(final long j3, final float f3) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        return new SimpleBasePlayer.PositionSupplier() { // from class: androidx.media3.common.q1
            @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
            public final long get() {
                return AbstractC2507s1.m32613d(j3, jElapsedRealtime, f3);
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ long m32612c(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ long m32613d(long j3, long j4, float f3) {
        return j3 + ((long) ((SystemClock.elapsedRealtime() - j4) * f3));
    }
}

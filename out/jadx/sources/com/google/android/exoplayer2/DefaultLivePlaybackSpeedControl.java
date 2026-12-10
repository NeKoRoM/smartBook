package com.google.android.exoplayer2;

import android.os.SystemClock;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Longs;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class DefaultLivePlaybackSpeedControl implements LivePlaybackSpeedControl {

    /* JADX INFO: renamed from: a */
    private final float f73347a;

    /* JADX INFO: renamed from: b */
    private final float f73348b;

    /* JADX INFO: renamed from: c */
    private final long f73349c;

    /* JADX INFO: renamed from: d */
    private final float f73350d;

    /* JADX INFO: renamed from: e */
    private final long f73351e;

    /* JADX INFO: renamed from: f */
    private final long f73352f;

    /* JADX INFO: renamed from: g */
    private final float f73353g;

    /* JADX INFO: renamed from: h */
    private long f73354h;

    /* JADX INFO: renamed from: i */
    private long f73355i;

    /* JADX INFO: renamed from: j */
    private long f73356j;

    /* JADX INFO: renamed from: k */
    private long f73357k;

    /* JADX INFO: renamed from: l */
    private long f73358l;

    /* JADX INFO: renamed from: m */
    private long f73359m;

    /* JADX INFO: renamed from: n */
    private float f73360n;

    /* JADX INFO: renamed from: o */
    private float f73361o;

    /* JADX INFO: renamed from: p */
    private float f73362p;

    /* JADX INFO: renamed from: q */
    private long f73363q;

    /* JADX INFO: renamed from: r */
    private long f73364r;

    /* JADX INFO: renamed from: s */
    private long f73365s;

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Builder {
    }

    /* JADX INFO: renamed from: f */
    private void m67230f(long j3) {
        long j4 = this.f73364r + (this.f73365s * 3);
        if (this.f73359m > j4) {
            float fM73960B0 = Util.m73960B0(this.f73349c);
            this.f73359m = Longs.m81735h(j4, this.f73356j, this.f73359m - (((long) ((this.f73362p - 1.0f) * fM73960B0)) + ((long) ((this.f73360n - 1.0f) * fM73960B0))));
            return;
        }
        long jM74052r = Util.m74052r(j3 - ((long) (Math.max(0.0f, this.f73362p - 1.0f) / this.f73350d)), this.f73359m, j4);
        this.f73359m = jM74052r;
        long j5 = this.f73358l;
        if (j5 == C16907C.TIME_UNSET || jM74052r <= j5) {
            return;
        }
        this.f73359m = j5;
    }

    /* JADX INFO: renamed from: g */
    private void m67231g() {
        long j3 = this.f73354h;
        if (j3 != C16907C.TIME_UNSET) {
            long j4 = this.f73355i;
            if (j4 != C16907C.TIME_UNSET) {
                j3 = j4;
            }
            long j5 = this.f73357k;
            if (j5 != C16907C.TIME_UNSET && j3 < j5) {
                j3 = j5;
            }
            long j6 = this.f73358l;
            if (j6 != C16907C.TIME_UNSET && j3 > j6) {
                j3 = j6;
            }
        } else {
            j3 = -9223372036854775807L;
        }
        if (this.f73356j == j3) {
            return;
        }
        this.f73356j = j3;
        this.f73359m = j3;
        this.f73364r = C16907C.TIME_UNSET;
        this.f73365s = C16907C.TIME_UNSET;
        this.f73363q = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: h */
    private static long m67232h(long j3, long j4, float f3) {
        return (long) ((j3 * f3) + ((1.0f - f3) * j4));
    }

    /* JADX INFO: renamed from: i */
    private void m67233i(long j3, long j4) {
        long j5 = j3 - j4;
        long j6 = this.f73364r;
        if (j6 == C16907C.TIME_UNSET) {
            this.f73364r = j5;
            this.f73365s = 0L;
        } else {
            long jMax = Math.max(j5, m67232h(j6, j5, this.f73353g));
            this.f73364r = jMax;
            this.f73365s = m67232h(this.f73365s, Math.abs(j5 - jMax), this.f73353g);
        }
    }

    @Override // com.google.android.exoplayer2.LivePlaybackSpeedControl
    /* JADX INFO: renamed from: a */
    public float mo67234a(long j3, long j4) {
        if (this.f73354h == C16907C.TIME_UNSET) {
            return 1.0f;
        }
        m67233i(j3, j4);
        if (this.f73363q != C16907C.TIME_UNSET && SystemClock.elapsedRealtime() - this.f73363q < this.f73349c) {
            return this.f73362p;
        }
        this.f73363q = SystemClock.elapsedRealtime();
        m67230f(j3);
        long j5 = j3 - this.f73359m;
        if (Math.abs(j5) < this.f73351e) {
            this.f73362p = 1.0f;
        } else {
            this.f73362p = Util.m74048p((this.f73350d * j5) + 1.0f, this.f73361o, this.f73360n);
        }
        return this.f73362p;
    }

    @Override // com.google.android.exoplayer2.LivePlaybackSpeedControl
    /* JADX INFO: renamed from: b */
    public long mo67235b() {
        return this.f73359m;
    }

    @Override // com.google.android.exoplayer2.LivePlaybackSpeedControl
    /* JADX INFO: renamed from: c */
    public void mo67236c() {
        long j3 = this.f73359m;
        if (j3 == C16907C.TIME_UNSET) {
            return;
        }
        long j4 = j3 + this.f73352f;
        this.f73359m = j4;
        long j5 = this.f73358l;
        if (j5 != C16907C.TIME_UNSET && j4 > j5) {
            this.f73359m = j5;
        }
        this.f73363q = C16907C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.LivePlaybackSpeedControl
    /* JADX INFO: renamed from: d */
    public void mo67237d(long j3) {
        this.f73355i = j3;
        m67231g();
    }

    @Override // com.google.android.exoplayer2.LivePlaybackSpeedControl
    /* JADX INFO: renamed from: e */
    public void mo67238e(MediaItem.LiveConfiguration liveConfiguration) {
        this.f73354h = Util.m73960B0(liveConfiguration.f73740b);
        this.f73357k = Util.m73960B0(liveConfiguration.f73741c);
        this.f73358l = Util.m73960B0(liveConfiguration.f73742d);
        float f3 = liveConfiguration.f73743f;
        if (f3 == -3.4028235E38f) {
            f3 = this.f73347a;
        }
        this.f73361o = f3;
        float f4 = liveConfiguration.f73744g;
        if (f4 == -3.4028235E38f) {
            f4 = this.f73348b;
        }
        this.f73360n = f4;
        if (f3 == 1.0f && f4 == 1.0f) {
            this.f73354h = C16907C.TIME_UNSET;
        }
        m67231g();
    }
}

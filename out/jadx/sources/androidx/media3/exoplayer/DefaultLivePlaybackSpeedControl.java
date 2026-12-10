package androidx.media3.exoplayer;

import android.os.SystemClock;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.primitives.Longs;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class DefaultLivePlaybackSpeedControl implements LivePlaybackSpeedControl {

    /* JADX INFO: renamed from: a */
    private final float f40414a;

    /* JADX INFO: renamed from: b */
    private final float f40415b;

    /* JADX INFO: renamed from: c */
    private final long f40416c;

    /* JADX INFO: renamed from: d */
    private final float f40417d;

    /* JADX INFO: renamed from: e */
    private final long f40418e;

    /* JADX INFO: renamed from: f */
    private final long f40419f;

    /* JADX INFO: renamed from: g */
    private final float f40420g;

    /* JADX INFO: renamed from: h */
    private long f40421h;

    /* JADX INFO: renamed from: i */
    private long f40422i;

    /* JADX INFO: renamed from: j */
    private long f40423j;

    /* JADX INFO: renamed from: k */
    private long f40424k;

    /* JADX INFO: renamed from: l */
    private long f40425l;

    /* JADX INFO: renamed from: m */
    private long f40426m;

    /* JADX INFO: renamed from: n */
    private float f40427n;

    /* JADX INFO: renamed from: o */
    private float f40428o;

    /* JADX INFO: renamed from: p */
    private float f40429p;

    /* JADX INFO: renamed from: q */
    private long f40430q;

    /* JADX INFO: renamed from: r */
    private long f40431r;

    /* JADX INFO: renamed from: s */
    private long f40432s;

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private float f40433a = 0.97f;

        /* JADX INFO: renamed from: b */
        private float f40434b = 1.03f;

        /* JADX INFO: renamed from: c */
        private long f40435c = 1000;

        /* JADX INFO: renamed from: d */
        private float f40436d = 1.0E-7f;

        /* JADX INFO: renamed from: e */
        private long f40437e = Util.m32936G0(20);

        /* JADX INFO: renamed from: f */
        private long f40438f = Util.m32936G0(500);

        /* JADX INFO: renamed from: g */
        private float f40439g = 0.999f;

        /* JADX INFO: renamed from: a */
        public DefaultLivePlaybackSpeedControl m33475a() {
            return new DefaultLivePlaybackSpeedControl(this.f40433a, this.f40434b, this.f40435c, this.f40436d, this.f40437e, this.f40438f, this.f40439g);
        }
    }

    private DefaultLivePlaybackSpeedControl(float f3, float f4, long j3, float f5, long j4, long j5, float f6) {
        this.f40414a = f3;
        this.f40415b = f4;
        this.f40416c = j3;
        this.f40417d = f5;
        this.f40418e = j4;
        this.f40419f = j5;
        this.f40420g = f6;
        this.f40421h = C16907C.TIME_UNSET;
        this.f40422i = C16907C.TIME_UNSET;
        this.f40424k = C16907C.TIME_UNSET;
        this.f40425l = C16907C.TIME_UNSET;
        this.f40428o = f3;
        this.f40427n = f4;
        this.f40429p = 1.0f;
        this.f40430q = C16907C.TIME_UNSET;
        this.f40423j = C16907C.TIME_UNSET;
        this.f40426m = C16907C.TIME_UNSET;
        this.f40431r = C16907C.TIME_UNSET;
        this.f40432s = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: f */
    private void m33466f(long j3) {
        long j4 = this.f40431r + (this.f40432s * 3);
        if (this.f40426m > j4) {
            float fM32936G0 = Util.m32936G0(this.f40416c);
            this.f40426m = Longs.m81735h(j4, this.f40423j, this.f40426m - (((long) ((this.f40429p - 1.0f) * fM32936G0)) + ((long) ((this.f40427n - 1.0f) * fM32936G0))));
            return;
        }
        long jM33022q = Util.m33022q(j3 - ((long) (Math.max(0.0f, this.f40429p - 1.0f) / this.f40417d)), this.f40426m, j4);
        this.f40426m = jM33022q;
        long j5 = this.f40425l;
        if (j5 == C16907C.TIME_UNSET || jM33022q <= j5) {
            return;
        }
        this.f40426m = j5;
    }

    /* JADX INFO: renamed from: g */
    private void m33467g() {
        long j3;
        long j4 = this.f40421h;
        if (j4 != C16907C.TIME_UNSET) {
            j3 = this.f40422i;
            if (j3 == C16907C.TIME_UNSET) {
                long j5 = this.f40424k;
                if (j5 != C16907C.TIME_UNSET && j4 < j5) {
                    j4 = j5;
                }
                j3 = this.f40425l;
                if (j3 == C16907C.TIME_UNSET || j4 <= j3) {
                    j3 = j4;
                }
            }
        } else {
            j3 = -9223372036854775807L;
        }
        if (this.f40423j == j3) {
            return;
        }
        this.f40423j = j3;
        this.f40426m = j3;
        this.f40431r = C16907C.TIME_UNSET;
        this.f40432s = C16907C.TIME_UNSET;
        this.f40430q = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: h */
    private static long m33468h(long j3, long j4, float f3) {
        return (long) ((j3 * f3) + ((1.0f - f3) * j4));
    }

    /* JADX INFO: renamed from: i */
    private void m33469i(long j3, long j4) {
        long j5 = j3 - j4;
        long j6 = this.f40431r;
        if (j6 == C16907C.TIME_UNSET) {
            this.f40431r = j5;
            this.f40432s = 0L;
        } else {
            long jMax = Math.max(j5, m33468h(j6, j5, this.f40420g));
            this.f40431r = jMax;
            this.f40432s = m33468h(this.f40432s, Math.abs(j5 - jMax), this.f40420g);
        }
    }

    @Override // androidx.media3.exoplayer.LivePlaybackSpeedControl
    /* JADX INFO: renamed from: a */
    public float mo33470a(long j3, long j4) {
        if (this.f40421h == C16907C.TIME_UNSET) {
            return 1.0f;
        }
        m33469i(j3, j4);
        if (this.f40430q != C16907C.TIME_UNSET && SystemClock.elapsedRealtime() - this.f40430q < this.f40416c) {
            return this.f40429p;
        }
        this.f40430q = SystemClock.elapsedRealtime();
        m33466f(j3);
        long j5 = j3 - this.f40426m;
        if (Math.abs(j5) < this.f40418e) {
            this.f40429p = 1.0f;
        } else {
            this.f40429p = Util.m33017o((this.f40417d * j5) + 1.0f, this.f40428o, this.f40427n);
        }
        return this.f40429p;
    }

    @Override // androidx.media3.exoplayer.LivePlaybackSpeedControl
    /* JADX INFO: renamed from: b */
    public long mo33471b() {
        return this.f40426m;
    }

    @Override // androidx.media3.exoplayer.LivePlaybackSpeedControl
    /* JADX INFO: renamed from: c */
    public void mo33472c() {
        long j3 = this.f40426m;
        if (j3 == C16907C.TIME_UNSET) {
            return;
        }
        long j4 = j3 + this.f40419f;
        this.f40426m = j4;
        long j5 = this.f40425l;
        if (j5 != C16907C.TIME_UNSET && j4 > j5) {
            this.f40426m = j5;
        }
        this.f40430q = C16907C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.LivePlaybackSpeedControl
    /* JADX INFO: renamed from: d */
    public void mo33473d(long j3) {
        this.f40422i = j3;
        m33467g();
    }

    @Override // androidx.media3.exoplayer.LivePlaybackSpeedControl
    /* JADX INFO: renamed from: e */
    public void mo33474e(MediaItem.LiveConfiguration liveConfiguration) {
        this.f40421h = Util.m32936G0(liveConfiguration.f39107b);
        this.f40424k = Util.m32936G0(liveConfiguration.f39108c);
        this.f40425l = Util.m32936G0(liveConfiguration.f39109d);
        float f3 = liveConfiguration.f39110f;
        if (f3 == -3.4028235E38f) {
            f3 = this.f40414a;
        }
        this.f40428o = f3;
        float f4 = liveConfiguration.f39111g;
        if (f4 == -3.4028235E38f) {
            f4 = this.f40415b;
        }
        this.f40427n = f4;
        if (f3 == 1.0f && f4 == 1.0f) {
            this.f40421h = C16907C.TIME_UNSET;
        }
        m33467g();
    }
}

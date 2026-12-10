package com.yandex.mobile.ads.impl;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cg */
/* JADX INFO: loaded from: classes2.dex */
final class C21407cg {

    /* JADX INFO: renamed from: A */
    private long f150965A;

    /* JADX INFO: renamed from: B */
    private long f150966B;

    /* JADX INFO: renamed from: C */
    private long f150967C;

    /* JADX INFO: renamed from: D */
    private boolean f150968D;

    /* JADX INFO: renamed from: E */
    private long f150969E;

    /* JADX INFO: renamed from: F */
    private long f150970F;

    /* JADX INFO: renamed from: a */
    private final a f150971a;

    /* JADX INFO: renamed from: b */
    private final long[] f150972b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private AudioTrack f150973c;

    /* JADX INFO: renamed from: d */
    private int f150974d;

    /* JADX INFO: renamed from: e */
    private int f150975e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private C21339bg f150976f;

    /* JADX INFO: renamed from: g */
    private int f150977g;

    /* JADX INFO: renamed from: h */
    private boolean f150978h;

    /* JADX INFO: renamed from: i */
    private long f150979i;

    /* JADX INFO: renamed from: j */
    private float f150980j;

    /* JADX INFO: renamed from: k */
    private boolean f150981k;

    /* JADX INFO: renamed from: l */
    private long f150982l;

    /* JADX INFO: renamed from: m */
    private long f150983m;

    /* JADX INFO: renamed from: n */
    @Nullable
    private Method f150984n;

    /* JADX INFO: renamed from: o */
    private long f150985o;

    /* JADX INFO: renamed from: p */
    private boolean f150986p;

    /* JADX INFO: renamed from: q */
    private boolean f150987q;

    /* JADX INFO: renamed from: r */
    private long f150988r;

    /* JADX INFO: renamed from: s */
    private long f150989s;

    /* JADX INFO: renamed from: t */
    private long f150990t;

    /* JADX INFO: renamed from: u */
    private long f150991u;

    /* JADX INFO: renamed from: v */
    private int f150992v;

    /* JADX INFO: renamed from: w */
    private int f150993w;

    /* JADX INFO: renamed from: x */
    private long f150994x;

    /* JADX INFO: renamed from: y */
    private long f150995y;

    /* JADX INFO: renamed from: z */
    private long f150996z;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cg$a */
    /* JADX INFO: loaded from: classes14.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo134914a(int i3, long j3);

        /* JADX INFO: renamed from: a */
        void mo134915a(long j3);

        /* JADX INFO: renamed from: a */
        void mo134916a(long j3, long j4, long j5, long j6);

        /* JADX INFO: renamed from: b */
        void mo134917b(long j3);

        /* JADX INFO: renamed from: b */
        void mo134918b(long j3, long j4, long j5, long j6);
    }

    public C21407cg(a aVar) {
        this.f150971a = (a) C21988le.m138527a(aVar);
        if (u12.f159069a >= 18) {
            try {
                this.f150984n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f150972b = new long[10];
    }

    /* JADX INFO: renamed from: a */
    private long m134900a() {
        AudioTrack audioTrack = this.f150973c;
        audioTrack.getClass();
        if (this.f150994x != C16907C.TIME_UNSET) {
            return Math.min(this.f150965A, this.f150996z + ((((SystemClock.elapsedRealtime() * 1000) - this.f150994x) * ((long) this.f150977g)) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f150978h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f150991u = this.f150989s;
            }
            playbackHeadPosition += this.f150991u;
        }
        if (u12.f159069a <= 29) {
            if (playbackHeadPosition == 0 && this.f150989s > 0 && playState == 3) {
                if (this.f150995y == C16907C.TIME_UNSET) {
                    this.f150995y = SystemClock.elapsedRealtime();
                }
                return this.f150989s;
            }
            this.f150995y = C16907C.TIME_UNSET;
        }
        if (this.f150989s > playbackHeadPosition) {
            this.f150990t++;
        }
        this.f150989s = playbackHeadPosition;
        return playbackHeadPosition + (this.f150990t << 32);
    }

    /* JADX INFO: renamed from: a */
    private long m134901a(long j3) {
        return (j3 * 1000000) / ((long) this.f150977g);
    }

    /* JADX INFO: renamed from: a */
    public final long m134902a(boolean z2) {
        long jM134901a;
        Method method;
        AudioTrack audioTrack = this.f150973c;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 3) {
            long jM134901a2 = m134901a(m134900a());
            if (jM134901a2 != 0) {
                long jNanoTime = System.nanoTime() / 1000;
                if (jNanoTime - this.f150983m >= 30000) {
                    long[] jArr = this.f150972b;
                    int i3 = this.f150992v;
                    jArr[i3] = jM134901a2 - jNanoTime;
                    this.f150992v = (i3 + 1) % 10;
                    int i4 = this.f150993w;
                    if (i4 < 10) {
                        this.f150993w = i4 + 1;
                    }
                    this.f150983m = jNanoTime;
                    this.f150982l = 0L;
                    int i5 = 0;
                    while (true) {
                        int i6 = this.f150993w;
                        if (i5 >= i6) {
                            break;
                        }
                        this.f150982l = (this.f150972b[i5] / ((long) i6)) + this.f150982l;
                        i5++;
                    }
                }
                if (!this.f150978h) {
                    C21339bg c21339bg = this.f150976f;
                    c21339bg.getClass();
                    if (c21339bg.m134410a(jNanoTime)) {
                        long jM134412c = c21339bg.m134412c();
                        long jM134411b = c21339bg.m134411b();
                        if (Math.abs(jM134412c - jNanoTime) > 5000000) {
                            this.f150971a.mo134918b(jM134411b, jM134412c, jNanoTime, jM134901a2);
                            c21339bg.m134414e();
                        } else if (Math.abs(m134901a(jM134411b) - jM134901a2) > 5000000) {
                            this.f150971a.mo134916a(jM134411b, jM134412c, jNanoTime, jM134901a2);
                            c21339bg.m134414e();
                        } else {
                            c21339bg.m134409a();
                        }
                    }
                    if (this.f150987q && (method = this.f150984n) != null && jNanoTime - this.f150988r >= 500000) {
                        try {
                            AudioTrack audioTrack2 = this.f150973c;
                            audioTrack2.getClass();
                            Integer num = (Integer) method.invoke(audioTrack2, null);
                            int i7 = u12.f159069a;
                            long jIntValue = (((long) num.intValue()) * 1000) - this.f150979i;
                            this.f150985o = jIntValue;
                            long jMax = Math.max(jIntValue, 0L);
                            this.f150985o = jMax;
                            if (jMax > 5000000) {
                                this.f150971a.mo134917b(jMax);
                                this.f150985o = 0L;
                            }
                        } catch (Exception unused) {
                            this.f150984n = null;
                        }
                        this.f150988r = jNanoTime;
                    }
                }
            }
        }
        long jNanoTime2 = System.nanoTime() / 1000;
        C21339bg c21339bg2 = this.f150976f;
        c21339bg2.getClass();
        boolean zM134413d = c21339bg2.m134413d();
        if (zM134413d) {
            long jM134901a3 = m134901a(c21339bg2.m134411b());
            long jM134412c2 = jNanoTime2 - c21339bg2.m134412c();
            float f3 = this.f150980j;
            int i8 = u12.f159069a;
            if (f3 != 1.0f) {
                jM134412c2 = Math.round(jM134412c2 * ((double) f3));
            }
            jM134901a = jM134412c2 + jM134901a3;
        } else {
            jM134901a = this.f150993w == 0 ? m134901a(m134900a()) : this.f150982l + jNanoTime2;
            if (!z2) {
                jM134901a = Math.max(0L, jM134901a - this.f150985o);
            }
        }
        if (this.f150968D != zM134413d) {
            this.f150970F = this.f150967C;
            this.f150969E = this.f150966B;
        }
        long j3 = jNanoTime2 - this.f150970F;
        if (j3 < 1000000) {
            long j4 = this.f150969E;
            float f4 = this.f150980j;
            int i9 = u12.f159069a;
            long jRound = f4 == 1.0f ? j3 : Math.round(j3 * ((double) f4));
            long j5 = (j3 * 1000) / 1000000;
            jM134901a = (((1000 - j5) * (jRound + j4)) + (jM134901a * j5)) / 1000;
        }
        if (!this.f150981k) {
            long j6 = this.f150966B;
            if (jM134901a > j6) {
                this.f150981k = true;
                long jM141309b = u12.m141309b(jM134901a - j6);
                float f5 = this.f150980j;
                if (f5 != 1.0f) {
                    jM141309b = Math.round(jM141309b / ((double) f5));
                }
                this.f150971a.mo134915a(System.currentTimeMillis() - u12.m141309b(jM141309b));
            }
        }
        this.f150967C = jNanoTime2;
        this.f150966B = jM134901a;
        this.f150968D = zM134413d;
        return jM134901a;
    }

    /* JADX INFO: renamed from: a */
    public final void m134903a(float f3) {
        this.f150980j = f3;
        C21339bg c21339bg = this.f150976f;
        if (c21339bg != null) {
            c21339bg.m134415f();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134904a(AudioTrack audioTrack, boolean z2, int i3, int i4, int i5) {
        this.f150973c = audioTrack;
        this.f150974d = i4;
        this.f150975e = i5;
        this.f150976f = new C21339bg(audioTrack);
        this.f150977g = audioTrack.getSampleRate();
        this.f150978h = z2 && u12.f159069a < 23 && (i3 == 5 || i3 == 6);
        boolean zM141324e = u12.m141324e(i3);
        this.f150987q = zM141324e;
        this.f150979i = zM141324e ? m134901a(i5 / i4) : -9223372036854775807L;
        this.f150989s = 0L;
        this.f150990t = 0L;
        this.f150991u = 0L;
        this.f150986p = false;
        this.f150994x = C16907C.TIME_UNSET;
        this.f150995y = C16907C.TIME_UNSET;
        this.f150988r = 0L;
        this.f150985o = 0L;
        this.f150980j = 1.0f;
    }

    /* JADX INFO: renamed from: b */
    public final int m134905b(long j3) {
        return this.f150975e - ((int) (j3 - (m134900a() * ((long) this.f150974d))));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m134906b() {
        AudioTrack audioTrack = this.f150973c;
        audioTrack.getClass();
        return audioTrack.getPlayState() == 3;
    }

    /* JADX INFO: renamed from: c */
    public final void m134907c(long j3) {
        this.f150996z = m134900a();
        this.f150994x = SystemClock.elapsedRealtime() * 1000;
        this.f150965A = j3;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m134908c() {
        this.f150982l = 0L;
        this.f150993w = 0;
        this.f150992v = 0;
        this.f150983m = 0L;
        this.f150967C = 0L;
        this.f150970F = 0L;
        this.f150981k = false;
        if (this.f150994x != C16907C.TIME_UNSET) {
            return false;
        }
        C21339bg c21339bg = this.f150976f;
        c21339bg.getClass();
        c21339bg.m134415f();
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m134909d() {
        this.f150982l = 0L;
        this.f150993w = 0;
        this.f150992v = 0;
        this.f150983m = 0L;
        this.f150967C = 0L;
        this.f150970F = 0L;
        this.f150981k = false;
        this.f150973c = null;
        this.f150976f = null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m134910d(long j3) {
        if (j3 <= m134900a()) {
            if (this.f150978h) {
                AudioTrack audioTrack = this.f150973c;
                audioTrack.getClass();
                if (audioTrack.getPlayState() != 2 || m134900a() != 0) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m134911e() {
        C21339bg c21339bg = this.f150976f;
        c21339bg.getClass();
        c21339bg.m134415f();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m134912e(long j3) {
        return this.f150995y != C16907C.TIME_UNSET && j3 > 0 && SystemClock.elapsedRealtime() - this.f150995y >= 200;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m134913f(long j3) {
        AudioTrack audioTrack = this.f150973c;
        audioTrack.getClass();
        int playState = audioTrack.getPlayState();
        if (this.f150978h) {
            if (playState == 2) {
                this.f150986p = false;
                return false;
            }
            if (playState == 1 && m134900a() == 0) {
                return false;
            }
        }
        boolean z2 = this.f150986p;
        boolean zM134910d = m134910d(j3);
        this.f150986p = zM134910d;
        if (z2 && !zM134910d && playState != 1) {
            this.f150971a.mo134914a(this.f150975e, u12.m141309b(this.f150979i));
        }
        return true;
    }
}

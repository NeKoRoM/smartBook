package com.applovin.impl;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.applovin.impl.u1 */
/* JADX INFO: loaded from: classes8.dex */
final class C5153u1 {

    /* JADX INFO: renamed from: A */
    private long f59346A;

    /* JADX INFO: renamed from: B */
    private long f59347B;

    /* JADX INFO: renamed from: C */
    private long f59348C;

    /* JADX INFO: renamed from: D */
    private boolean f59349D;

    /* JADX INFO: renamed from: E */
    private long f59350E;

    /* JADX INFO: renamed from: F */
    private long f59351F;

    /* JADX INFO: renamed from: a */
    private final a f59352a;

    /* JADX INFO: renamed from: b */
    private final long[] f59353b;

    /* JADX INFO: renamed from: c */
    private AudioTrack f59354c;

    /* JADX INFO: renamed from: d */
    private int f59355d;

    /* JADX INFO: renamed from: e */
    private int f59356e;

    /* JADX INFO: renamed from: f */
    private C5116t1 f59357f;

    /* JADX INFO: renamed from: g */
    private int f59358g;

    /* JADX INFO: renamed from: h */
    private boolean f59359h;

    /* JADX INFO: renamed from: i */
    private long f59360i;

    /* JADX INFO: renamed from: j */
    private float f59361j;

    /* JADX INFO: renamed from: k */
    private boolean f59362k;

    /* JADX INFO: renamed from: l */
    private long f59363l;

    /* JADX INFO: renamed from: m */
    private long f59364m;

    /* JADX INFO: renamed from: n */
    private Method f59365n;

    /* JADX INFO: renamed from: o */
    private long f59366o;

    /* JADX INFO: renamed from: p */
    private boolean f59367p;

    /* JADX INFO: renamed from: q */
    private boolean f59368q;

    /* JADX INFO: renamed from: r */
    private long f59369r;

    /* JADX INFO: renamed from: s */
    private long f59370s;

    /* JADX INFO: renamed from: t */
    private long f59371t;

    /* JADX INFO: renamed from: u */
    private long f59372u;

    /* JADX INFO: renamed from: v */
    private int f59373v;

    /* JADX INFO: renamed from: w */
    private int f59374w;

    /* JADX INFO: renamed from: x */
    private long f59375x;

    /* JADX INFO: renamed from: y */
    private long f59376y;

    /* JADX INFO: renamed from: z */
    private long f59377z;

    /* JADX INFO: renamed from: com.applovin.impl.u1$a */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo51176a(int i3, long j3);

        /* JADX INFO: renamed from: a */
        void mo51177a(long j3);

        /* JADX INFO: renamed from: a */
        void mo51178a(long j3, long j4, long j5, long j6);

        /* JADX INFO: renamed from: b */
        void mo51179b(long j3);

        /* JADX INFO: renamed from: b */
        void mo51180b(long j3, long j4, long j5, long j6);
    }

    public C5153u1(a aVar) {
        this.f59352a = (a) AbstractC4198b1.m46363a(aVar);
        if (AbstractC5288xp.f60487a >= 18) {
            try {
                this.f59365n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f59353b = new long[10];
    }

    /* JADX INFO: renamed from: a */
    private long m52770a(long j3) {
        return (j3 * 1000000) / ((long) this.f59358g);
    }

    /* JADX INFO: renamed from: a */
    private void m52771a(long j3, long j4) {
        C5116t1 c5116t1 = (C5116t1) AbstractC4198b1.m46363a(this.f59357f);
        if (c5116t1.m52548a(j3)) {
            long jM52550c = c5116t1.m52550c();
            long jM52549b = c5116t1.m52549b();
            if (Math.abs(jM52550c - j3) > 5000000) {
                this.f59352a.mo51180b(jM52549b, jM52550c, j3, j4);
                c5116t1.m52552e();
            } else if (Math.abs(m52770a(jM52549b) - j4) <= 5000000) {
                c5116t1.m52547a();
            } else {
                this.f59352a.mo51178a(jM52549b, jM52550c, j3, j4);
                c5116t1.m52552e();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m52772a() {
        return this.f59359h && ((AudioTrack) AbstractC4198b1.m46363a(this.f59354c)).getPlayState() == 2 && m52774b() == 0;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m52773a(int i3) {
        return AbstractC5288xp.f60487a < 23 && (i3 == 5 || i3 == 6);
    }

    /* JADX INFO: renamed from: b */
    private long m52774b() {
        AudioTrack audioTrack = (AudioTrack) AbstractC4198b1.m46363a(this.f59354c);
        if (this.f59375x != C16907C.TIME_UNSET) {
            return Math.min(this.f59346A, this.f59377z + ((((SystemClock.elapsedRealtime() * 1000) - this.f59375x) * ((long) this.f59358g)) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f59359h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f59372u = this.f59370s;
            }
            playbackHeadPosition += this.f59372u;
        }
        if (AbstractC5288xp.f60487a <= 29) {
            if (playbackHeadPosition == 0 && this.f59370s > 0 && playState == 3) {
                if (this.f59376y == C16907C.TIME_UNSET) {
                    this.f59376y = SystemClock.elapsedRealtime();
                }
                return this.f59370s;
            }
            this.f59376y = C16907C.TIME_UNSET;
        }
        if (this.f59370s > playbackHeadPosition) {
            this.f59371t++;
        }
        this.f59370s = playbackHeadPosition;
        return playbackHeadPosition + (this.f59371t << 32);
    }

    /* JADX INFO: renamed from: c */
    private long m52775c() {
        return m52770a(m52774b());
    }

    /* JADX INFO: renamed from: e */
    private void m52776e() {
        long jM52775c = m52775c();
        if (jM52775c == 0) {
            return;
        }
        long jNanoTime = System.nanoTime() / 1000;
        if (jNanoTime - this.f59364m >= 30000) {
            long[] jArr = this.f59353b;
            int i3 = this.f59373v;
            jArr[i3] = jM52775c - jNanoTime;
            this.f59373v = (i3 + 1) % 10;
            int i4 = this.f59374w;
            if (i4 < 10) {
                this.f59374w = i4 + 1;
            }
            this.f59364m = jNanoTime;
            this.f59363l = 0L;
            int i5 = 0;
            while (true) {
                int i6 = this.f59374w;
                if (i5 >= i6) {
                    break;
                }
                this.f59363l += this.f59353b[i5] / ((long) i6);
                i5++;
            }
        }
        if (this.f59359h) {
            return;
        }
        m52771a(jNanoTime, jM52775c);
        m52778h(jNanoTime);
    }

    /* JADX INFO: renamed from: h */
    private void m52777h() {
        this.f59363l = 0L;
        this.f59374w = 0;
        this.f59373v = 0;
        this.f59364m = 0L;
        this.f59348C = 0L;
        this.f59351F = 0L;
        this.f59362k = false;
    }

    /* JADX INFO: renamed from: h */
    private void m52778h(long j3) {
        Method method;
        if (!this.f59368q || (method = this.f59365n) == null || j3 - this.f59369r < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) AbstractC5288xp.m53932a((Integer) method.invoke(AbstractC4198b1.m46363a(this.f59354c), null))).intValue()) * 1000) - this.f59360i;
            this.f59366o = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f59366o = jMax;
            if (jMax > 5000000) {
                this.f59352a.mo51179b(jMax);
                this.f59366o = 0L;
            }
        } catch (Exception unused) {
            this.f59365n = null;
        }
        this.f59369r = j3;
    }

    /* JADX INFO: renamed from: a */
    public long m52779a(boolean z2) {
        long jM52775c;
        if (((AudioTrack) AbstractC4198b1.m46363a(this.f59354c)).getPlayState() == 3) {
            m52776e();
        }
        long jNanoTime = System.nanoTime() / 1000;
        C5116t1 c5116t1 = (C5116t1) AbstractC4198b1.m46363a(this.f59357f);
        boolean zM52551d = c5116t1.m52551d();
        if (zM52551d) {
            jM52775c = m52770a(c5116t1.m52549b()) + AbstractC5288xp.m53925a(jNanoTime - c5116t1.m52550c(), this.f59361j);
        } else {
            jM52775c = this.f59374w == 0 ? m52775c() : this.f59363l + jNanoTime;
            if (!z2) {
                jM52775c = Math.max(0L, jM52775c - this.f59366o);
            }
        }
        if (this.f59349D != zM52551d) {
            this.f59351F = this.f59348C;
            this.f59350E = this.f59347B;
        }
        long j3 = jNanoTime - this.f59351F;
        if (j3 < 1000000) {
            long jM53925a = this.f59350E + AbstractC5288xp.m53925a(j3, this.f59361j);
            long j4 = (j3 * 1000) / 1000000;
            jM52775c = ((jM52775c * j4) + ((1000 - j4) * jM53925a)) / 1000;
        }
        if (!this.f59362k) {
            long j5 = this.f59347B;
            if (jM52775c > j5) {
                this.f59362k = true;
                this.f59352a.mo51177a(System.currentTimeMillis() - AbstractC5117t2.m52560b(AbstractC5288xp.m53963b(AbstractC5117t2.m52560b(jM52775c - j5), this.f59361j)));
            }
        }
        this.f59348C = jNanoTime;
        this.f59347B = jM52775c;
        this.f59349D = zM52551d;
        return jM52775c;
    }

    /* JADX INFO: renamed from: a */
    public void m52780a(float f3) {
        this.f59361j = f3;
        C5116t1 c5116t1 = this.f59357f;
        if (c5116t1 != null) {
            c5116t1.m52553f();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52781a(AudioTrack audioTrack, boolean z2, int i3, int i4, int i5) {
        this.f59354c = audioTrack;
        this.f59355d = i4;
        this.f59356e = i5;
        this.f59357f = new C5116t1(audioTrack);
        this.f59358g = audioTrack.getSampleRate();
        this.f59359h = z2 && m52773a(i3);
        boolean zM53994g = AbstractC5288xp.m53994g(i3);
        this.f59368q = zM53994g;
        this.f59360i = zM53994g ? m52770a(i5 / i4) : -9223372036854775807L;
        this.f59370s = 0L;
        this.f59371t = 0L;
        this.f59372u = 0L;
        this.f59367p = false;
        this.f59375x = C16907C.TIME_UNSET;
        this.f59376y = C16907C.TIME_UNSET;
        this.f59369r = 0L;
        this.f59366o = 0L;
        this.f59361j = 1.0f;
    }

    /* JADX INFO: renamed from: b */
    public int m52782b(long j3) {
        return this.f59356e - ((int) (j3 - (m52774b() * ((long) this.f59355d))));
    }

    /* JADX INFO: renamed from: c */
    public long m52783c(long j3) {
        return AbstractC5117t2.m52560b(m52770a(j3 - m52774b()));
    }

    /* JADX INFO: renamed from: d */
    public void m52784d(long j3) {
        this.f59377z = m52774b();
        this.f59375x = SystemClock.elapsedRealtime() * 1000;
        this.f59346A = j3;
    }

    /* JADX INFO: renamed from: d */
    public boolean m52785d() {
        return ((AudioTrack) AbstractC4198b1.m46363a(this.f59354c)).getPlayState() == 3;
    }

    /* JADX INFO: renamed from: e */
    public boolean m52786e(long j3) {
        return j3 > m52774b() || m52772a();
    }

    /* JADX INFO: renamed from: f */
    public boolean m52787f() {
        m52777h();
        if (this.f59375x != C16907C.TIME_UNSET) {
            return false;
        }
        ((C5116t1) AbstractC4198b1.m46363a(this.f59357f)).m52553f();
        return true;
    }

    /* JADX INFO: renamed from: f */
    public boolean m52788f(long j3) {
        return this.f59376y != C16907C.TIME_UNSET && j3 > 0 && SystemClock.elapsedRealtime() - this.f59376y >= 200;
    }

    /* JADX INFO: renamed from: g */
    public void m52789g() {
        m52777h();
        this.f59354c = null;
        this.f59357f = null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m52790g(long j3) {
        int playState = ((AudioTrack) AbstractC4198b1.m46363a(this.f59354c)).getPlayState();
        if (this.f59359h) {
            if (playState == 2) {
                this.f59367p = false;
                return false;
            }
            if (playState == 1 && m52774b() == 0) {
                return false;
            }
        }
        boolean z2 = this.f59367p;
        boolean zM52786e = m52786e(j3);
        this.f59367p = zM52786e;
        if (z2 && !zM52786e && playState != 1) {
            this.f59352a.mo51176a(this.f59356e, AbstractC5117t2.m52560b(this.f59360i));
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public void m52791i() {
        ((C5116t1) AbstractC4198b1.m46363a(this.f59357f)).m52553f();
    }
}

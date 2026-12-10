package androidx.media3.exoplayer.audio;

import android.media.AudioTrack;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
final class AudioTrackPositionTracker {

    /* JADX INFO: renamed from: A */
    private long f41240A;

    /* JADX INFO: renamed from: B */
    private long f41241B;

    /* JADX INFO: renamed from: C */
    private long f41242C;

    /* JADX INFO: renamed from: D */
    private long f41243D;

    /* JADX INFO: renamed from: E */
    private boolean f41244E;

    /* JADX INFO: renamed from: F */
    private long f41245F;

    /* JADX INFO: renamed from: G */
    private long f41246G;

    /* JADX INFO: renamed from: H */
    private boolean f41247H;

    /* JADX INFO: renamed from: I */
    private long f41248I;

    /* JADX INFO: renamed from: J */
    private Clock f41249J;

    /* JADX INFO: renamed from: a */
    private final Listener f41250a;

    /* JADX INFO: renamed from: b */
    private final long[] f41251b;

    /* JADX INFO: renamed from: c */
    private AudioTrack f41252c;

    /* JADX INFO: renamed from: d */
    private int f41253d;

    /* JADX INFO: renamed from: e */
    private int f41254e;

    /* JADX INFO: renamed from: f */
    private AudioTimestampPoller f41255f;

    /* JADX INFO: renamed from: g */
    private int f41256g;

    /* JADX INFO: renamed from: h */
    private boolean f41257h;

    /* JADX INFO: renamed from: i */
    private long f41258i;

    /* JADX INFO: renamed from: j */
    private float f41259j;

    /* JADX INFO: renamed from: k */
    private boolean f41260k;

    /* JADX INFO: renamed from: l */
    private long f41261l;

    /* JADX INFO: renamed from: m */
    private long f41262m;

    /* JADX INFO: renamed from: n */
    private Method f41263n;

    /* JADX INFO: renamed from: o */
    private long f41264o;

    /* JADX INFO: renamed from: p */
    private boolean f41265p;

    /* JADX INFO: renamed from: q */
    private boolean f41266q;

    /* JADX INFO: renamed from: r */
    private long f41267r;

    /* JADX INFO: renamed from: s */
    private long f41268s;

    /* JADX INFO: renamed from: t */
    private long f41269t;

    /* JADX INFO: renamed from: u */
    private long f41270u;

    /* JADX INFO: renamed from: v */
    private long f41271v;

    /* JADX INFO: renamed from: w */
    private int f41272w;

    /* JADX INFO: renamed from: x */
    private int f41273x;

    /* JADX INFO: renamed from: y */
    private long f41274y;

    /* JADX INFO: renamed from: z */
    private long f41275z;

    public interface Listener {
        /* JADX INFO: renamed from: b */
        void mo34648b(long j3);

        void onInvalidLatency(long j3);

        void onPositionFramesMismatch(long j3, long j4, long j5, long j6);

        void onSystemTimeUsMismatch(long j3, long j4, long j5, long j6);

        void onUnderrun(int i3, long j3);
    }

    public AudioTrackPositionTracker(Listener listener) {
        this.f41250a = (Listener) Assertions.m32644e(listener);
        if (Util.f39943a >= 18) {
            try {
                this.f41263n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f41251b = new long[10];
        this.f41249J = Clock.f39840a;
    }

    /* JADX INFO: renamed from: b */
    private boolean m34625b() {
        return this.f41257h && ((AudioTrack) Assertions.m32644e(this.f41252c)).getPlayState() == 2 && m34626e() == 0;
    }

    /* JADX INFO: renamed from: e */
    private long m34626e() {
        long jElapsedRealtime = this.f41249J.elapsedRealtime();
        if (this.f41274y != C16907C.TIME_UNSET) {
            if (((AudioTrack) Assertions.m32644e(this.f41252c)).getPlayState() == 2) {
                return this.f41240A;
            }
            return Math.min(this.f41241B, this.f41240A + Util.m32925B(Util.m32979b0(Util.m32936G0(jElapsedRealtime) - this.f41274y, this.f41259j), this.f41256g));
        }
        if (jElapsedRealtime - this.f41268s >= 5) {
            m34633w(jElapsedRealtime);
            this.f41268s = jElapsedRealtime;
        }
        return this.f41269t + this.f41248I + (this.f41270u << 32);
    }

    /* JADX INFO: renamed from: f */
    private long m34627f() {
        return Util.m32958R0(m34626e(), this.f41256g);
    }

    /* JADX INFO: renamed from: l */
    private void m34628l(long j3) {
        AudioTimestampPoller audioTimestampPoller = (AudioTimestampPoller) Assertions.m32644e(this.f41255f);
        if (audioTimestampPoller.m34619e(j3)) {
            long jM34617c = audioTimestampPoller.m34617c();
            long jM34616b = audioTimestampPoller.m34616b();
            long jM34627f = m34627f();
            if (Math.abs(jM34617c - j3) > 5000000) {
                this.f41250a.onSystemTimeUsMismatch(jM34616b, jM34617c, j3, jM34627f);
                audioTimestampPoller.m34620f();
            } else if (Math.abs(Util.m32958R0(jM34616b, this.f41256g) - jM34627f) <= 5000000) {
                audioTimestampPoller.m34615a();
            } else {
                this.f41250a.onPositionFramesMismatch(jM34616b, jM34617c, j3, jM34627f);
                audioTimestampPoller.m34620f();
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private void m34629m() {
        long jNanoTime = this.f41249J.nanoTime() / 1000;
        if (jNanoTime - this.f41262m >= 30000) {
            long jM34627f = m34627f();
            if (jM34627f != 0) {
                this.f41251b[this.f41272w] = Util.m32994g0(jM34627f, this.f41259j) - jNanoTime;
                this.f41272w = (this.f41272w + 1) % 10;
                int i3 = this.f41273x;
                if (i3 < 10) {
                    this.f41273x = i3 + 1;
                }
                this.f41262m = jNanoTime;
                this.f41261l = 0L;
                int i4 = 0;
                while (true) {
                    int i5 = this.f41273x;
                    if (i4 >= i5) {
                        break;
                    }
                    this.f41261l += this.f41251b[i4] / ((long) i5);
                    i4++;
                }
            } else {
                return;
            }
        }
        if (this.f41257h) {
            return;
        }
        m34628l(jNanoTime);
        m34630n(jNanoTime);
    }

    /* JADX INFO: renamed from: n */
    private void m34630n(long j3) {
        Method method;
        if (!this.f41266q || (method = this.f41263n) == null || j3 - this.f41267r < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) Util.m32999i((Integer) method.invoke(Assertions.m32644e(this.f41252c), null))).intValue()) * 1000) - this.f41258i;
            this.f41264o = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f41264o = jMax;
            if (jMax > 5000000) {
                this.f41250a.onInvalidLatency(jMax);
                this.f41264o = 0L;
            }
        } catch (Exception unused) {
            this.f41263n = null;
        }
        this.f41267r = j3;
    }

    /* JADX INFO: renamed from: o */
    private static boolean m34631o(int i3) {
        return Util.f39943a < 23 && (i3 == 5 || i3 == 6);
    }

    /* JADX INFO: renamed from: r */
    private void m34632r() {
        this.f41261l = 0L;
        this.f41273x = 0;
        this.f41272w = 0;
        this.f41262m = 0L;
        this.f41243D = 0L;
        this.f41246G = 0L;
        this.f41260k = false;
    }

    /* JADX INFO: renamed from: w */
    private void m34633w(long j3) {
        AudioTrack audioTrack = (AudioTrack) Assertions.m32644e(this.f41252c);
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f41257h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f41271v = this.f41269t;
            }
            playbackHeadPosition += this.f41271v;
        }
        if (Util.f39943a <= 29) {
            if (playbackHeadPosition == 0 && this.f41269t > 0 && playState == 3) {
                if (this.f41275z == C16907C.TIME_UNSET) {
                    this.f41275z = j3;
                    return;
                }
                return;
            }
            this.f41275z = C16907C.TIME_UNSET;
        }
        long j4 = this.f41269t;
        if (j4 > playbackHeadPosition) {
            if (this.f41247H) {
                this.f41248I += j4;
                this.f41247H = false;
            } else {
                this.f41270u++;
            }
        }
        this.f41269t = playbackHeadPosition;
    }

    /* JADX INFO: renamed from: a */
    public void m34634a() {
        this.f41247H = true;
    }

    /* JADX INFO: renamed from: c */
    public int m34635c(long j3) {
        return this.f41254e - ((int) (j3 - (m34626e() * ((long) this.f41253d))));
    }

    /* JADX INFO: renamed from: d */
    public long m34636d(boolean z2) {
        long jM34627f;
        if (((AudioTrack) Assertions.m32644e(this.f41252c)).getPlayState() == 3) {
            m34629m();
        }
        long jNanoTime = this.f41249J.nanoTime() / 1000;
        AudioTimestampPoller audioTimestampPoller = (AudioTimestampPoller) Assertions.m32644e(this.f41255f);
        boolean zM34618d = audioTimestampPoller.m34618d();
        if (zM34618d) {
            jM34627f = Util.m32958R0(audioTimestampPoller.m34616b(), this.f41256g) + Util.m32979b0(jNanoTime - audioTimestampPoller.m34617c(), this.f41259j);
        } else {
            jM34627f = this.f41273x == 0 ? m34627f() : Util.m32979b0(this.f41261l + jNanoTime, this.f41259j);
            if (!z2) {
                jM34627f = Math.max(0L, jM34627f - this.f41264o);
            }
        }
        if (this.f41244E != zM34618d) {
            this.f41246G = this.f41243D;
            this.f41245F = this.f41242C;
        }
        long j3 = jNanoTime - this.f41246G;
        if (j3 < 1000000) {
            long jM32979b0 = this.f41245F + Util.m32979b0(j3, this.f41259j);
            long j4 = (j3 * 1000) / 1000000;
            jM34627f = ((jM34627f * j4) + ((1000 - j4) * jM32979b0)) / 1000;
        }
        if (!this.f41260k) {
            long j5 = this.f41242C;
            if (jM34627f > j5) {
                this.f41260k = true;
                this.f41250a.mo34648b(this.f41249J.currentTimeMillis() - Util.m33016n1(Util.m32994g0(Util.m33016n1(jM34627f - j5), this.f41259j)));
            }
        }
        this.f41243D = jNanoTime;
        this.f41242C = jM34627f;
        this.f41244E = zM34618d;
        return jM34627f;
    }

    /* JADX INFO: renamed from: g */
    public void m34637g(long j3) {
        this.f41240A = m34626e();
        this.f41274y = Util.m32936G0(this.f41249J.elapsedRealtime());
        this.f41241B = j3;
    }

    /* JADX INFO: renamed from: h */
    public boolean m34638h(long j3) {
        return j3 > Util.m32925B(m34636d(false), this.f41256g) || m34625b();
    }

    /* JADX INFO: renamed from: i */
    public boolean m34639i() {
        return ((AudioTrack) Assertions.m32644e(this.f41252c)).getPlayState() == 3;
    }

    /* JADX INFO: renamed from: j */
    public boolean m34640j(long j3) {
        return this.f41275z != C16907C.TIME_UNSET && j3 > 0 && this.f41249J.elapsedRealtime() - this.f41275z >= 200;
    }

    /* JADX INFO: renamed from: k */
    public boolean m34641k(long j3) {
        int playState = ((AudioTrack) Assertions.m32644e(this.f41252c)).getPlayState();
        if (this.f41257h) {
            if (playState == 2) {
                this.f41265p = false;
                return false;
            }
            if (playState == 1 && m34626e() == 0) {
                return false;
            }
        }
        boolean z2 = this.f41265p;
        boolean zM34638h = m34638h(j3);
        this.f41265p = zM34638h;
        if (z2 && !zM34638h && playState != 1) {
            this.f41250a.onUnderrun(this.f41254e, Util.m33016n1(this.f41258i));
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public boolean m34642p() {
        m34632r();
        if (this.f41274y == C16907C.TIME_UNSET) {
            ((AudioTimestampPoller) Assertions.m32644e(this.f41255f)).m34621g();
            return true;
        }
        this.f41240A = m34626e();
        return false;
    }

    /* JADX INFO: renamed from: q */
    public void m34643q() {
        m34632r();
        this.f41252c = null;
        this.f41255f = null;
    }

    /* JADX INFO: renamed from: s */
    public void m34644s(AudioTrack audioTrack, boolean z2, int i3, int i4, int i5) {
        this.f41252c = audioTrack;
        this.f41253d = i4;
        this.f41254e = i5;
        this.f41255f = new AudioTimestampPoller(audioTrack);
        this.f41256g = audioTrack.getSampleRate();
        this.f41257h = z2 && m34631o(i3);
        boolean zM33035w0 = Util.m33035w0(i3);
        this.f41266q = zM33035w0;
        this.f41258i = zM33035w0 ? Util.m32958R0(i5 / i4, this.f41256g) : -9223372036854775807L;
        this.f41269t = 0L;
        this.f41270u = 0L;
        this.f41247H = false;
        this.f41248I = 0L;
        this.f41271v = 0L;
        this.f41265p = false;
        this.f41274y = C16907C.TIME_UNSET;
        this.f41275z = C16907C.TIME_UNSET;
        this.f41267r = 0L;
        this.f41264o = 0L;
        this.f41259j = 1.0f;
    }

    /* JADX INFO: renamed from: t */
    public void m34645t(float f3) {
        this.f41259j = f3;
        AudioTimestampPoller audioTimestampPoller = this.f41255f;
        if (audioTimestampPoller != null) {
            audioTimestampPoller.m34621g();
        }
        m34632r();
    }

    /* JADX INFO: renamed from: u */
    public void m34646u(Clock clock) {
        this.f41249J = clock;
    }

    /* JADX INFO: renamed from: v */
    public void m34647v() {
        if (this.f41274y != C16907C.TIME_UNSET) {
            this.f41274y = Util.m32936G0(this.f41249J.elapsedRealtime());
        }
        ((AudioTimestampPoller) Assertions.m32644e(this.f41255f)).m34621g();
    }
}

package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
final class AudioTrackPositionTracker {

    /* JADX INFO: renamed from: A */
    private long f74673A;

    /* JADX INFO: renamed from: B */
    private long f74674B;

    /* JADX INFO: renamed from: C */
    private long f74675C;

    /* JADX INFO: renamed from: D */
    private long f74676D;

    /* JADX INFO: renamed from: E */
    private boolean f74677E;

    /* JADX INFO: renamed from: F */
    private long f74678F;

    /* JADX INFO: renamed from: G */
    private long f74679G;

    /* JADX INFO: renamed from: a */
    private final Listener f74680a;

    /* JADX INFO: renamed from: b */
    private final long[] f74681b;

    /* JADX INFO: renamed from: c */
    private AudioTrack f74682c;

    /* JADX INFO: renamed from: d */
    private int f74683d;

    /* JADX INFO: renamed from: e */
    private int f74684e;

    /* JADX INFO: renamed from: f */
    private AudioTimestampPoller f74685f;

    /* JADX INFO: renamed from: g */
    private int f74686g;

    /* JADX INFO: renamed from: h */
    private boolean f74687h;

    /* JADX INFO: renamed from: i */
    private long f74688i;

    /* JADX INFO: renamed from: j */
    private float f74689j;

    /* JADX INFO: renamed from: k */
    private boolean f74690k;

    /* JADX INFO: renamed from: l */
    private long f74691l;

    /* JADX INFO: renamed from: m */
    private long f74692m;

    /* JADX INFO: renamed from: n */
    private Method f74693n;

    /* JADX INFO: renamed from: o */
    private long f74694o;

    /* JADX INFO: renamed from: p */
    private boolean f74695p;

    /* JADX INFO: renamed from: q */
    private boolean f74696q;

    /* JADX INFO: renamed from: r */
    private long f74697r;

    /* JADX INFO: renamed from: s */
    private long f74698s;

    /* JADX INFO: renamed from: t */
    private long f74699t;

    /* JADX INFO: renamed from: u */
    private long f74700u;

    /* JADX INFO: renamed from: v */
    private long f74701v;

    /* JADX INFO: renamed from: w */
    private int f74702w;

    /* JADX INFO: renamed from: x */
    private int f74703x;

    /* JADX INFO: renamed from: y */
    private long f74704y;

    /* JADX INFO: renamed from: z */
    private long f74705z;

    /* JADX INFO: loaded from: classes.dex */
    public interface Listener {
        /* JADX INFO: renamed from: b */
        void mo68793b(long j3);

        void onInvalidLatency(long j3);

        void onPositionFramesMismatch(long j3, long j4, long j5, long j6);

        void onSystemTimeUsMismatch(long j3, long j4, long j5, long j6);

        void onUnderrun(int i3, long j3);
    }

    /* JADX INFO: renamed from: a */
    private boolean m68772a() {
        return this.f74687h && ((AudioTrack) Assertions.m73586e(this.f74682c)).getPlayState() == 2 && m68773d() == 0;
    }

    /* JADX INFO: renamed from: d */
    private long m68773d() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = this.f74704y;
        if (j3 != C16907C.TIME_UNSET) {
            return Math.min(this.f74674B, this.f74673A + Util.m73959B(Util.m74001W((jElapsedRealtime * 1000) - j3, this.f74689j), this.f74686g));
        }
        if (jElapsedRealtime - this.f74698s >= 5) {
            m68780u(jElapsedRealtime);
            this.f74698s = jElapsedRealtime;
        }
        return this.f74699t + (this.f74700u << 32);
    }

    /* JADX INFO: renamed from: e */
    private long m68774e() {
        return Util.m73984N0(m68773d(), this.f74686g);
    }

    /* JADX INFO: renamed from: k */
    private void m68775k(long j3) {
        AudioTimestampPoller audioTimestampPoller = (AudioTimestampPoller) Assertions.m73586e(this.f74685f);
        if (audioTimestampPoller.m68766e(j3)) {
            long jM68764c = audioTimestampPoller.m68764c();
            long jM68763b = audioTimestampPoller.m68763b();
            long jM68774e = m68774e();
            if (Math.abs(jM68764c - j3) > 5000000) {
                this.f74680a.onSystemTimeUsMismatch(jM68763b, jM68764c, j3, jM68774e);
                audioTimestampPoller.m68767f();
            } else if (Math.abs(Util.m73984N0(jM68763b, this.f74686g) - jM68774e) <= 5000000) {
                audioTimestampPoller.m68762a();
            } else {
                this.f74680a.onPositionFramesMismatch(jM68763b, jM68764c, j3, jM68774e);
                audioTimestampPoller.m68767f();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m68776l() {
        long jNanoTime = System.nanoTime() / 1000;
        if (jNanoTime - this.f74692m >= 30000) {
            long jM68774e = m68774e();
            if (jM68774e != 0) {
                this.f74681b[this.f74702w] = Util.m74013b0(jM68774e, this.f74689j) - jNanoTime;
                this.f74702w = (this.f74702w + 1) % 10;
                int i3 = this.f74703x;
                if (i3 < 10) {
                    this.f74703x = i3 + 1;
                }
                this.f74692m = jNanoTime;
                this.f74691l = 0L;
                int i4 = 0;
                while (true) {
                    int i5 = this.f74703x;
                    if (i4 >= i5) {
                        break;
                    }
                    this.f74691l += this.f74681b[i4] / ((long) i5);
                    i4++;
                }
            } else {
                return;
            }
        }
        if (this.f74687h) {
            return;
        }
        m68775k(jNanoTime);
        m68777m(jNanoTime);
    }

    /* JADX INFO: renamed from: m */
    private void m68777m(long j3) {
        Method method;
        if (!this.f74696q || (method = this.f74693n) == null || j3 - this.f74697r < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) Util.m74036j((Integer) method.invoke(Assertions.m73586e(this.f74682c), null))).intValue()) * 1000) - this.f74688i;
            this.f74694o = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f74694o = jMax;
            if (jMax > 5000000) {
                this.f74680a.onInvalidLatency(jMax);
                this.f74694o = 0L;
            }
        } catch (Exception unused) {
            this.f74693n = null;
        }
        this.f74697r = j3;
    }

    /* JADX INFO: renamed from: n */
    private static boolean m68778n(int i3) {
        return Util.f80617a < 23 && (i3 == 5 || i3 == 6);
    }

    /* JADX INFO: renamed from: q */
    private void m68779q() {
        this.f74691l = 0L;
        this.f74703x = 0;
        this.f74702w = 0;
        this.f74692m = 0L;
        this.f74676D = 0L;
        this.f74679G = 0L;
        this.f74690k = false;
    }

    /* JADX INFO: renamed from: u */
    private void m68780u(long j3) {
        AudioTrack audioTrack = (AudioTrack) Assertions.m73586e(this.f74682c);
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f74687h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f74701v = this.f74699t;
            }
            playbackHeadPosition += this.f74701v;
        }
        if (Util.f80617a <= 29) {
            if (playbackHeadPosition == 0 && this.f74699t > 0 && playState == 3) {
                if (this.f74705z == C16907C.TIME_UNSET) {
                    this.f74705z = j3;
                    return;
                }
                return;
            }
            this.f74705z = C16907C.TIME_UNSET;
        }
        if (this.f74699t > playbackHeadPosition) {
            this.f74700u++;
        }
        this.f74699t = playbackHeadPosition;
    }

    /* JADX INFO: renamed from: b */
    public int m68781b(long j3) {
        return this.f74684e - ((int) (j3 - (m68773d() * ((long) this.f74683d))));
    }

    /* JADX INFO: renamed from: c */
    public long m68782c(boolean z2) {
        long jM68774e;
        if (((AudioTrack) Assertions.m73586e(this.f74682c)).getPlayState() == 3) {
            m68776l();
        }
        long jNanoTime = System.nanoTime() / 1000;
        AudioTimestampPoller audioTimestampPoller = (AudioTimestampPoller) Assertions.m73586e(this.f74685f);
        boolean zM68765d = audioTimestampPoller.m68765d();
        if (zM68765d) {
            jM68774e = Util.m73984N0(audioTimestampPoller.m68763b(), this.f74686g) + Util.m74001W(jNanoTime - audioTimestampPoller.m68764c(), this.f74689j);
        } else {
            jM68774e = this.f74703x == 0 ? m68774e() : Util.m74001W(this.f74691l + jNanoTime, this.f74689j);
            if (!z2) {
                jM68774e = Math.max(0L, jM68774e - this.f74694o);
            }
        }
        if (this.f74677E != zM68765d) {
            this.f74679G = this.f74676D;
            this.f74678F = this.f74675C;
        }
        long j3 = jNanoTime - this.f74679G;
        if (j3 < 1000000) {
            long jM74001W = this.f74678F + Util.m74001W(j3, this.f74689j);
            long j4 = (j3 * 1000) / 1000000;
            jM68774e = ((jM68774e * j4) + ((1000 - j4) * jM74001W)) / 1000;
        }
        if (!this.f74690k) {
            long j5 = this.f74675C;
            if (jM68774e > j5) {
                this.f74690k = true;
                this.f74680a.mo68793b(System.currentTimeMillis() - Util.m74032h1(Util.m74013b0(Util.m74032h1(jM68774e - j5), this.f74689j)));
            }
        }
        this.f74676D = jNanoTime;
        this.f74675C = jM68774e;
        this.f74677E = zM68765d;
        return jM68774e;
    }

    /* JADX INFO: renamed from: f */
    public void m68783f(long j3) {
        this.f74673A = m68773d();
        this.f74704y = SystemClock.elapsedRealtime() * 1000;
        this.f74674B = j3;
    }

    /* JADX INFO: renamed from: g */
    public boolean m68784g(long j3) {
        return j3 > Util.m73959B(m68782c(false), this.f74686g) || m68772a();
    }

    /* JADX INFO: renamed from: h */
    public boolean m68785h() {
        return ((AudioTrack) Assertions.m73586e(this.f74682c)).getPlayState() == 3;
    }

    /* JADX INFO: renamed from: i */
    public boolean m68786i(long j3) {
        return this.f74705z != C16907C.TIME_UNSET && j3 > 0 && SystemClock.elapsedRealtime() - this.f74705z >= 200;
    }

    /* JADX INFO: renamed from: j */
    public boolean m68787j(long j3) {
        int playState = ((AudioTrack) Assertions.m73586e(this.f74682c)).getPlayState();
        if (this.f74687h) {
            if (playState == 2) {
                this.f74695p = false;
                return false;
            }
            if (playState == 1 && m68773d() == 0) {
                return false;
            }
        }
        boolean z2 = this.f74695p;
        boolean zM68784g = m68784g(j3);
        this.f74695p = zM68784g;
        if (z2 && !zM68784g && playState != 1) {
            this.f74680a.onUnderrun(this.f74684e, Util.m74032h1(this.f74688i));
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public boolean m68788o() {
        m68779q();
        if (this.f74704y != C16907C.TIME_UNSET) {
            return false;
        }
        ((AudioTimestampPoller) Assertions.m73586e(this.f74685f)).m68768g();
        return true;
    }

    /* JADX INFO: renamed from: p */
    public void m68789p() {
        m68779q();
        this.f74682c = null;
        this.f74685f = null;
    }

    /* JADX INFO: renamed from: r */
    public void m68790r(AudioTrack audioTrack, boolean z2, int i3, int i4, int i5) {
        this.f74682c = audioTrack;
        this.f74683d = i4;
        this.f74684e = i5;
        this.f74685f = new AudioTimestampPoller(audioTrack);
        this.f74686g = audioTrack.getSampleRate();
        this.f74687h = z2 && m68778n(i3);
        boolean zM74057t0 = Util.m74057t0(i3);
        this.f74696q = zM74057t0;
        this.f74688i = zM74057t0 ? Util.m73984N0(i5 / i4, this.f74686g) : -9223372036854775807L;
        this.f74699t = 0L;
        this.f74700u = 0L;
        this.f74701v = 0L;
        this.f74695p = false;
        this.f74704y = C16907C.TIME_UNSET;
        this.f74705z = C16907C.TIME_UNSET;
        this.f74697r = 0L;
        this.f74694o = 0L;
        this.f74689j = 1.0f;
    }

    /* JADX INFO: renamed from: s */
    public void m68791s(float f3) {
        this.f74689j = f3;
        AudioTimestampPoller audioTimestampPoller = this.f74685f;
        if (audioTimestampPoller != null) {
            audioTimestampPoller.m68768g();
        }
        m68779q();
    }

    /* JADX INFO: renamed from: t */
    public void m68792t() {
        ((AudioTimestampPoller) Assertions.m73586e(this.f74685f)).m68768g();
    }
}

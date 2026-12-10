package androidx.media3.exoplayer.source;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class ClippingMediaSource extends WrappingMediaSource {

    /* JADX INFO: renamed from: o */
    private final long f42496o;

    /* JADX INFO: renamed from: p */
    private final long f42497p;

    /* JADX INFO: renamed from: q */
    private final boolean f42498q;

    /* JADX INFO: renamed from: r */
    private final boolean f42499r;

    /* JADX INFO: renamed from: s */
    private final boolean f42500s;

    /* JADX INFO: renamed from: t */
    private final ArrayList f42501t;

    /* JADX INFO: renamed from: u */
    private final Timeline.Window f42502u;

    /* JADX INFO: renamed from: v */
    private ClippingTimeline f42503v;

    /* JADX INFO: renamed from: w */
    private IllegalClippingException f42504w;

    /* JADX INFO: renamed from: x */
    private long f42505x;

    /* JADX INFO: renamed from: y */
    private long f42506y;

    /* JADX INFO: loaded from: classes2.dex */
    private static final class ClippingTimeline extends ForwardingTimeline {

        /* JADX INFO: renamed from: i */
        private final long f42507i;

        /* JADX INFO: renamed from: j */
        private final long f42508j;

        /* JADX INFO: renamed from: k */
        private final long f42509k;

        /* JADX INFO: renamed from: l */
        private final boolean f42510l;

        public ClippingTimeline(Timeline timeline, long j3, long j4) throws IllegalClippingException {
            super(timeline);
            boolean z2 = false;
            if (timeline.mo32286m() != 1) {
                throw new IllegalClippingException(0);
            }
            Timeline.Window windowM32361r = timeline.m32361r(0, new Timeline.Window());
            long jMax = Math.max(0L, j3);
            if (!windowM32361r.f39514n && jMax != 0 && !windowM32361r.f39510j) {
                throw new IllegalClippingException(1);
            }
            long jMax2 = j4 == Long.MIN_VALUE ? windowM32361r.f39516p : Math.max(0L, j4);
            long j5 = windowM32361r.f39516p;
            if (j5 != C16907C.TIME_UNSET) {
                jMax2 = jMax2 > j5 ? j5 : jMax2;
                if (jMax > jMax2) {
                    throw new IllegalClippingException(2);
                }
            }
            this.f42507i = jMax;
            this.f42508j = jMax2;
            this.f42509k = jMax2 == C16907C.TIME_UNSET ? -9223372036854775807L : jMax2 - jMax;
            if (windowM32361r.f39511k && (jMax2 == C16907C.TIME_UNSET || (j5 != C16907C.TIME_UNSET && jMax2 == j5))) {
                z2 = true;
            }
            this.f42510l = z2;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: k */
        public Timeline.Period mo32284k(int i3, Timeline.Period period, boolean z2) {
            this.f42599h.mo32284k(0, period, z2);
            long jM32381r = period.m32381r() - this.f42507i;
            long j3 = this.f42509k;
            return period.m32386w(period.f39475b, period.f39476c, 0, j3 == C16907C.TIME_UNSET ? -9223372036854775807L : j3 - jM32381r, jM32381r);
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: s */
        public Timeline.Window mo32289s(int i3, Timeline.Window window, long j3) {
            this.f42599h.mo32289s(0, window, 0L);
            long j4 = window.f39519s;
            long j5 = this.f42507i;
            window.f39519s = j4 + j5;
            window.f39516p = this.f42509k;
            window.f39511k = this.f42510l;
            long j6 = window.f39515o;
            if (j6 != C16907C.TIME_UNSET) {
                long jMax = Math.max(j6, j5);
                window.f39515o = jMax;
                long j7 = this.f42508j;
                if (j7 != C16907C.TIME_UNSET) {
                    jMax = Math.min(jMax, j7);
                }
                window.f39515o = jMax - this.f42507i;
            }
            long jM33016n1 = Util.m33016n1(this.f42507i);
            long j8 = window.f39507g;
            if (j8 != C16907C.TIME_UNSET) {
                window.f39507g = j8 + jM33016n1;
            }
            long j9 = window.f39508h;
            if (j9 != C16907C.TIME_UNSET) {
                window.f39508h = j9 + jM33016n1;
            }
            return window;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class IllegalClippingException extends IOException {

        /* JADX INFO: renamed from: b */
        public final int f42511b;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Reason {
        }

        public IllegalClippingException(int i3) {
            super("Illegal clipping: " + m35886a(i3));
            this.f42511b = i3;
        }

        /* JADX INFO: renamed from: a */
        private static String m35886a(int i3) {
            if (i3 == 0) {
                return "invalid period count";
            }
            if (i3 != 1) {
                return i3 != 2 ? "unknown" : "start exceeds end";
            }
            return "not seekable to start";
        }
    }

    public ClippingMediaSource(MediaSource mediaSource, long j3, long j4, boolean z2, boolean z3, boolean z4) {
        super((MediaSource) Assertions.m32644e(mediaSource));
        Assertions.m32640a(j3 >= 0);
        this.f42496o = j3;
        this.f42497p = j4;
        this.f42498q = z2;
        this.f42499r = z3;
        this.f42500s = z4;
        this.f42501t = new ArrayList();
        this.f42502u = new Timeline.Window();
    }

    /* JADX INFO: renamed from: D0 */
    private void m35884D0(Timeline timeline) {
        long j3;
        long j4;
        timeline.m32361r(0, this.f42502u);
        long jM32394g = this.f42502u.m32394g();
        if (this.f42503v == null || this.f42501t.isEmpty() || this.f42499r) {
            long j5 = this.f42496o;
            long j6 = this.f42497p;
            if (this.f42500s) {
                long jM32392e = this.f42502u.m32392e();
                j5 += jM32392e;
                j6 += jM32392e;
            }
            this.f42505x = jM32394g + j5;
            this.f42506y = this.f42497p != Long.MIN_VALUE ? jM32394g + j6 : Long.MIN_VALUE;
            int size = this.f42501t.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((ClippingMediaPeriod) this.f42501t.get(i3)).m35882m(this.f42505x, this.f42506y);
            }
            j3 = j5;
            j4 = j6;
        } else {
            long j7 = this.f42505x - jM32394g;
            j4 = this.f42497p != Long.MIN_VALUE ? this.f42506y - jM32394g : Long.MIN_VALUE;
            j3 = j7;
        }
        try {
            ClippingTimeline clippingTimeline = new ClippingTimeline(timeline, j3, j4);
            this.f42503v = clippingTimeline;
            m35868h0(clippingTimeline);
        } catch (IllegalClippingException e3) {
            this.f42504w = e3;
            for (int i4 = 0; i4 < this.f42501t.size(); i4++) {
                ((ClippingMediaPeriod) this.f42501t.get(i4)).m35881k(this.f42504w);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: A */
    public void mo35145A(MediaPeriod mediaPeriod) {
        Assertions.m32646g(this.f42501t.remove(mediaPeriod));
        this.f42902m.mo35145A(((ClippingMediaPeriod) mediaPeriod).f42486b);
        if (!this.f42501t.isEmpty() || this.f42499r) {
            return;
        }
        m35884D0(((ClippingTimeline) Assertions.m32644e(this.f42503v)).f42599h);
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: L */
    public MediaPeriod mo35147L(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        ClippingMediaPeriod clippingMediaPeriod = new ClippingMediaPeriod(this.f42902m.mo35147L(mediaPeriodId, allocator, j3), this.f42498q, this.f42505x, this.f42506y);
        this.f42501t.add(clippingMediaPeriod);
        return clippingMediaPeriod;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: i0 */
    protected void mo35150i0() {
        super.mo35150i0();
        this.f42504w = null;
        this.f42503v = null;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws IllegalClippingException {
        IllegalClippingException illegalClippingException = this.f42504w;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    /* JADX INFO: renamed from: z0 */
    protected void mo35885z0(Timeline timeline) {
        if (this.f42504w != null) {
            return;
        }
        m35884D0(timeline);
    }
}

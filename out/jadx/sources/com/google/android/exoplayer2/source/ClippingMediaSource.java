package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class ClippingMediaSource extends WrappingMediaSource {

    /* JADX INFO: renamed from: o */
    private final long f76899o;

    /* JADX INFO: renamed from: p */
    private final long f76900p;

    /* JADX INFO: renamed from: q */
    private final boolean f76901q;

    /* JADX INFO: renamed from: r */
    private final boolean f76902r;

    /* JADX INFO: renamed from: s */
    private final boolean f76903s;

    /* JADX INFO: renamed from: t */
    private final ArrayList f76904t;

    /* JADX INFO: renamed from: u */
    private final Timeline.Window f76905u;

    /* JADX INFO: renamed from: v */
    private ClippingTimeline f76906v;

    /* JADX INFO: renamed from: w */
    private IllegalClippingException f76907w;

    /* JADX INFO: renamed from: x */
    private long f76908x;

    /* JADX INFO: renamed from: y */
    private long f76909y;

    private static final class ClippingTimeline extends ForwardingTimeline {

        /* JADX INFO: renamed from: i */
        private final long f76910i;

        /* JADX INFO: renamed from: j */
        private final long f76911j;

        /* JADX INFO: renamed from: k */
        private final long f76912k;

        /* JADX INFO: renamed from: l */
        private final boolean f76913l;

        public ClippingTimeline(Timeline timeline, long j3, long j4) throws IllegalClippingException {
            super(timeline);
            boolean z2 = false;
            if (timeline.mo68032m() != 1) {
                throw new IllegalClippingException(0);
            }
            Timeline.Window windowM68260r = timeline.m68260r(0, new Timeline.Window());
            long jMax = Math.max(0L, j3);
            if (!windowM68260r.f74271n && jMax != 0 && !windowM68260r.f74267j) {
                throw new IllegalClippingException(1);
            }
            long jMax2 = j4 == Long.MIN_VALUE ? windowM68260r.f74273p : Math.max(0L, j4);
            long j5 = windowM68260r.f74273p;
            if (j5 != C16907C.TIME_UNSET) {
                jMax2 = jMax2 > j5 ? j5 : jMax2;
                if (jMax > jMax2) {
                    throw new IllegalClippingException(2);
                }
            }
            this.f76910i = jMax;
            this.f76911j = jMax2;
            this.f76912k = jMax2 == C16907C.TIME_UNSET ? -9223372036854775807L : jMax2 - jMax;
            if (windowM68260r.f74268k && (jMax2 == C16907C.TIME_UNSET || (j5 != C16907C.TIME_UNSET && jMax2 == j5))) {
                z2 = true;
            }
            this.f76913l = z2;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: k */
        public Timeline.Period mo67159k(int i3, Timeline.Period period, boolean z2) {
            this.f77001h.mo67159k(0, period, z2);
            long jM68280r = period.m68280r() - this.f76910i;
            long j3 = this.f76912k;
            return period.m68285w(period.f74232b, period.f74233c, 0, j3 == C16907C.TIME_UNSET ? -9223372036854775807L : j3 - jM68280r, jM68280r);
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: s */
        public Timeline.Window mo67163s(int i3, Timeline.Window window, long j3) {
            this.f77001h.mo67163s(0, window, 0L);
            long j4 = window.f74276s;
            long j5 = this.f76910i;
            window.f74276s = j4 + j5;
            window.f74273p = this.f76912k;
            window.f74268k = this.f76913l;
            long j6 = window.f74272o;
            if (j6 != C16907C.TIME_UNSET) {
                long jMax = Math.max(j6, j5);
                window.f74272o = jMax;
                long j7 = this.f76911j;
                if (j7 != C16907C.TIME_UNSET) {
                    jMax = Math.min(jMax, j7);
                }
                window.f74272o = jMax - this.f76910i;
            }
            long jM74032h1 = Util.m74032h1(this.f76910i);
            long j8 = window.f74264g;
            if (j8 != C16907C.TIME_UNSET) {
                window.f74264g = j8 + jM74032h1;
            }
            long j9 = window.f74265h;
            if (j9 != C16907C.TIME_UNSET) {
                window.f74265h = j9 + jM74032h1;
            }
            return window;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class IllegalClippingException extends IOException {

        /* JADX INFO: renamed from: b */
        public final int f76914b;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Reason {
        }

        public IllegalClippingException(int i3) {
            super("Illegal clipping: " + m70687a(i3));
            this.f76914b = i3;
        }

        /* JADX INFO: renamed from: a */
        private static String m70687a(int i3) {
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
        super((MediaSource) Assertions.m73586e(mediaSource));
        Assertions.m73582a(j3 >= 0);
        this.f76899o = j3;
        this.f76900p = j4;
        this.f76901q = z2;
        this.f76902r = z3;
        this.f76903s = z4;
        this.f76904t = new ArrayList();
        this.f76905u = new Timeline.Window();
    }

    /* JADX INFO: renamed from: C0 */
    private void m70683C0(Timeline timeline) {
        long j3;
        long j4;
        timeline.m68260r(0, this.f76905u);
        long jM68293g = this.f76905u.m68293g();
        if (this.f76906v == null || this.f76904t.isEmpty() || this.f76902r) {
            long j5 = this.f76899o;
            long j6 = this.f76900p;
            if (this.f76903s) {
                long jM68291e = this.f76905u.m68291e();
                j5 += jM68291e;
                j6 += jM68291e;
            }
            this.f76908x = jM68293g + j5;
            this.f76909y = this.f76900p != Long.MIN_VALUE ? jM68293g + j6 : Long.MIN_VALUE;
            int size = this.f76904t.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((ClippingMediaPeriod) this.f76904t.get(i3)).m70680l(this.f76908x, this.f76909y);
            }
            j3 = j5;
            j4 = j6;
        } else {
            long j7 = this.f76908x - jM68293g;
            j4 = this.f76900p != Long.MIN_VALUE ? this.f76909y - jM68293g : Long.MIN_VALUE;
            j3 = j7;
        }
        try {
            ClippingTimeline clippingTimeline = new ClippingTimeline(timeline, j3, j4);
            this.f76906v = clippingTimeline;
            m70662g0(clippingTimeline);
        } catch (IllegalClippingException e3) {
            this.f76907w = e3;
            for (int i4 = 0; i4 < this.f76904t.size(); i4++) {
                ((ClippingMediaPeriod) this.f76904t.get(i4)).m70679j(this.f76907w);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.WrappingMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: E */
    public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        ClippingMediaPeriod clippingMediaPeriod = new ClippingMediaPeriod(this.f77309m.mo70684E(mediaPeriodId, allocator, j3), this.f76901q, this.f76908x, this.f76909y);
        this.f76904t.add(clippingMediaPeriod);
        return clippingMediaPeriod;
    }

    @Override // com.google.android.exoplayer2.source.WrappingMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
        Assertions.m73588g(this.f76904t.remove(mediaPeriod));
        this.f77309m.mo70685N(((ClippingMediaPeriod) mediaPeriod).f76889b);
        if (!this.f76904t.isEmpty() || this.f76902r) {
            return;
        }
        m70683C0(((ClippingTimeline) Assertions.m73586e(this.f76906v)).f77001h);
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: h0 */
    protected void mo70663h0() {
        super.mo70663h0();
        this.f76907w = null;
        this.f76906v = null;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws IllegalClippingException {
        IllegalClippingException illegalClippingException = this.f76907w;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // com.google.android.exoplayer2.source.WrappingMediaSource
    /* JADX INFO: renamed from: y0 */
    protected void mo70686y0(Timeline timeline) {
        if (this.f76907w != null) {
            return;
        }
        m70683C0(timeline);
    }
}

package com.google.android.exoplayer2.source;

import android.util.Pair;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class MaskingMediaSource extends WrappingMediaSource {

    /* JADX INFO: renamed from: o */
    private final boolean f77031o;

    /* JADX INFO: renamed from: p */
    private final Timeline.Window f77032p;

    /* JADX INFO: renamed from: q */
    private final Timeline.Period f77033q;

    /* JADX INFO: renamed from: r */
    private MaskingTimeline f77034r;

    /* JADX INFO: renamed from: s */
    private MaskingMediaPeriod f77035s;

    /* JADX INFO: renamed from: t */
    private boolean f77036t;

    /* JADX INFO: renamed from: u */
    private boolean f77037u;

    /* JADX INFO: renamed from: v */
    private boolean f77038v;

    /* JADX INFO: loaded from: classes5.dex */
    private static final class MaskingTimeline extends ForwardingTimeline {

        /* JADX INFO: renamed from: k */
        public static final Object f77039k = new Object();

        /* JADX INFO: renamed from: i */
        private final Object f77040i;

        /* JADX INFO: renamed from: j */
        private final Object f77041j;

        private MaskingTimeline(Timeline timeline, Object obj, Object obj2) {
            super(timeline);
            this.f77040i = obj;
            this.f77041j = obj2;
        }

        /* JADX INFO: renamed from: y */
        public static MaskingTimeline m70802y(MediaItem mediaItem) {
            return new MaskingTimeline(new PlaceholderTimeline(mediaItem), Timeline.Window.f74253t, f77039k);
        }

        /* JADX INFO: renamed from: z */
        public static MaskingTimeline m70803z(Timeline timeline, Object obj, Object obj2) {
            return new MaskingTimeline(timeline, obj, obj2);
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: f */
        public int mo67156f(Object obj) {
            Object obj2;
            Timeline timeline = this.f77001h;
            if (f77039k.equals(obj) && (obj2 = this.f77041j) != null) {
                obj = obj2;
            }
            return timeline.mo67156f(obj);
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: k */
        public Timeline.Period mo67159k(int i3, Timeline.Period period, boolean z2) {
            this.f77001h.mo67159k(i3, period, z2);
            if (Util.m74015c(period.f74233c, this.f77041j) && z2) {
                period.f74233c = f77039k;
            }
            return period;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: q */
        public Object mo67162q(int i3) {
            Object objMo67162q = this.f77001h.mo67162q(i3);
            return Util.m74015c(objMo67162q, this.f77041j) ? f77039k : objMo67162q;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: s */
        public Timeline.Window mo67163s(int i3, Timeline.Window window, long j3) {
            this.f77001h.mo67163s(i3, window, j3);
            if (Util.m74015c(window.f74260b, this.f77040i)) {
                window.f74260b = Timeline.Window.f74253t;
            }
            return window;
        }

        /* JADX INFO: renamed from: x */
        public MaskingTimeline m70804x(Timeline timeline) {
            return new MaskingTimeline(timeline, this.f77040i, this.f77041j);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @VisibleForTesting
    public static final class PlaceholderTimeline extends Timeline {

        /* JADX INFO: renamed from: h */
        private final MediaItem f77042h;

        public PlaceholderTimeline(MediaItem mediaItem) {
            this.f77042h = mediaItem;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: f */
        public int mo67156f(Object obj) {
            return obj == MaskingTimeline.f77039k ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: k */
        public Timeline.Period mo67159k(int i3, Timeline.Period period, boolean z2) {
            period.m68286x(z2 ? 0 : null, z2 ? MaskingTimeline.f77039k : null, 0, C16907C.TIME_UNSET, 0L, AdPlaybackState.f77312i, true);
            return period;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: m */
        public int mo68032m() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: q */
        public Object mo67162q(int i3) {
            return MaskingTimeline.f77039k;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: s */
        public Timeline.Window mo67163s(int i3, Timeline.Window window, long j3) {
            window.m68295i(Timeline.Window.f74253t, this.f77042h, null, C16907C.TIME_UNSET, C16907C.TIME_UNSET, C16907C.TIME_UNSET, false, true, null, 0L, C16907C.TIME_UNSET, 0, 0, 0L);
            window.f74271n = true;
            return window;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: t */
        public int mo68033t() {
            return 1;
        }
    }

    public MaskingMediaSource(MediaSource mediaSource, boolean z2) {
        super(mediaSource);
        this.f77031o = z2 && mediaSource.mo70665s();
        this.f77032p = new Timeline.Window();
        this.f77033q = new Timeline.Period();
        Timeline timelineMo70664l = mediaSource.mo70664l();
        if (timelineMo70664l == null) {
            this.f77034r = MaskingTimeline.m70802y(mediaSource.getMediaItem());
        } else {
            this.f77034r = MaskingTimeline.m70803z(timelineMo70664l, null, null);
            this.f77038v = true;
        }
    }

    /* JADX INFO: renamed from: D0 */
    private Object m70795D0(Object obj) {
        return (this.f77034r.f77041j == null || !this.f77034r.f77041j.equals(obj)) ? obj : MaskingTimeline.f77039k;
    }

    /* JADX INFO: renamed from: E0 */
    private Object m70796E0(Object obj) {
        return (this.f77034r.f77041j == null || !obj.equals(MaskingTimeline.f77039k)) ? obj : this.f77034r.f77041j;
    }

    /* JADX INFO: renamed from: G0 */
    private void m70797G0(long j3) {
        MaskingMediaPeriod maskingMediaPeriod = this.f77035s;
        int iMo67156f = this.f77034r.mo67156f(maskingMediaPeriod.f77022b.f77055a);
        if (iMo67156f == -1) {
            return;
        }
        long j4 = this.f77034r.m68257j(iMo67156f, this.f77033q).f74235f;
        if (j4 != C16907C.TIME_UNSET && j3 >= j4) {
            j3 = Math.max(0L, j4 - 1);
        }
        maskingMediaPeriod.m70789l(j3);
    }

    @Override // com.google.android.exoplayer2.source.WrappingMediaSource
    /* JADX INFO: renamed from: B0 */
    public void mo70798B0() {
        if (this.f77031o) {
            return;
        }
        this.f77036t = true;
        m71039A0();
    }

    @Override // com.google.android.exoplayer2.source.WrappingMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public MaskingMediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j3);
        maskingMediaPeriod.m70791n(this.f77309m);
        if (this.f77037u) {
            maskingMediaPeriod.m70785a(mediaPeriodId.m70808d(m70796E0(mediaPeriodId.f77055a)));
        } else {
            this.f77035s = maskingMediaPeriod;
            if (!this.f77036t) {
                this.f77036t = true;
                m71039A0();
            }
        }
        return maskingMediaPeriod;
    }

    /* JADX INFO: renamed from: F0 */
    public Timeline m70800F0() {
        return this.f77034r;
    }

    @Override // com.google.android.exoplayer2.source.WrappingMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
        ((MaskingMediaPeriod) mediaPeriod).m70790m();
        if (mediaPeriod == this.f77035s) {
            this.f77035s = null;
        }
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: h0 */
    public void mo70663h0() {
        this.f77037u = false;
        this.f77036t = false;
        super.mo70663h0();
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // com.google.android.exoplayer2.source.WrappingMediaSource
    /* JADX INFO: renamed from: s0 */
    protected MediaSource.MediaPeriodId mo70783s0(MediaSource.MediaPeriodId mediaPeriodId) {
        return mediaPeriodId.m70808d(m70795D0(mediaPeriodId.f77055a));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.exoplayer2.source.WrappingMediaSource
    /* JADX INFO: renamed from: y0 */
    protected void mo70686y0(Timeline timeline) {
        long j3;
        MediaSource.MediaPeriodId mediaPeriodIdM70808d;
        if (this.f77037u) {
            this.f77034r = this.f77034r.m70804x(timeline);
            MaskingMediaPeriod maskingMediaPeriod = this.f77035s;
            if (maskingMediaPeriod != null) {
                m70797G0(maskingMediaPeriod.m70786h());
            }
        } else {
            if (!timeline.m68261u()) {
                timeline.m68260r(0, this.f77032p);
                long jM68291e = this.f77032p.m68291e();
                Object obj = this.f77032p.f74260b;
                MaskingMediaPeriod maskingMediaPeriod2 = this.f77035s;
                if (maskingMediaPeriod2 != null) {
                    long jM70787i = maskingMediaPeriod2.m70787i();
                    this.f77034r.mo67160l(this.f77035s.f77022b.f77055a, this.f77033q);
                    long jM68280r = this.f77033q.m68280r() + jM70787i;
                    if (jM68280r != this.f77034r.m68260r(0, this.f77032p).m68291e()) {
                        j3 = jM68280r;
                    } else {
                        j3 = jM68291e;
                    }
                } else {
                    j3 = jM68291e;
                }
                Pair pairM68258n = timeline.m68258n(this.f77032p, this.f77033q, 0, j3);
                Object obj2 = pairM68258n.first;
                long jLongValue = ((Long) pairM68258n.second).longValue();
                this.f77034r = this.f77038v ? this.f77034r.m70804x(timeline) : MaskingTimeline.m70803z(timeline, obj, obj2);
                MaskingMediaPeriod maskingMediaPeriod3 = this.f77035s;
                if (maskingMediaPeriod3 != null) {
                    m70797G0(jLongValue);
                    MediaSource.MediaPeriodId mediaPeriodId = maskingMediaPeriod3.f77022b;
                    mediaPeriodIdM70808d = mediaPeriodId.m70808d(m70796E0(mediaPeriodId.f77055a));
                }
                this.f77038v = true;
                this.f77037u = true;
                m70662g0(this.f77034r);
                if (mediaPeriodIdM70808d != null) {
                    ((MaskingMediaPeriod) Assertions.m73586e(this.f77035s)).m70785a(mediaPeriodIdM70808d);
                }
            }
            this.f77034r = this.f77038v ? this.f77034r.m70804x(timeline) : MaskingTimeline.m70803z(timeline, Timeline.Window.f74253t, MaskingTimeline.f77039k);
        }
        mediaPeriodIdM70808d = null;
        this.f77038v = true;
        this.f77037u = true;
        m70662g0(this.f77034r);
        if (mediaPeriodIdM70808d != null) {
            ((MaskingMediaPeriod) Assertions.m73586e(this.f77035s)).m70785a(mediaPeriodIdM70808d);
        }
    }
}

package androidx.media3.exoplayer.source;

import android.util.Pair;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class MaskingMediaSource extends WrappingMediaSource {

    /* JADX INFO: renamed from: o */
    private final boolean f42629o;

    /* JADX INFO: renamed from: p */
    private final Timeline.Window f42630p;

    /* JADX INFO: renamed from: q */
    private final Timeline.Period f42631q;

    /* JADX INFO: renamed from: r */
    private MaskingTimeline f42632r;

    /* JADX INFO: renamed from: s */
    private MaskingMediaPeriod f42633s;

    /* JADX INFO: renamed from: t */
    private boolean f42634t;

    /* JADX INFO: renamed from: u */
    private boolean f42635u;

    /* JADX INFO: renamed from: v */
    private boolean f42636v;

    /* JADX INFO: loaded from: classes4.dex */
    private static final class MaskingTimeline extends ForwardingTimeline {

        /* JADX INFO: renamed from: k */
        public static final Object f42637k = new Object();

        /* JADX INFO: renamed from: i */
        private final Object f42638i;

        /* JADX INFO: renamed from: j */
        private final Object f42639j;

        private MaskingTimeline(Timeline timeline, Object obj, Object obj2) {
            super(timeline);
            this.f42638i = obj;
            this.f42639j = obj2;
        }

        /* JADX INFO: renamed from: y */
        public static MaskingTimeline m35999y(MediaItem mediaItem) {
            return new MaskingTimeline(new PlaceholderTimeline(mediaItem), Timeline.Window.f39496t, f42637k);
        }

        /* JADX INFO: renamed from: z */
        public static MaskingTimeline m36000z(Timeline timeline, Object obj, Object obj2) {
            return new MaskingTimeline(timeline, obj, obj2);
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: f */
        public int mo32281f(Object obj) {
            Object obj2;
            Timeline timeline = this.f42599h;
            if (f42637k.equals(obj) && (obj2 = this.f42639j) != null) {
                obj = obj2;
            }
            return timeline.mo32281f(obj);
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: k */
        public Timeline.Period mo32284k(int i3, Timeline.Period period, boolean z2) {
            this.f42599h.mo32284k(i3, period, z2);
            if (Util.m32981c(period.f39476c, this.f42639j) && z2) {
                period.f39476c = f42637k;
            }
            return period;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: q */
        public Object mo32288q(int i3) {
            Object objMo32288q = this.f42599h.mo32288q(i3);
            return Util.m32981c(objMo32288q, this.f42639j) ? f42637k : objMo32288q;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: s */
        public Timeline.Window mo32289s(int i3, Timeline.Window window, long j3) {
            this.f42599h.mo32289s(i3, window, j3);
            if (Util.m32981c(window.f39503b, this.f42638i)) {
                window.f39503b = Timeline.Window.f39496t;
            }
            return window;
        }

        /* JADX INFO: renamed from: x */
        public MaskingTimeline m36001x(Timeline timeline) {
            return new MaskingTimeline(timeline, this.f42638i, this.f42639j);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @VisibleForTesting
    public static final class PlaceholderTimeline extends Timeline {

        /* JADX INFO: renamed from: h */
        private final MediaItem f42640h;

        public PlaceholderTimeline(MediaItem mediaItem) {
            this.f42640h = mediaItem;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: f */
        public int mo32281f(Object obj) {
            return obj == MaskingTimeline.f42637k ? 0 : -1;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: k */
        public Timeline.Period mo32284k(int i3, Timeline.Period period, boolean z2) {
            period.m32387x(z2 ? 0 : null, z2 ? MaskingTimeline.f42637k : null, 0, C16907C.TIME_UNSET, 0L, AdPlaybackState.f38783i, true);
            return period;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: m */
        public int mo32286m() {
            return 1;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: q */
        public Object mo32288q(int i3) {
            return MaskingTimeline.f42637k;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: s */
        public Timeline.Window mo32289s(int i3, Timeline.Window window, long j3) {
            window.m32396i(Timeline.Window.f39496t, this.f42640h, null, C16907C.TIME_UNSET, C16907C.TIME_UNSET, C16907C.TIME_UNSET, false, true, null, 0L, C16907C.TIME_UNSET, 0, 0, 0L);
            window.f39514n = true;
            return window;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: t */
        public int mo32290t() {
            return 1;
        }
    }

    public MaskingMediaSource(MediaSource mediaSource, boolean z2) {
        super(mediaSource);
        this.f42629o = z2 && mediaSource.mo35870s();
        this.f42630p = new Timeline.Window();
        this.f42631q = new Timeline.Period();
        Timeline timelineMo35869l = mediaSource.mo35869l();
        if (timelineMo35869l == null) {
            this.f42632r = MaskingTimeline.m35999y(mediaSource.getMediaItem());
        } else {
            this.f42632r = MaskingTimeline.m36000z(timelineMo35869l, null, null);
            this.f42636v = true;
        }
    }

    /* JADX INFO: renamed from: E0 */
    private Object m35992E0(Object obj) {
        return (this.f42632r.f42639j == null || !this.f42632r.f42639j.equals(obj)) ? obj : MaskingTimeline.f42637k;
    }

    /* JADX INFO: renamed from: F0 */
    private Object m35993F0(Object obj) {
        return (this.f42632r.f42639j == null || !obj.equals(MaskingTimeline.f42637k)) ? obj : this.f42632r.f42639j;
    }

    /* JADX INFO: renamed from: H0 */
    private void m35994H0(long j3) {
        MaskingMediaPeriod maskingMediaPeriod = this.f42633s;
        int iMo32281f = this.f42632r.mo32281f(maskingMediaPeriod.f42620b.f42654a);
        if (iMo32281f == -1) {
            return;
        }
        long j4 = this.f42632r.m32358j(iMo32281f, this.f42631q).f39478f;
        if (j4 != C16907C.TIME_UNSET && j3 >= j4) {
            j3 = Math.max(0L, j4 - 1);
        }
        maskingMediaPeriod.m35986m(j3);
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: A */
    public void mo35145A(MediaPeriod mediaPeriod) {
        ((MaskingMediaPeriod) mediaPeriod).m35987n();
        if (mediaPeriod == this.f42633s) {
            this.f42633s = null;
        }
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    /* JADX INFO: renamed from: C0 */
    public void mo35995C0() {
        if (this.f42629o) {
            return;
        }
        this.f42634t = true;
        m36222B0();
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public MaskingMediaPeriod mo35147L(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j3);
        maskingMediaPeriod.m35988o(this.f42902m);
        if (this.f42635u) {
            maskingMediaPeriod.m35982a(mediaPeriodId.m36006a(m35993F0(mediaPeriodId.f42654a)));
        } else {
            this.f42633s = maskingMediaPeriod;
            if (!this.f42634t) {
                this.f42634t = true;
                m36222B0();
            }
        }
        return maskingMediaPeriod;
    }

    /* JADX INFO: renamed from: G0 */
    public Timeline m35997G0() {
        return this.f42632r;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: U */
    public void mo35148U(MediaItem mediaItem) {
        if (this.f42636v) {
            this.f42632r = this.f42632r.m36001x(new TimelineWithUpdatedMediaItem(this.f42632r.f42599h, mediaItem));
        } else {
            this.f42632r = MaskingTimeline.m35999y(mediaItem);
        }
        this.f42902m.mo35148U(mediaItem);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: i0 */
    public void mo35150i0() {
        this.f42635u = false;
        this.f42634t = false;
        super.mo35150i0();
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    /* JADX INFO: renamed from: t0 */
    protected MediaSource.MediaPeriodId mo35980t0(MediaSource.MediaPeriodId mediaPeriodId) {
        return mediaPeriodId.m36006a(m35992E0(mediaPeriodId.f42654a));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    /* JADX INFO: renamed from: z0 */
    protected void mo35885z0(Timeline timeline) {
        long j3;
        MediaSource.MediaPeriodId mediaPeriodIdM36006a;
        if (this.f42635u) {
            this.f42632r = this.f42632r.m36001x(timeline);
            MaskingMediaPeriod maskingMediaPeriod = this.f42633s;
            if (maskingMediaPeriod != null) {
                m35994H0(maskingMediaPeriod.m35983i());
            }
        } else {
            if (!timeline.m32362u()) {
                timeline.m32361r(0, this.f42630p);
                long jM32392e = this.f42630p.m32392e();
                Object obj = this.f42630p.f39503b;
                MaskingMediaPeriod maskingMediaPeriod2 = this.f42633s;
                if (maskingMediaPeriod2 != null) {
                    long jM35984j = maskingMediaPeriod2.m35984j();
                    this.f42632r.mo32285l(this.f42633s.f42620b.f42654a, this.f42631q);
                    long jM32381r = this.f42631q.m32381r() + jM35984j;
                    if (jM32381r != this.f42632r.m32361r(0, this.f42630p).m32392e()) {
                        j3 = jM32381r;
                    } else {
                        j3 = jM32392e;
                    }
                } else {
                    j3 = jM32392e;
                }
                Pair pairM32359n = timeline.m32359n(this.f42630p, this.f42631q, 0, j3);
                Object obj2 = pairM32359n.first;
                long jLongValue = ((Long) pairM32359n.second).longValue();
                this.f42632r = this.f42636v ? this.f42632r.m36001x(timeline) : MaskingTimeline.m36000z(timeline, obj, obj2);
                MaskingMediaPeriod maskingMediaPeriod3 = this.f42633s;
                if (maskingMediaPeriod3 != null) {
                    m35994H0(jLongValue);
                    MediaSource.MediaPeriodId mediaPeriodId = maskingMediaPeriod3.f42620b;
                    mediaPeriodIdM36006a = mediaPeriodId.m36006a(m35993F0(mediaPeriodId.f42654a));
                }
                this.f42636v = true;
                this.f42635u = true;
                m35868h0(this.f42632r);
                if (mediaPeriodIdM36006a != null) {
                    ((MaskingMediaPeriod) Assertions.m32644e(this.f42633s)).m35982a(mediaPeriodIdM36006a);
                }
            }
            this.f42632r = this.f42636v ? this.f42632r.m36001x(timeline) : MaskingTimeline.m36000z(timeline, Timeline.Window.f39496t, MaskingTimeline.f42637k);
        }
        mediaPeriodIdM36006a = null;
        this.f42636v = true;
        this.f42635u = true;
        m35868h0(this.f42632r);
        if (mediaPeriodIdM36006a != null) {
            ((MaskingMediaPeriod) Assertions.m32644e(this.f42633s)).m35982a(mediaPeriodIdM36006a);
        }
    }
}

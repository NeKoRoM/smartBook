package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.Multimap;
import com.google.common.collect.MultimapBuilder;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class MergingMediaSource extends CompositeMediaSource<Integer> {

    /* JADX INFO: renamed from: x */
    private static final MediaItem f77081x = new MediaItem.Builder().m67659e("MergingMediaSource").m67655a();

    /* JADX INFO: renamed from: m */
    private final boolean f77082m;

    /* JADX INFO: renamed from: n */
    private final boolean f77083n;

    /* JADX INFO: renamed from: o */
    private final MediaSource[] f77084o;

    /* JADX INFO: renamed from: p */
    private final Timeline[] f77085p;

    /* JADX INFO: renamed from: q */
    private final ArrayList f77086q;

    /* JADX INFO: renamed from: r */
    private final CompositeSequenceableLoaderFactory f77087r;

    /* JADX INFO: renamed from: s */
    private final Map f77088s;

    /* JADX INFO: renamed from: t */
    private final Multimap f77089t;

    /* JADX INFO: renamed from: u */
    private int f77090u;

    /* JADX INFO: renamed from: v */
    private long[][] f77091v;

    /* JADX INFO: renamed from: w */
    private IllegalMergeException f77092w;

    /* JADX INFO: loaded from: classes11.dex */
    private static final class ClippedTimeline extends ForwardingTimeline {

        /* JADX INFO: renamed from: i */
        private final long[] f77093i;

        /* JADX INFO: renamed from: j */
        private final long[] f77094j;

        public ClippedTimeline(Timeline timeline, Map map) {
            super(timeline);
            int iMo68033t = timeline.mo68033t();
            this.f77094j = new long[timeline.mo68033t()];
            Timeline.Window window = new Timeline.Window();
            for (int i3 = 0; i3 < iMo68033t; i3++) {
                this.f77094j[i3] = timeline.m68260r(i3, window).f74273p;
            }
            int iMo68032m = timeline.mo68032m();
            this.f77093i = new long[iMo68032m];
            Timeline.Period period = new Timeline.Period();
            for (int i4 = 0; i4 < iMo68032m; i4++) {
                timeline.mo67159k(i4, period, true);
                long jLongValue = ((Long) Assertions.m73586e((Long) map.get(period.f74233c))).longValue();
                long[] jArr = this.f77093i;
                jLongValue = jLongValue == Long.MIN_VALUE ? period.f74235f : jLongValue;
                jArr[i4] = jLongValue;
                long j3 = period.f74235f;
                if (j3 != C16907C.TIME_UNSET) {
                    long[] jArr2 = this.f77094j;
                    int i5 = period.f74234d;
                    jArr2[i5] = jArr2[i5] - (j3 - jLongValue);
                }
            }
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: k */
        public Timeline.Period mo67159k(int i3, Timeline.Period period, boolean z2) {
            super.mo67159k(i3, period, z2);
            period.f74235f = this.f77093i[i3];
            return period;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: s */
        public Timeline.Window mo67163s(int i3, Timeline.Window window, long j3) {
            long jMin;
            super.mo67163s(i3, window, j3);
            long j4 = this.f77094j[i3];
            window.f74273p = j4;
            if (j4 != C16907C.TIME_UNSET) {
                long j5 = window.f74272o;
                if (j5 == C16907C.TIME_UNSET) {
                    jMin = window.f74272o;
                } else {
                    jMin = Math.min(j5, j4);
                }
            } else {
                jMin = window.f74272o;
            }
            window.f74272o = jMin;
            return window;
        }
    }

    public static final class IllegalMergeException extends IOException {

        /* JADX INFO: renamed from: b */
        public final int f77095b;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Reason {
        }

        public IllegalMergeException(int i3) {
            this.f77095b = i3;
        }
    }

    public MergingMediaSource(boolean z2, boolean z3, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, MediaSource... mediaSourceArr) {
        this.f77082m = z2;
        this.f77083n = z3;
        this.f77084o = mediaSourceArr;
        this.f77087r = compositeSequenceableLoaderFactory;
        this.f77086q = new ArrayList(Arrays.asList(mediaSourceArr));
        this.f77090u = -1;
        this.f77085p = new Timeline[mediaSourceArr.length];
        this.f77091v = new long[0][];
        this.f77088s = new HashMap();
        this.f77089t = MultimapBuilder.m80785a().m80798a().mo80797e();
    }

    public MergingMediaSource(boolean z2, boolean z3, MediaSource... mediaSourceArr) {
        this(z2, z3, new DefaultCompositeSequenceableLoaderFactory(), mediaSourceArr);
    }

    public MergingMediaSource(boolean z2, MediaSource... mediaSourceArr) {
        this(z2, false, mediaSourceArr);
    }

    public MergingMediaSource(MediaSource... mediaSourceArr) {
        this(false, mediaSourceArr);
    }

    /* JADX INFO: renamed from: s0 */
    private void m70856s0() {
        Timeline.Period period = new Timeline.Period();
        for (int i3 = 0; i3 < this.f77090u; i3++) {
            long j3 = -this.f77085p[0].m68257j(i3, period).m68280r();
            int i4 = 1;
            while (true) {
                Timeline[] timelineArr = this.f77085p;
                if (i4 < timelineArr.length) {
                    this.f77091v[i3][i4] = j3 - (-timelineArr[i4].m68257j(i3, period).m68280r());
                    i4++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    private void m70857v0() {
        Timeline[] timelineArr;
        Timeline.Period period = new Timeline.Period();
        for (int i3 = 0; i3 < this.f77090u; i3++) {
            long j3 = Long.MIN_VALUE;
            int i4 = 0;
            while (true) {
                timelineArr = this.f77085p;
                if (i4 >= timelineArr.length) {
                    break;
                }
                long jM68276n = timelineArr[i4].m68257j(i3, period).m68276n();
                if (jM68276n != C16907C.TIME_UNSET) {
                    long j4 = jM68276n + this.f77091v[i3][i4];
                    if (j3 == Long.MIN_VALUE || j4 < j3) {
                        j3 = j4;
                    }
                }
                i4++;
            }
            Object objMo67162q = timelineArr[0].mo67162q(i3);
            this.f77088s.put(objMo67162q, Long.valueOf(j3));
            Iterator it = this.f77089t.mo80227s(objMo67162q).iterator();
            while (it.hasNext()) {
                ((ClippingMediaPeriod) it.next()).m70680l(0L, j3);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: E */
    public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        int length = this.f77084o.length;
        MediaPeriod[] mediaPeriodArr = new MediaPeriod[length];
        int iMo67156f = this.f77085p[0].mo67156f(mediaPeriodId.f77055a);
        for (int i3 = 0; i3 < length; i3++) {
            mediaPeriodArr[i3] = this.f77084o[i3].mo70684E(mediaPeriodId.m70808d(this.f77085p[i3].mo67162q(iMo67156f)), allocator, j3 - this.f77091v[iMo67156f][i3]);
        }
        MergingMediaPeriod mergingMediaPeriod = new MergingMediaPeriod(this.f77087r, this.f77091v[iMo67156f], mediaPeriodArr);
        if (!this.f77083n) {
            return mergingMediaPeriod;
        }
        ClippingMediaPeriod clippingMediaPeriod = new ClippingMediaPeriod(mergingMediaPeriod, true, 0L, ((Long) Assertions.m73586e((Long) this.f77088s.get(mediaPeriodId.f77055a))).longValue());
        this.f77089t.put(mediaPeriodId.f77055a, clippingMediaPeriod);
        return clippingMediaPeriod;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
        if (this.f77083n) {
            ClippingMediaPeriod clippingMediaPeriod = (ClippingMediaPeriod) mediaPeriod;
            for (Map.Entry entry : this.f77089t.mo79632b()) {
                if (((ClippingMediaPeriod) entry.getValue()).equals(clippingMediaPeriod)) {
                    this.f77089t.remove(entry.getKey(), entry.getValue());
                    break;
                }
            }
            mediaPeriod = clippingMediaPeriod.f76889b;
        }
        MergingMediaPeriod mergingMediaPeriod = (MergingMediaPeriod) mediaPeriod;
        int i3 = 0;
        while (true) {
            MediaSource[] mediaSourceArr = this.f77084o;
            if (i3 >= mediaSourceArr.length) {
                return;
            }
            mediaSourceArr[i3].mo70685N(mergingMediaPeriod.m70843a(i3));
            i3++;
        }
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: f0 */
    protected void mo70661f0(TransferListener transferListener) {
        super.mo70661f0(transferListener);
        for (int i3 = 0; i3 < this.f77084o.length; i3++) {
            m70696q0(Integer.valueOf(i3), this.f77084o[i3]);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        MediaSource[] mediaSourceArr = this.f77084o;
        return mediaSourceArr.length > 0 ? mediaSourceArr[0].getMediaItem() : f77081x;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: h0 */
    protected void mo70663h0() {
        super.mo70663h0();
        Arrays.fill(this.f77085p, (Object) null);
        this.f77090u = -1;
        this.f77092w = null;
        this.f77086q.clear();
        Collections.addAll(this.f77086q, this.f77084o);
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws IllegalMergeException {
        IllegalMergeException illegalMergeException = this.f77092w;
        if (illegalMergeException != null) {
            throw illegalMergeException;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public MediaSource.MediaPeriodId mo70692l0(Integer num, MediaSource.MediaPeriodId mediaPeriodId) {
        if (num.intValue() == 0) {
            return mediaPeriodId;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public void m70689o0(Integer num, MediaSource mediaSource, Timeline timeline) {
        if (this.f77092w != null) {
            return;
        }
        if (this.f77090u == -1) {
            this.f77090u = timeline.mo68032m();
        } else if (timeline.mo68032m() != this.f77090u) {
            this.f77092w = new IllegalMergeException(0);
            return;
        }
        if (this.f77091v.length == 0) {
            this.f77091v = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f77090u, this.f77085p.length);
        }
        this.f77086q.remove(mediaSource);
        this.f77085p[num.intValue()] = timeline;
        if (this.f77086q.isEmpty()) {
            if (this.f77082m) {
                m70856s0();
            }
            Timeline clippedTimeline = this.f77085p[0];
            if (this.f77083n) {
                m70857v0();
                clippedTimeline = new ClippedTimeline(clippedTimeline, this.f77088s);
            }
            m70662g0(clippedTimeline);
        }
    }
}

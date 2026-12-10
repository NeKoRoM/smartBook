package androidx.media3.exoplayer.source;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.upstream.Allocator;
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

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class MergingMediaSource extends CompositeMediaSource<Integer> {

    /* JADX INFO: renamed from: x */
    private static final MediaItem f42675x = new MediaItem.Builder().m31939e("MergingMediaSource").m31935a();

    /* JADX INFO: renamed from: m */
    private final boolean f42676m;

    /* JADX INFO: renamed from: n */
    private final boolean f42677n;

    /* JADX INFO: renamed from: o */
    private final MediaSource[] f42678o;

    /* JADX INFO: renamed from: p */
    private final Timeline[] f42679p;

    /* JADX INFO: renamed from: q */
    private final ArrayList f42680q;

    /* JADX INFO: renamed from: r */
    private final CompositeSequenceableLoaderFactory f42681r;

    /* JADX INFO: renamed from: s */
    private final Map f42682s;

    /* JADX INFO: renamed from: t */
    private final Multimap f42683t;

    /* JADX INFO: renamed from: u */
    private int f42684u;

    /* JADX INFO: renamed from: v */
    private long[][] f42685v;

    /* JADX INFO: renamed from: w */
    private IllegalMergeException f42686w;

    /* JADX INFO: loaded from: classes4.dex */
    private static final class ClippedTimeline extends ForwardingTimeline {

        /* JADX INFO: renamed from: i */
        private final long[] f42687i;

        /* JADX INFO: renamed from: j */
        private final long[] f42688j;

        public ClippedTimeline(Timeline timeline, Map map) {
            super(timeline);
            int iMo32290t = timeline.mo32290t();
            this.f42688j = new long[timeline.mo32290t()];
            Timeline.Window window = new Timeline.Window();
            for (int i3 = 0; i3 < iMo32290t; i3++) {
                this.f42688j[i3] = timeline.m32361r(i3, window).f39516p;
            }
            int iMo32286m = timeline.mo32286m();
            this.f42687i = new long[iMo32286m];
            Timeline.Period period = new Timeline.Period();
            for (int i4 = 0; i4 < iMo32286m; i4++) {
                timeline.mo32284k(i4, period, true);
                long jLongValue = ((Long) Assertions.m32644e((Long) map.get(period.f39476c))).longValue();
                long[] jArr = this.f42687i;
                jLongValue = jLongValue == Long.MIN_VALUE ? period.f39478f : jLongValue;
                jArr[i4] = jLongValue;
                long j3 = period.f39478f;
                if (j3 != C16907C.TIME_UNSET) {
                    long[] jArr2 = this.f42688j;
                    int i5 = period.f39477d;
                    jArr2[i5] = jArr2[i5] - (j3 - jLongValue);
                }
            }
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: k */
        public Timeline.Period mo32284k(int i3, Timeline.Period period, boolean z2) {
            super.mo32284k(i3, period, z2);
            period.f39478f = this.f42687i[i3];
            return period;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: s */
        public Timeline.Window mo32289s(int i3, Timeline.Window window, long j3) {
            long jMin;
            super.mo32289s(i3, window, j3);
            long j4 = this.f42688j[i3];
            window.f39516p = j4;
            if (j4 != C16907C.TIME_UNSET) {
                long j5 = window.f39515o;
                if (j5 == C16907C.TIME_UNSET) {
                    jMin = window.f39515o;
                } else {
                    jMin = Math.min(j5, j4);
                }
            } else {
                jMin = window.f39515o;
            }
            window.f39515o = jMin;
            return window;
        }
    }

    public static final class IllegalMergeException extends IOException {

        /* JADX INFO: renamed from: b */
        public final int f42689b;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Reason {
        }

        public IllegalMergeException(int i3) {
            this.f42689b = i3;
        }
    }

    public MergingMediaSource(boolean z2, boolean z3, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, MediaSource... mediaSourceArr) {
        this.f42676m = z2;
        this.f42677n = z3;
        this.f42678o = mediaSourceArr;
        this.f42681r = compositeSequenceableLoaderFactory;
        this.f42680q = new ArrayList(Arrays.asList(mediaSourceArr));
        this.f42684u = -1;
        this.f42679p = new Timeline[mediaSourceArr.length];
        this.f42685v = new long[0][];
        this.f42682s = new HashMap();
        this.f42683t = MultimapBuilder.m80785a().m80798a().mo80797e();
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

    /* JADX INFO: renamed from: t0 */
    private void m36051t0() {
        Timeline.Period period = new Timeline.Period();
        for (int i3 = 0; i3 < this.f42684u; i3++) {
            long j3 = -this.f42679p[0].m32358j(i3, period).m32381r();
            int i4 = 1;
            while (true) {
                Timeline[] timelineArr = this.f42679p;
                if (i4 < timelineArr.length) {
                    this.f42685v[i3][i4] = j3 - (-timelineArr[i4].m32358j(i3, period).m32381r());
                    i4++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    private void m36052w0() {
        Timeline[] timelineArr;
        Timeline.Period period = new Timeline.Period();
        for (int i3 = 0; i3 < this.f42684u; i3++) {
            long j3 = Long.MIN_VALUE;
            int i4 = 0;
            while (true) {
                timelineArr = this.f42679p;
                if (i4 >= timelineArr.length) {
                    break;
                }
                long jM32377n = timelineArr[i4].m32358j(i3, period).m32377n();
                if (jM32377n != C16907C.TIME_UNSET) {
                    long j4 = jM32377n + this.f42685v[i3][i4];
                    if (j3 == Long.MIN_VALUE || j4 < j3) {
                        j3 = j4;
                    }
                }
                i4++;
            }
            Object objMo32288q = timelineArr[0].mo32288q(i3);
            this.f42682s.put(objMo32288q, Long.valueOf(j3));
            Iterator it = this.f42683t.mo80227s(objMo32288q).iterator();
            while (it.hasNext()) {
                ((ClippingMediaPeriod) it.next()).m35882m(0L, j3);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: A */
    public void mo35145A(MediaPeriod mediaPeriod) {
        if (this.f42677n) {
            ClippingMediaPeriod clippingMediaPeriod = (ClippingMediaPeriod) mediaPeriod;
            for (Map.Entry entry : this.f42683t.mo79632b()) {
                if (((ClippingMediaPeriod) entry.getValue()).equals(clippingMediaPeriod)) {
                    this.f42683t.remove(entry.getKey(), entry.getValue());
                    break;
                }
            }
            mediaPeriod = clippingMediaPeriod.f42486b;
        }
        MergingMediaPeriod mergingMediaPeriod = (MergingMediaPeriod) mediaPeriod;
        int i3 = 0;
        while (true) {
            MediaSource[] mediaSourceArr = this.f42678o;
            if (i3 >= mediaSourceArr.length) {
                return;
            }
            mediaSourceArr[i3].mo35145A(mergingMediaPeriod.m36042a(i3));
            i3++;
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: L */
    public MediaPeriod mo35147L(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        int length = this.f42678o.length;
        MediaPeriod[] mediaPeriodArr = new MediaPeriod[length];
        int iMo32281f = this.f42679p[0].mo32281f(mediaPeriodId.f42654a);
        for (int i3 = 0; i3 < length; i3++) {
            mediaPeriodArr[i3] = this.f42678o[i3].mo35147L(mediaPeriodId.m36006a(this.f42679p[i3].mo32288q(iMo32281f)), allocator, j3 - this.f42685v[iMo32281f][i3]);
        }
        MergingMediaPeriod mergingMediaPeriod = new MergingMediaPeriod(this.f42681r, this.f42685v[iMo32281f], mediaPeriodArr);
        if (!this.f42677n) {
            return mergingMediaPeriod;
        }
        ClippingMediaPeriod clippingMediaPeriod = new ClippingMediaPeriod(mergingMediaPeriod, true, 0L, ((Long) Assertions.m32644e((Long) this.f42682s.get(mediaPeriodId.f42654a))).longValue());
        this.f42683t.put(mediaPeriodId.f42654a, clippingMediaPeriod);
        return clippingMediaPeriod;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: U */
    public void mo35148U(MediaItem mediaItem) {
        this.f42678o[0].mo35148U(mediaItem);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: g0 */
    protected void mo35149g0(TransferListener transferListener) {
        super.mo35149g0(transferListener);
        for (int i3 = 0; i3 < this.f42678o.length; i3++) {
            m35895r0(Integer.valueOf(i3), this.f42678o[i3]);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public MediaItem getMediaItem() {
        MediaSource[] mediaSourceArr = this.f42678o;
        return mediaSourceArr.length > 0 ? mediaSourceArr[0].getMediaItem() : f42675x;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: i0 */
    protected void mo35150i0() {
        super.mo35150i0();
        Arrays.fill(this.f42679p, (Object) null);
        this.f42684u = -1;
        this.f42686w = null;
        this.f42680q.clear();
        Collections.addAll(this.f42680q, this.f42678o);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws IllegalMergeException {
        IllegalMergeException illegalMergeException = this.f42686w;
        if (illegalMergeException != null) {
            throw illegalMergeException;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public MediaSource.MediaPeriodId mo35891m0(Integer num, MediaSource.MediaPeriodId mediaPeriodId) {
        if (num.intValue() == 0) {
            return mediaPeriodId;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public void m35888p0(Integer num, MediaSource mediaSource, Timeline timeline) {
        if (this.f42686w != null) {
            return;
        }
        if (this.f42684u == -1) {
            this.f42684u = timeline.mo32286m();
        } else if (timeline.mo32286m() != this.f42684u) {
            this.f42686w = new IllegalMergeException(0);
            return;
        }
        if (this.f42685v.length == 0) {
            this.f42685v = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f42684u, this.f42679p.length);
        }
        this.f42680q.remove(mediaSource);
        this.f42679p[num.intValue()] = timeline;
        if (this.f42680q.isEmpty()) {
            if (this.f42676m) {
                m36051t0();
            }
            Timeline clippedTimeline = this.f42679p[0];
            if (this.f42677n) {
                m36052w0();
                clippedTimeline = new ClippedTimeline(clippedTimeline, this.f42682s);
            }
            m35868h0(clippedTimeline);
        }
    }
}

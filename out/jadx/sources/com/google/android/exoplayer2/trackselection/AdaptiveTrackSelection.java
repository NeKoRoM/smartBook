package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.ListMultimap;
import com.google.common.collect.MultimapBuilder;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class AdaptiveTrackSelection extends BaseTrackSelection {

    /* JADX INFO: renamed from: h */
    private final BandwidthMeter f79207h;

    /* JADX INFO: renamed from: i */
    private final long f79208i;

    /* JADX INFO: renamed from: j */
    private final long f79209j;

    /* JADX INFO: renamed from: k */
    private final long f79210k;

    /* JADX INFO: renamed from: l */
    private final int f79211l;

    /* JADX INFO: renamed from: m */
    private final int f79212m;

    /* JADX INFO: renamed from: n */
    private final float f79213n;

    /* JADX INFO: renamed from: o */
    private final float f79214o;

    /* JADX INFO: renamed from: p */
    private final ImmutableList f79215p;

    /* JADX INFO: renamed from: q */
    private final Clock f79216q;

    /* JADX INFO: renamed from: r */
    private float f79217r;

    /* JADX INFO: renamed from: s */
    private int f79218s;

    /* JADX INFO: renamed from: t */
    private int f79219t;

    /* JADX INFO: renamed from: u */
    private long f79220u;

    /* JADX INFO: renamed from: v */
    private MediaChunk f79221v;

    /* JADX INFO: renamed from: w */
    private long f79222w;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class AdaptationCheckpoint {

        /* JADX INFO: renamed from: a */
        public final long f79223a;

        /* JADX INFO: renamed from: b */
        public final long f79224b;

        public AdaptationCheckpoint(long j3, long j4) {
            this.f79223a = j3;
            this.f79224b = j4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AdaptationCheckpoint)) {
                return false;
            }
            AdaptationCheckpoint adaptationCheckpoint = (AdaptationCheckpoint) obj;
            return this.f79223a == adaptationCheckpoint.f79223a && this.f79224b == adaptationCheckpoint.f79224b;
        }

        public int hashCode() {
            return (((int) this.f79223a) * 31) + ((int) this.f79224b);
        }
    }

    public static class Factory implements ExoTrackSelection.Factory {

        /* JADX INFO: renamed from: a */
        private final int f79225a;

        /* JADX INFO: renamed from: b */
        private final int f79226b;

        /* JADX INFO: renamed from: c */
        private final int f79227c;

        /* JADX INFO: renamed from: d */
        private final int f79228d;

        /* JADX INFO: renamed from: e */
        private final int f79229e;

        /* JADX INFO: renamed from: f */
        private final float f79230f;

        /* JADX INFO: renamed from: g */
        private final float f79231g;

        /* JADX INFO: renamed from: h */
        private final Clock f79232h;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection.Factory
        /* JADX INFO: renamed from: a */
        public final ExoTrackSelection[] mo70471a(ExoTrackSelection.Definition[] definitionArr, BandwidthMeter bandwidthMeter, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
            ImmutableList immutableListM72596p = AdaptiveTrackSelection.m72596p(definitionArr);
            ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
            for (int i3 = 0; i3 < definitionArr.length; i3++) {
                ExoTrackSelection.Definition definition = definitionArr[i3];
                if (definition != null) {
                    int[] iArr = definition.f79365b;
                    if (iArr.length != 0) {
                        exoTrackSelectionArr[i3] = iArr.length == 1 ? new FixedTrackSelection(definition.f79364a, iArr[0], definition.f79366c) : m72607b(definition.f79364a, iArr, definition.f79366c, bandwidthMeter, (ImmutableList) immutableListM72596p.get(i3));
                    }
                }
            }
            return exoTrackSelectionArr;
        }

        /* JADX INFO: renamed from: b */
        protected AdaptiveTrackSelection m72607b(TrackGroup trackGroup, int[] iArr, int i3, BandwidthMeter bandwidthMeter, ImmutableList immutableList) {
            return new AdaptiveTrackSelection(trackGroup, iArr, i3, bandwidthMeter, this.f79225a, this.f79226b, this.f79227c, this.f79228d, this.f79229e, this.f79230f, this.f79231g, immutableList, this.f79232h);
        }
    }

    protected AdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, int i3, BandwidthMeter bandwidthMeter, long j3, long j4, long j5, int i4, int i5, float f3, float f4, List list, Clock clock) {
        long j6;
        super(trackGroup, iArr, i3);
        if (j5 < j3) {
            Log.m73742i("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j6 = j3;
        } else {
            j6 = j5;
        }
        this.f79207h = bandwidthMeter;
        this.f79208i = j3 * 1000;
        this.f79209j = j4 * 1000;
        this.f79210k = j6 * 1000;
        this.f79211l = i4;
        this.f79212m = i5;
        this.f79213n = f3;
        this.f79214o = f4;
        this.f79215p = ImmutableList.m80205u(list);
        this.f79216q = clock;
        this.f79217r = 1.0f;
        this.f79219t = 0;
        this.f79220u = C16907C.TIME_UNSET;
        this.f79222w = Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: m */
    private static void m72594m(List list, long[] jArr) {
        long j3 = 0;
        for (long j4 : jArr) {
            j3 += j4;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            ImmutableList.Builder builder = (ImmutableList.Builder) list.get(i3);
            if (builder != null) {
                builder.mo80186a(new AdaptationCheckpoint(j3, jArr[i3]));
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private int m72595o(long j3, long j4) {
        long jM72597q = m72597q(j4);
        int i3 = 0;
        for (int i4 = 0; i4 < this.f79234b; i4++) {
            if (j3 == Long.MIN_VALUE || !mo70846b(i4, j3)) {
                Format format = getFormat(i4);
                if (m72604n(format, format.f73593j, jM72597q)) {
                    return i4;
                }
                i3 = i4;
            }
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public static ImmutableList m72596p(ExoTrackSelection.Definition[] definitionArr) {
        ArrayList arrayList = new ArrayList();
        for (ExoTrackSelection.Definition definition : definitionArr) {
            if (definition == null || definition.f79365b.length <= 1) {
                arrayList.add(null);
            } else {
                ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
                builderM80202o.mo80186a(new AdaptationCheckpoint(0L, 0L));
                arrayList.add(builderM80202o);
            }
        }
        long[][] jArrM72600u = m72600u(definitionArr);
        int[] iArr = new int[jArrM72600u.length];
        long[] jArr = new long[jArrM72600u.length];
        for (int i3 = 0; i3 < jArrM72600u.length; i3++) {
            long[] jArr2 = jArrM72600u[i3];
            jArr[i3] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        m72594m(arrayList, jArr);
        ImmutableList immutableListM72601v = m72601v(jArrM72600u);
        for (int i4 = 0; i4 < immutableListM72601v.size(); i4++) {
            int iIntValue = ((Integer) immutableListM72601v.get(i4)).intValue();
            int i5 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i5;
            jArr[iIntValue] = jArrM72600u[iIntValue][i5];
            m72594m(arrayList, jArr);
        }
        for (int i6 = 0; i6 < definitionArr.length; i6++) {
            if (arrayList.get(i6) != null) {
                jArr[i6] = jArr[i6] * 2;
            }
        }
        m72594m(arrayList, jArr);
        ImmutableList.Builder builderM80202o2 = ImmutableList.m80202o();
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ImmutableList.Builder builder = (ImmutableList.Builder) arrayList.get(i7);
            builderM80202o2.mo80186a(builder == null ? ImmutableList.m80208z() : builder.m80218m());
        }
        return builderM80202o2.m80218m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    private long m72597q(long j3) {
        long jM72602w = m72602w(j3);
        if (this.f79215p.isEmpty()) {
            return jM72602w;
        }
        int i3 = 1;
        while (i3 < this.f79215p.size() - 1 && ((AdaptationCheckpoint) this.f79215p.get(i3)).f79223a < jM72602w) {
            i3++;
        }
        AdaptationCheckpoint adaptationCheckpoint = (AdaptationCheckpoint) this.f79215p.get(i3 - 1);
        AdaptationCheckpoint adaptationCheckpoint2 = (AdaptationCheckpoint) this.f79215p.get(i3);
        long j4 = adaptationCheckpoint.f79223a;
        float f3 = (jM72602w - j4) / (adaptationCheckpoint2.f79223a - j4);
        long j5 = adaptationCheckpoint.f79224b;
        return j5 + ((long) (f3 * (adaptationCheckpoint2.f79224b - j5)));
    }

    /* JADX INFO: renamed from: r */
    private long m72598r(List list) {
        if (list.isEmpty()) {
            return C16907C.TIME_UNSET;
        }
        MediaChunk mediaChunk = (MediaChunk) Iterables.m80393i(list);
        long j3 = mediaChunk.f77445g;
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        long j4 = mediaChunk.f77446h;
        return j4 != C16907C.TIME_UNSET ? j4 - j3 : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: t */
    private long m72599t(MediaChunkIterator[] mediaChunkIteratorArr, List list) {
        int i3 = this.f79218s;
        if (i3 < mediaChunkIteratorArr.length && mediaChunkIteratorArr[i3].next()) {
            MediaChunkIterator mediaChunkIterator = mediaChunkIteratorArr[this.f79218s];
            return mediaChunkIterator.mo71225a() - mediaChunkIterator.mo71226b();
        }
        for (MediaChunkIterator mediaChunkIterator2 : mediaChunkIteratorArr) {
            if (mediaChunkIterator2.next()) {
                return mediaChunkIterator2.mo71225a() - mediaChunkIterator2.mo71226b();
            }
        }
        return m72598r(list);
    }

    /* JADX INFO: renamed from: u */
    private static long[][] m72600u(ExoTrackSelection.Definition[] definitionArr) {
        long[][] jArr = new long[definitionArr.length][];
        for (int i3 = 0; i3 < definitionArr.length; i3++) {
            ExoTrackSelection.Definition definition = definitionArr[i3];
            if (definition == null) {
                jArr[i3] = new long[0];
            } else {
                jArr[i3] = new long[definition.f79365b.length];
                int i4 = 0;
                while (true) {
                    int[] iArr = definition.f79365b;
                    if (i4 >= iArr.length) {
                        break;
                    }
                    long j3 = definition.f79364a.m71032c(iArr[i4]).f73593j;
                    long[] jArr2 = jArr[i3];
                    if (j3 == -1) {
                        j3 = 0;
                    }
                    jArr2[i4] = j3;
                    i4++;
                }
                Arrays.sort(jArr[i3]);
            }
        }
        return jArr;
    }

    /* JADX INFO: renamed from: v */
    private static ImmutableList m72601v(long[][] jArr) {
        ListMultimap listMultimapMo80797e = MultimapBuilder.m80787c().m80798a().mo80797e();
        for (int i3 = 0; i3 < jArr.length; i3++) {
            long[] jArr2 = jArr[i3];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i4 = 0;
                while (true) {
                    long[] jArr3 = jArr[i3];
                    double dLog = 0.0d;
                    if (i4 >= jArr3.length) {
                        break;
                    }
                    long j3 = jArr3[i4];
                    if (j3 != -1) {
                        dLog = Math.log(j3);
                    }
                    dArr[i4] = dLog;
                    i4++;
                }
                int i5 = length - 1;
                double d3 = dArr[i5] - dArr[0];
                int i6 = 0;
                while (i6 < i5) {
                    double d4 = dArr[i6];
                    i6++;
                    listMultimapMo80797e.put(Double.valueOf(d3 == 0.0d ? 1.0d : (((d4 + dArr[i6]) * 0.5d) - dArr[0]) / d3), Integer.valueOf(i3));
                }
            }
        }
        return ImmutableList.m80205u(listMultimapMo80797e.values());
    }

    /* JADX INFO: renamed from: w */
    private long m72602w(long j3) {
        long bitrateEstimate = this.f79207h.getBitrateEstimate();
        this.f79222w = bitrateEstimate;
        long j4 = (long) (bitrateEstimate * this.f79213n);
        long jMo70472a = this.f79207h.mo70472a();
        if (jMo70472a == C16907C.TIME_UNSET || j3 == C16907C.TIME_UNSET) {
            return (long) (j4 / this.f79217r);
        }
        float f3 = j3;
        return (long) ((j4 * Math.max((f3 / this.f79217r) - jMo70472a, 0.0f)) / f3);
    }

    /* JADX INFO: renamed from: x */
    private long m72603x(long j3, long j4) {
        if (j3 == C16907C.TIME_UNSET) {
            return this.f79208i;
        }
        if (j4 != C16907C.TIME_UNSET) {
            j3 -= j4;
        }
        return Math.min((long) (j3 * this.f79214o), this.f79208i);
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: a */
    public long mo70845a() {
        return this.f79222w;
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public void disable() {
        this.f79221v = null;
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public void enable() {
        this.f79220u = C16907C.TIME_UNSET;
        this.f79221v = null;
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public int evaluateQueueSize(long j3, List list) {
        int i3;
        int i4;
        long jElapsedRealtime = this.f79216q.elapsedRealtime();
        if (!m72606y(jElapsedRealtime, list)) {
            return list.size();
        }
        this.f79220u = jElapsedRealtime;
        this.f79221v = list.isEmpty() ? null : (MediaChunk) Iterables.m80393i(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jM74013b0 = Util.m74013b0(((MediaChunk) list.get(size - 1)).f77445g - j3, this.f79217r);
        long jM72605s = m72605s();
        if (jM74013b0 < jM72605s) {
            return size;
        }
        Format format = getFormat(m72595o(jElapsedRealtime, m72598r(list)));
        for (int i5 = 0; i5 < size; i5++) {
            MediaChunk mediaChunk = (MediaChunk) list.get(i5);
            Format format2 = mediaChunk.f77442d;
            if (Util.m74013b0(mediaChunk.f77445g - j3, this.f79217r) >= jM72605s && format2.f73593j < format.f73593j && (i3 = format2.f73603t) != -1 && i3 <= this.f79212m && (i4 = format2.f73602s) != -1 && i4 <= this.f79211l && i3 < format.f73603t) {
                return i5;
            }
        }
        return size;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public int getSelectedIndex() {
        return this.f79218s;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public Object getSelectionData() {
        return null;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public int getSelectionReason() {
        return this.f79219t;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: h */
    public void mo70470h(long j3, long j4, long j5, List list, MediaChunkIterator[] mediaChunkIteratorArr) {
        long jElapsedRealtime = this.f79216q.elapsedRealtime();
        long jM72599t = m72599t(mediaChunkIteratorArr, list);
        int i3 = this.f79219t;
        if (i3 == 0) {
            this.f79219t = 1;
            this.f79218s = m72595o(jElapsedRealtime, jM72599t);
            return;
        }
        int i4 = this.f79218s;
        int iMo70852i = list.isEmpty() ? -1 : mo70852i(((MediaChunk) Iterables.m80393i(list)).f77442d);
        if (iMo70852i != -1) {
            i3 = ((MediaChunk) Iterables.m80393i(list)).f77443e;
            i4 = iMo70852i;
        }
        int iM72595o = m72595o(jElapsedRealtime, jM72599t);
        if (iM72595o != i4 && !mo70846b(i4, jElapsedRealtime)) {
            Format format = getFormat(i4);
            Format format2 = getFormat(iM72595o);
            long jM72603x = m72603x(j5, jM72599t);
            int i5 = format2.f73593j;
            int i6 = format.f73593j;
            if ((i5 > i6 && j4 < jM72603x) || (i5 < i6 && j4 >= this.f79209j)) {
                iM72595o = i4;
            }
        }
        if (iM72595o != i4) {
            i3 = 3;
        }
        this.f79219t = i3;
        this.f79218s = iM72595o;
    }

    /* JADX INFO: renamed from: n */
    protected boolean m72604n(Format format, int i3, long j3) {
        return ((long) i3) <= j3;
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public void onPlaybackSpeed(float f3) {
        this.f79217r = f3;
    }

    /* JADX INFO: renamed from: s */
    protected long m72605s() {
        return this.f79210k;
    }

    /* JADX INFO: renamed from: y */
    protected boolean m72606y(long j3, List list) {
        long j4 = this.f79220u;
        return j4 == C16907C.TIME_UNSET || j3 - j4 >= 1000 || !(list.isEmpty() || ((MediaChunk) Iterables.m80393i(list)).equals(this.f79221v));
    }
}

package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.Format;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.source.chunk.MediaChunkIterator;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.ListMultimap;
import com.google.common.collect.MultimapBuilder;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class AdaptiveTrackSelection extends BaseTrackSelection {

    /* JADX INFO: renamed from: h */
    private final BandwidthMeter f43163h;

    /* JADX INFO: renamed from: i */
    private final long f43164i;

    /* JADX INFO: renamed from: j */
    private final long f43165j;

    /* JADX INFO: renamed from: k */
    private final long f43166k;

    /* JADX INFO: renamed from: l */
    private final int f43167l;

    /* JADX INFO: renamed from: m */
    private final int f43168m;

    /* JADX INFO: renamed from: n */
    private final float f43169n;

    /* JADX INFO: renamed from: o */
    private final float f43170o;

    /* JADX INFO: renamed from: p */
    private final ImmutableList f43171p;

    /* JADX INFO: renamed from: q */
    private final Clock f43172q;

    /* JADX INFO: renamed from: r */
    private float f43173r;

    /* JADX INFO: renamed from: s */
    private int f43174s;

    /* JADX INFO: renamed from: t */
    private int f43175t;

    /* JADX INFO: renamed from: u */
    private long f43176u;

    /* JADX INFO: renamed from: v */
    private MediaChunk f43177v;

    /* JADX INFO: renamed from: w */
    private long f43178w;

    /* JADX INFO: loaded from: classes7.dex */
    public static final class AdaptationCheckpoint {

        /* JADX INFO: renamed from: a */
        public final long f43179a;

        /* JADX INFO: renamed from: b */
        public final long f43180b;

        public AdaptationCheckpoint(long j3, long j4) {
            this.f43179a = j3;
            this.f43180b = j4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AdaptationCheckpoint)) {
                return false;
            }
            AdaptationCheckpoint adaptationCheckpoint = (AdaptationCheckpoint) obj;
            return this.f43179a == adaptationCheckpoint.f43179a && this.f43180b == adaptationCheckpoint.f43180b;
        }

        public int hashCode() {
            return (((int) this.f43179a) * 31) + ((int) this.f43180b);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class Factory implements ExoTrackSelection.Factory {

        /* JADX INFO: renamed from: a */
        private final int f43181a;

        /* JADX INFO: renamed from: b */
        private final int f43182b;

        /* JADX INFO: renamed from: c */
        private final int f43183c;

        /* JADX INFO: renamed from: d */
        private final int f43184d;

        /* JADX INFO: renamed from: e */
        private final int f43185e;

        /* JADX INFO: renamed from: f */
        private final float f43186f;

        /* JADX INFO: renamed from: g */
        private final float f43187g;

        /* JADX INFO: renamed from: h */
        private final Clock f43188h;

        public Factory() {
            this(10000, 25000, 25000, 0.7f);
        }

        public Factory(int i3, int i4, int i5, float f3) {
            this(i3, i4, i5, 1279, 719, f3, 0.75f, Clock.f39840a);
        }

        public Factory(int i3, int i4, int i5, int i6, int i7, float f3, float f4, Clock clock) {
            this.f43181a = i3;
            this.f43182b = i4;
            this.f43183c = i5;
            this.f43184d = i6;
            this.f43185e = i7;
            this.f43186f = f3;
            this.f43187g = f4;
            this.f43188h = clock;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection.Factory
        /* JADX INFO: renamed from: a */
        public final ExoTrackSelection[] mo35670a(ExoTrackSelection.Definition[] definitionArr, BandwidthMeter bandwidthMeter, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
            ImmutableList immutableListM36451p = AdaptiveTrackSelection.m36451p(definitionArr);
            ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
            for (int i3 = 0; i3 < definitionArr.length; i3++) {
                ExoTrackSelection.Definition definition = definitionArr[i3];
                if (definition != null) {
                    int[] iArr = definition.f43325b;
                    if (iArr.length != 0) {
                        exoTrackSelectionArr[i3] = iArr.length == 1 ? new FixedTrackSelection(definition.f43324a, iArr[0], definition.f43326c) : m36462b(definition.f43324a, iArr, definition.f43326c, bandwidthMeter, (ImmutableList) immutableListM36451p.get(i3));
                    }
                }
            }
            return exoTrackSelectionArr;
        }

        /* JADX INFO: renamed from: b */
        protected AdaptiveTrackSelection m36462b(TrackGroup trackGroup, int[] iArr, int i3, BandwidthMeter bandwidthMeter, ImmutableList immutableList) {
            return new AdaptiveTrackSelection(trackGroup, iArr, i3, bandwidthMeter, this.f43181a, this.f43182b, this.f43183c, this.f43184d, this.f43185e, this.f43186f, this.f43187g, immutableList, this.f43188h);
        }
    }

    protected AdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, int i3, BandwidthMeter bandwidthMeter, long j3, long j4, long j5, int i4, int i5, float f3, float f4, List list, Clock clock) {
        long j6;
        super(trackGroup, iArr, i3);
        if (j5 < j3) {
            Log.m32767i("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j6 = j3;
        } else {
            j6 = j5;
        }
        this.f43163h = bandwidthMeter;
        this.f43164i = j3 * 1000;
        this.f43165j = j4 * 1000;
        this.f43166k = j6 * 1000;
        this.f43167l = i4;
        this.f43168m = i5;
        this.f43169n = f3;
        this.f43170o = f4;
        this.f43171p = ImmutableList.m80205u(list);
        this.f43172q = clock;
        this.f43173r = 1.0f;
        this.f43175t = 0;
        this.f43176u = C16907C.TIME_UNSET;
        this.f43178w = -2147483647L;
    }

    /* JADX INFO: renamed from: m */
    private static void m36449m(List list, long[] jArr) {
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
    private int m36450o(long j3, long j4) {
        long jM36452q = m36452q(j4);
        int i3 = 0;
        for (int i4 = 0; i4 < this.f43190b; i4++) {
            if (j3 == Long.MIN_VALUE || !mo36045b(i4, j3)) {
                Format format = getFormat(i4);
                if (m36459n(format, format.f38943j, jM36452q)) {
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
    public static ImmutableList m36451p(ExoTrackSelection.Definition[] definitionArr) {
        ArrayList arrayList = new ArrayList();
        for (ExoTrackSelection.Definition definition : definitionArr) {
            if (definition == null || definition.f43325b.length <= 1) {
                arrayList.add(null);
            } else {
                ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
                builderM80202o.mo80186a(new AdaptationCheckpoint(0L, 0L));
                arrayList.add(builderM80202o);
            }
        }
        long[][] jArrM36455u = m36455u(definitionArr);
        int[] iArr = new int[jArrM36455u.length];
        long[] jArr = new long[jArrM36455u.length];
        for (int i3 = 0; i3 < jArrM36455u.length; i3++) {
            long[] jArr2 = jArrM36455u[i3];
            jArr[i3] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        m36449m(arrayList, jArr);
        ImmutableList immutableListM36456v = m36456v(jArrM36455u);
        for (int i4 = 0; i4 < immutableListM36456v.size(); i4++) {
            int iIntValue = ((Integer) immutableListM36456v.get(i4)).intValue();
            int i5 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i5;
            jArr[iIntValue] = jArrM36455u[iIntValue][i5];
            m36449m(arrayList, jArr);
        }
        for (int i6 = 0; i6 < definitionArr.length; i6++) {
            if (arrayList.get(i6) != null) {
                jArr[i6] = jArr[i6] * 2;
            }
        }
        m36449m(arrayList, jArr);
        ImmutableList.Builder builderM80202o2 = ImmutableList.m80202o();
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ImmutableList.Builder builder = (ImmutableList.Builder) arrayList.get(i7);
            builderM80202o2.mo80186a(builder == null ? ImmutableList.m80208z() : builder.m80218m());
        }
        return builderM80202o2.m80218m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    private long m36452q(long j3) {
        long jM36457w = m36457w(j3);
        if (this.f43171p.isEmpty()) {
            return jM36457w;
        }
        int i3 = 1;
        while (i3 < this.f43171p.size() - 1 && ((AdaptationCheckpoint) this.f43171p.get(i3)).f43179a < jM36457w) {
            i3++;
        }
        AdaptationCheckpoint adaptationCheckpoint = (AdaptationCheckpoint) this.f43171p.get(i3 - 1);
        AdaptationCheckpoint adaptationCheckpoint2 = (AdaptationCheckpoint) this.f43171p.get(i3);
        long j4 = adaptationCheckpoint.f43179a;
        float f3 = (jM36457w - j4) / (adaptationCheckpoint2.f43179a - j4);
        long j5 = adaptationCheckpoint.f43180b;
        return j5 + ((long) (f3 * (adaptationCheckpoint2.f43180b - j5)));
    }

    /* JADX INFO: renamed from: r */
    private long m36453r(List list) {
        if (list.isEmpty()) {
            return C16907C.TIME_UNSET;
        }
        MediaChunk mediaChunk = (MediaChunk) Iterables.m80393i(list);
        long j3 = mediaChunk.f43008g;
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        long j4 = mediaChunk.f43009h;
        return j4 != C16907C.TIME_UNSET ? j4 - j3 : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: t */
    private long m36454t(MediaChunkIterator[] mediaChunkIteratorArr, List list) {
        int i3 = this.f43174s;
        if (i3 < mediaChunkIteratorArr.length && mediaChunkIteratorArr[i3].next()) {
            MediaChunkIterator mediaChunkIterator = mediaChunkIteratorArr[this.f43174s];
            return mediaChunkIterator.mo35097a() - mediaChunkIterator.mo35098b();
        }
        for (MediaChunkIterator mediaChunkIterator2 : mediaChunkIteratorArr) {
            if (mediaChunkIterator2.next()) {
                return mediaChunkIterator2.mo35097a() - mediaChunkIterator2.mo35098b();
            }
        }
        return m36453r(list);
    }

    /* JADX INFO: renamed from: u */
    private static long[][] m36455u(ExoTrackSelection.Definition[] definitionArr) {
        long[][] jArr = new long[definitionArr.length][];
        for (int i3 = 0; i3 < definitionArr.length; i3++) {
            ExoTrackSelection.Definition definition = definitionArr[i3];
            if (definition == null) {
                jArr[i3] = new long[0];
            } else {
                jArr[i3] = new long[definition.f43325b.length];
                int i4 = 0;
                while (true) {
                    int[] iArr = definition.f43325b;
                    if (i4 >= iArr.length) {
                        break;
                    }
                    long j3 = definition.f43324a.m32404c(iArr[i4]).f38943j;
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
    private static ImmutableList m36456v(long[][] jArr) {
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
    private long m36457w(long j3) {
        long bitrateEstimate = this.f43163h.getBitrateEstimate();
        this.f43178w = bitrateEstimate;
        long j4 = (long) (bitrateEstimate * this.f43169n);
        long jMo35671a = this.f43163h.mo35671a();
        if (jMo35671a == C16907C.TIME_UNSET || j3 == C16907C.TIME_UNSET) {
            return (long) (j4 / this.f43173r);
        }
        float f3 = j3;
        return (long) ((j4 * Math.max((f3 / this.f43173r) - jMo35671a, 0.0f)) / f3);
    }

    /* JADX INFO: renamed from: x */
    private long m36458x(long j3, long j4) {
        if (j3 == C16907C.TIME_UNSET) {
            return this.f43164i;
        }
        if (j4 != C16907C.TIME_UNSET) {
            j3 -= j4;
        }
        return Math.min((long) (j3 * this.f43170o), this.f43164i);
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: a */
    public long mo36044a() {
        return this.f43178w;
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public void disable() {
        this.f43177v = null;
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public void enable() {
        this.f43176u = C16907C.TIME_UNSET;
        this.f43177v = null;
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public int evaluateQueueSize(long j3, List list) {
        int i3;
        int i4;
        long jElapsedRealtime = this.f43172q.elapsedRealtime();
        if (!m36461y(jElapsedRealtime, list)) {
            return list.size();
        }
        this.f43176u = jElapsedRealtime;
        this.f43177v = list.isEmpty() ? null : (MediaChunk) Iterables.m80393i(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jM32994g0 = Util.m32994g0(((MediaChunk) list.get(size - 1)).f43008g - j3, this.f43173r);
        long jM36460s = m36460s();
        if (jM32994g0 < jM36460s) {
            return size;
        }
        Format format = getFormat(m36450o(jElapsedRealtime, m36453r(list)));
        for (int i5 = 0; i5 < size; i5++) {
            MediaChunk mediaChunk = (MediaChunk) list.get(i5);
            Format format2 = mediaChunk.f43005d;
            if (Util.m32994g0(mediaChunk.f43008g - j3, this.f43173r) >= jM36460s && format2.f38943j < format.f38943j && (i3 = format2.f38953t) != -1 && i3 <= this.f43168m && (i4 = format2.f38952s) != -1 && i4 <= this.f43167l && i3 < format.f38953t) {
                return i5;
            }
        }
        return size;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public int getSelectedIndex() {
        return this.f43174s;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public Object getSelectionData() {
        return null;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public int getSelectionReason() {
        return this.f43175t;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: h */
    public void mo35099h(long j3, long j4, long j5, List list, MediaChunkIterator[] mediaChunkIteratorArr) {
        long jElapsedRealtime = this.f43172q.elapsedRealtime();
        long jM36454t = m36454t(mediaChunkIteratorArr, list);
        int i3 = this.f43175t;
        if (i3 == 0) {
            this.f43175t = 1;
            this.f43174s = m36450o(jElapsedRealtime, jM36454t);
            return;
        }
        int i4 = this.f43174s;
        int iM36465j = list.isEmpty() ? -1 : m36465j(((MediaChunk) Iterables.m80393i(list)).f43005d);
        if (iM36465j != -1) {
            i3 = ((MediaChunk) Iterables.m80393i(list)).f43006e;
            i4 = iM36465j;
        }
        int iM36450o = m36450o(jElapsedRealtime, jM36454t);
        if (iM36450o != i4 && !mo36045b(i4, jElapsedRealtime)) {
            Format format = getFormat(i4);
            Format format2 = getFormat(iM36450o);
            long jM36458x = m36458x(j5, jM36454t);
            int i5 = format2.f38943j;
            int i6 = format.f38943j;
            if ((i5 > i6 && j4 < jM36458x) || (i5 < i6 && j4 >= this.f43165j)) {
                iM36450o = i4;
            }
        }
        if (iM36450o != i4) {
            i3 = 3;
        }
        this.f43175t = i3;
        this.f43174s = iM36450o;
    }

    /* JADX INFO: renamed from: n */
    protected boolean m36459n(Format format, int i3, long j3) {
        return ((long) i3) <= j3;
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public void onPlaybackSpeed(float f3) {
        this.f43173r = f3;
    }

    /* JADX INFO: renamed from: s */
    protected long m36460s() {
        return this.f43166k;
    }

    /* JADX INFO: renamed from: y */
    protected boolean m36461y(long j3, List list) {
        long j4 = this.f43176u;
        return j4 == C16907C.TIME_UNSET || j3 - j4 >= 1000 || !(list.isEmpty() || ((MediaChunk) Iterables.m80393i(list)).equals(this.f43177v));
    }
}

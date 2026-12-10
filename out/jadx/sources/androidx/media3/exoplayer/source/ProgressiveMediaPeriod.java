package androidx.media3.exoplayer.source;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ForwardingSeekMap;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ProgressiveMediaPeriod implements MediaPeriod, ExtractorOutput, Loader.Callback<ExtractingLoadable>, Loader.ReleaseCallback, SampleQueue.UpstreamFormatChangedListener {

    /* JADX INFO: renamed from: P */
    private static final Map f42690P = m36055A();

    /* JADX INFO: renamed from: Q */
    private static final Format f42691Q = new Format.Builder().m31897W("icy").m31909i0("application/x-icy").m31882H();

    /* JADX INFO: renamed from: A */
    private TrackState f42692A;

    /* JADX INFO: renamed from: B */
    private SeekMap f42693B;

    /* JADX INFO: renamed from: C */
    private long f42694C;

    /* JADX INFO: renamed from: D */
    private boolean f42695D;

    /* JADX INFO: renamed from: E */
    private int f42696E;

    /* JADX INFO: renamed from: F */
    private boolean f42697F;

    /* JADX INFO: renamed from: G */
    private boolean f42698G;

    /* JADX INFO: renamed from: H */
    private int f42699H;

    /* JADX INFO: renamed from: I */
    private boolean f42700I;

    /* JADX INFO: renamed from: J */
    private long f42701J;

    /* JADX INFO: renamed from: K */
    private long f42702K;

    /* JADX INFO: renamed from: L */
    private boolean f42703L;

    /* JADX INFO: renamed from: M */
    private int f42704M;

    /* JADX INFO: renamed from: N */
    private boolean f42705N;

    /* JADX INFO: renamed from: O */
    private boolean f42706O;

    /* JADX INFO: renamed from: b */
    private final Uri f42707b;

    /* JADX INFO: renamed from: c */
    private final DataSource f42708c;

    /* JADX INFO: renamed from: d */
    private final DrmSessionManager f42709d;

    /* JADX INFO: renamed from: f */
    private final LoadErrorHandlingPolicy f42710f;

    /* JADX INFO: renamed from: g */
    private final MediaSourceEventListener.EventDispatcher f42711g;

    /* JADX INFO: renamed from: h */
    private final DrmSessionEventListener.EventDispatcher f42712h;

    /* JADX INFO: renamed from: i */
    private final Listener f42713i;

    /* JADX INFO: renamed from: j */
    private final Allocator f42714j;

    /* JADX INFO: renamed from: k */
    private final String f42715k;

    /* JADX INFO: renamed from: l */
    private final long f42716l;

    /* JADX INFO: renamed from: m */
    private final Loader f42717m = new Loader("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: n */
    private final ProgressiveMediaExtractor f42718n;

    /* JADX INFO: renamed from: o */
    private final ConditionVariable f42719o;

    /* JADX INFO: renamed from: p */
    private final Runnable f42720p;

    /* JADX INFO: renamed from: q */
    private final Runnable f42721q;

    /* JADX INFO: renamed from: r */
    private final Handler f42722r;

    /* JADX INFO: renamed from: s */
    private final boolean f42723s;

    /* JADX INFO: renamed from: t */
    private MediaPeriod.Callback f42724t;

    /* JADX INFO: renamed from: u */
    private IcyHeaders f42725u;

    /* JADX INFO: renamed from: v */
    private SampleQueue[] f42726v;

    /* JADX INFO: renamed from: w */
    private TrackId[] f42727w;

    /* JADX INFO: renamed from: x */
    private boolean f42728x;

    /* JADX INFO: renamed from: y */
    private boolean f42729y;

    /* JADX INFO: renamed from: z */
    private boolean f42730z;

    /* JADX INFO: loaded from: classes12.dex */
    final class ExtractingLoadable implements Loader.Loadable, IcyDataSource.Listener {

        /* JADX INFO: renamed from: b */
        private final Uri f42733b;

        /* JADX INFO: renamed from: c */
        private final StatsDataSource f42734c;

        /* JADX INFO: renamed from: d */
        private final ProgressiveMediaExtractor f42735d;

        /* JADX INFO: renamed from: e */
        private final ExtractorOutput f42736e;

        /* JADX INFO: renamed from: f */
        private final ConditionVariable f42737f;

        /* JADX INFO: renamed from: h */
        private volatile boolean f42739h;

        /* JADX INFO: renamed from: j */
        private long f42741j;

        /* JADX INFO: renamed from: l */
        private TrackOutput f42743l;

        /* JADX INFO: renamed from: m */
        private boolean f42744m;

        /* JADX INFO: renamed from: g */
        private final PositionHolder f42738g = new PositionHolder();

        /* JADX INFO: renamed from: i */
        private boolean f42740i = true;

        /* JADX INFO: renamed from: a */
        private final long f42732a = LoadEventInfo.m35979a();

        /* JADX INFO: renamed from: k */
        private DataSpec f42742k = m36103g(0);

        public ExtractingLoadable(Uri uri, DataSource dataSource, ProgressiveMediaExtractor progressiveMediaExtractor, ExtractorOutput extractorOutput, ConditionVariable conditionVariable) {
            this.f42733b = uri;
            this.f42734c = new StatsDataSource(dataSource);
            this.f42735d = progressiveMediaExtractor;
            this.f42736e = extractorOutput;
            this.f42737f = conditionVariable;
        }

        /* JADX INFO: renamed from: g */
        private DataSpec m36103g(long j3) {
            return new DataSpec.Builder().m33138i(this.f42733b).m33137h(j3).m33135f(ProgressiveMediaPeriod.this.f42715k).m33131b(6).m33134e(ProgressiveMediaPeriod.f42690P).m33130a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public void m36104h(long j3, long j4) {
            this.f42738g.f44084a = j3;
            this.f42741j = j4;
            this.f42740i = true;
            this.f42744m = false;
        }

        @Override // androidx.media3.exoplayer.source.IcyDataSource.Listener
        /* JADX INFO: renamed from: a */
        public void mo35978a(ParsableByteArray parsableByteArray) {
            long jMax = !this.f42744m ? this.f42741j : Math.max(ProgressiveMediaPeriod.this.m36057C(true), this.f42741j);
            int iM32854a = parsableByteArray.m32854a();
            TrackOutput trackOutput = (TrackOutput) Assertions.m32644e(this.f42743l);
            trackOutput.mo35221b(parsableByteArray, iM32854a);
            trackOutput.mo35225f(jMax, 1, iM32854a, 0, null);
            this.f42744m = true;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public void cancelLoad() {
            this.f42739h = true;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public void load() {
            int iMo35876d = 0;
            while (iMo35876d == 0 && !this.f42739h) {
                try {
                    long j3 = this.f42738g.f44084a;
                    DataSpec dataSpecM36103g = m36103g(j3);
                    this.f42742k = dataSpecM36103g;
                    long jMo33106b = this.f42734c.mo33106b(dataSpecM36103g);
                    if (this.f42739h) {
                        if (iMo35876d != 1 && this.f42735d.mo35873a() != -1) {
                            this.f42738g.f44084a = this.f42735d.mo35873a();
                        }
                        DataSourceUtil.m33122a(this.f42734c);
                        return;
                    }
                    if (jMo33106b != -1) {
                        jMo33106b += j3;
                        ProgressiveMediaPeriod.this.m36065O();
                    }
                    long j4 = jMo33106b;
                    ProgressiveMediaPeriod.this.f42725u = IcyHeaders.m37482a(this.f42734c.getResponseHeaders());
                    DataReader icyDataSource = this.f42734c;
                    if (ProgressiveMediaPeriod.this.f42725u != null && ProgressiveMediaPeriod.this.f42725u.f44308h != -1) {
                        icyDataSource = new IcyDataSource(this.f42734c, ProgressiveMediaPeriod.this.f42725u.f44308h, this);
                        TrackOutput trackOutputM36088D = ProgressiveMediaPeriod.this.m36088D();
                        this.f42743l = trackOutputM36088D;
                        trackOutputM36088D.mo35223d(ProgressiveMediaPeriod.f42691Q);
                    }
                    long jMo35873a = j3;
                    this.f42735d.mo35875c(icyDataSource, this.f42733b, this.f42734c.getResponseHeaders(), j3, j4, this.f42736e);
                    if (ProgressiveMediaPeriod.this.f42725u != null) {
                        this.f42735d.mo35874b();
                    }
                    if (this.f42740i) {
                        this.f42735d.seek(jMo35873a, this.f42741j);
                        this.f42740i = false;
                    }
                    while (true) {
                        long j5 = jMo35873a;
                        while (true) {
                            if (iMo35876d != 0 || this.f42739h) {
                                break;
                            }
                            try {
                                this.f42737f.m32680a();
                                iMo35876d = this.f42735d.mo35876d(this.f42738g);
                                jMo35873a = this.f42735d.mo35873a();
                                if (jMo35873a > ProgressiveMediaPeriod.this.f42716l + j5) {
                                    this.f42737f.m32683d();
                                    ProgressiveMediaPeriod.this.f42722r.post(ProgressiveMediaPeriod.this.f42721q);
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                    }
                    if (iMo35876d == 1) {
                        iMo35876d = 0;
                    } else if (this.f42735d.mo35873a() != -1) {
                        this.f42738g.f44084a = this.f42735d.mo35873a();
                    }
                    DataSourceUtil.m33122a(this.f42734c);
                } catch (Throwable th) {
                    if (iMo35876d != 1 && this.f42735d.mo35873a() != -1) {
                        this.f42738g.f44084a = this.f42735d.mo35873a();
                    }
                    DataSourceUtil.m33122a(this.f42734c);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    interface Listener {
        /* JADX INFO: renamed from: r */
        void mo36105r(long j3, boolean z2, boolean z3);
    }

    /* JADX INFO: loaded from: classes13.dex */
    private final class SampleStreamImpl implements SampleStream {

        /* JADX INFO: renamed from: b */
        private final int f42746b;

        public SampleStreamImpl(int i3) {
            this.f42746b = i3;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: a */
        public int mo35160a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
            return ProgressiveMediaPeriod.this.m36095T(this.f42746b, formatHolder, decoderInputBuffer, i3);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public boolean isReady() {
            return ProgressiveMediaPeriod.this.m36089F(this.f42746b);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public void maybeThrowError() throws IOException {
            ProgressiveMediaPeriod.this.m36091N(this.f42746b);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public int skipData(long j3) {
            return ProgressiveMediaPeriod.this.m36097X(this.f42746b, j3);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class TrackId {

        /* JADX INFO: renamed from: a */
        public final int f42748a;

        /* JADX INFO: renamed from: b */
        public final boolean f42749b;

        public TrackId(int i3, boolean z2) {
            this.f42748a = i3;
            this.f42749b = z2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || TrackId.class != obj.getClass()) {
                return false;
            }
            TrackId trackId = (TrackId) obj;
            return this.f42748a == trackId.f42748a && this.f42749b == trackId.f42749b;
        }

        public int hashCode() {
            return (this.f42748a * 31) + (this.f42749b ? 1 : 0);
        }
    }

    private static final class TrackState {

        /* JADX INFO: renamed from: a */
        public final TrackGroupArray f42750a;

        /* JADX INFO: renamed from: b */
        public final boolean[] f42751b;

        /* JADX INFO: renamed from: c */
        public final boolean[] f42752c;

        /* JADX INFO: renamed from: d */
        public final boolean[] f42753d;

        public TrackState(TrackGroupArray trackGroupArray, boolean[] zArr) {
            this.f42750a = trackGroupArray;
            this.f42751b = zArr;
            int i3 = trackGroupArray.f42897b;
            this.f42752c = new boolean[i3];
            this.f42753d = new boolean[i3];
        }
    }

    public ProgressiveMediaPeriod(Uri uri, DataSource dataSource, ProgressiveMediaExtractor progressiveMediaExtractor, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, Listener listener, Allocator allocator, String str, int i3, long j3) {
        this.f42707b = uri;
        this.f42708c = dataSource;
        this.f42709d = drmSessionManager;
        this.f42712h = eventDispatcher;
        this.f42710f = loadErrorHandlingPolicy;
        this.f42711g = eventDispatcher2;
        this.f42713i = listener;
        this.f42714j = allocator;
        this.f42715k = str;
        this.f42716l = i3;
        this.f42718n = progressiveMediaExtractor;
        this.f42694C = j3;
        this.f42723s = j3 != C16907C.TIME_UNSET;
        this.f42719o = new ConditionVariable();
        this.f42720p = new Runnable() { // from class: androidx.media3.exoplayer.source.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f43131b.m36062J();
            }
        };
        this.f42721q = new Runnable() { // from class: androidx.media3.exoplayer.source.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f43132b.m36059G();
            }
        };
        this.f42722r = Util.m33032v();
        this.f42727w = new TrackId[0];
        this.f42726v = new SampleQueue[0];
        this.f42702K = C16907C.TIME_UNSET;
        this.f42696E = 1;
    }

    /* JADX INFO: renamed from: A */
    private static Map m36055A() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: B */
    private int m36056B() {
        int iM36159D = 0;
        for (SampleQueue sampleQueue : this.f42726v) {
            iM36159D += sampleQueue.m36159D();
        }
        return iM36159D;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public long m36057C(boolean z2) {
        long jMax = Long.MIN_VALUE;
        for (int i3 = 0; i3 < this.f42726v.length; i3++) {
            if (z2 || ((TrackState) Assertions.m32644e(this.f42692A)).f42752c[i3]) {
                jMax = Math.max(jMax, this.f42726v[i3].m36182w());
            }
        }
        return jMax;
    }

    /* JADX INFO: renamed from: E */
    private boolean m36058E() {
        return this.f42702K != C16907C.TIME_UNSET;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public /* synthetic */ void m36059G() {
        if (this.f42706O) {
            return;
        }
        ((MediaPeriod.Callback) Assertions.m32644e(this.f42724t)).mo33809h(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public /* synthetic */ void m36060H() {
        this.f42700I = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public void m36062J() {
        if (this.f42706O || this.f42729y || !this.f42728x || this.f42693B == null) {
            return;
        }
        for (SampleQueue sampleQueue : this.f42726v) {
            if (sampleQueue.m36158C() == null) {
                return;
            }
        }
        this.f42719o.m32683d();
        int length = this.f42726v.length;
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        boolean[] zArr = new boolean[length];
        for (int i3 = 0; i3 < length; i3++) {
            Format formatM31882H = (Format) Assertions.m32644e(this.f42726v[i3].m36158C());
            String str = formatM31882H.f38947n;
            boolean zM32127o = MimeTypes.m32127o(str);
            boolean z2 = zM32127o || MimeTypes.m32130r(str);
            zArr[i3] = z2;
            this.f42730z = z2 | this.f42730z;
            IcyHeaders icyHeaders = this.f42725u;
            if (icyHeaders != null) {
                if (zM32127o || this.f42727w[i3].f42749b) {
                    Metadata metadata = formatM31882H.f38945l;
                    formatM31882H = formatM31882H.m31843b().m31902b0(metadata == null ? new Metadata(icyHeaders) : metadata.m32103a(icyHeaders)).m31882H();
                }
                if (zM32127o && formatM31882H.f38941h == -1 && formatM31882H.f38942i == -1 && icyHeaders.f44303b != -1) {
                    formatM31882H = formatM31882H.m31843b().m31884J(icyHeaders.f44303b).m31882H();
                }
            }
            trackGroupArr[i3] = new TrackGroup(Integer.toString(i3), formatM31882H.m31844c(this.f42709d.mo34947a(formatM31882H)));
        }
        this.f42692A = new TrackState(new TrackGroupArray(trackGroupArr), zArr);
        this.f42729y = true;
        ((MediaPeriod.Callback) Assertions.m32644e(this.f42724t)).mo33808g(this);
    }

    /* JADX INFO: renamed from: K */
    private void m36063K(int i3) {
        m36086y();
        TrackState trackState = this.f42692A;
        boolean[] zArr = trackState.f42753d;
        if (zArr[i3]) {
            return;
        }
        Format formatM32404c = trackState.f42750a.m36219b(i3).m32404c(0);
        this.f42711g.m36027h(MimeTypes.m32123k(formatM32404c.f38947n), formatM32404c, 0, null, this.f42701J);
        zArr[i3] = true;
    }

    /* JADX INFO: renamed from: L */
    private void m36064L(int i3) {
        m36086y();
        boolean[] zArr = this.f42692A.f42751b;
        if (this.f42703L && zArr[i3]) {
            if (this.f42726v[i3].m36162H(false)) {
                return;
            }
            this.f42702K = 0L;
            this.f42703L = false;
            this.f42698G = true;
            this.f42701J = 0L;
            this.f42704M = 0;
            for (SampleQueue sampleQueue : this.f42726v) {
                sampleQueue.m36168S();
            }
            ((MediaPeriod.Callback) Assertions.m32644e(this.f42724t)).mo33809h(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public void m36065O() {
        this.f42722r.post(new Runnable() { // from class: androidx.media3.exoplayer.source.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f43130b.m36060H();
            }
        });
    }

    /* JADX INFO: renamed from: S */
    private TrackOutput m36066S(TrackId trackId) {
        int length = this.f42726v.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (trackId.equals(this.f42727w[i3])) {
                return this.f42726v[i3];
            }
        }
        SampleQueue sampleQueueM36149k = SampleQueue.m36149k(this.f42714j, this.f42709d, this.f42712h);
        sampleQueueM36149k.m36174a0(this);
        int i4 = length + 1;
        TrackId[] trackIdArr = (TrackId[]) Arrays.copyOf(this.f42727w, i4);
        trackIdArr[length] = trackId;
        this.f42727w = (TrackId[]) Util.m33002j(trackIdArr);
        SampleQueue[] sampleQueueArr = (SampleQueue[]) Arrays.copyOf(this.f42726v, i4);
        sampleQueueArr[length] = sampleQueueM36149k;
        this.f42726v = (SampleQueue[]) Util.m33002j(sampleQueueArr);
        return sampleQueueM36149k;
    }

    /* JADX INFO: renamed from: V */
    private boolean m36067V(boolean[] zArr, long j3) {
        int length = this.f42726v.length;
        for (int i3 = 0; i3 < length; i3++) {
            SampleQueue sampleQueue = this.f42726v[i3];
            if (!(this.f42723s ? sampleQueue.m36170V(sampleQueue.m36181v()) : sampleQueue.m36171W(j3, false)) && (zArr[i3] || !this.f42730z)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public void m36061I(SeekMap seekMap) {
        this.f42693B = this.f42725u == null ? seekMap : new SeekMap.Unseekable(C16907C.TIME_UNSET);
        if (seekMap.getDurationUs() == C16907C.TIME_UNSET && this.f42694C != C16907C.TIME_UNSET) {
            this.f42693B = new ForwardingSeekMap(this.f42693B) { // from class: androidx.media3.exoplayer.source.ProgressiveMediaPeriod.1
                @Override // androidx.media3.extractor.ForwardingSeekMap, androidx.media3.extractor.SeekMap
                public long getDurationUs() {
                    return ProgressiveMediaPeriod.this.f42694C;
                }
            };
        }
        this.f42694C = this.f42693B.getDurationUs();
        boolean z2 = !this.f42700I && seekMap.getDurationUs() == C16907C.TIME_UNSET;
        this.f42695D = z2;
        this.f42696E = z2 ? 7 : 1;
        this.f42713i.mo36105r(this.f42694C, seekMap.isSeekable(), this.f42695D);
        if (this.f42729y) {
            return;
        }
        m36062J();
    }

    /* JADX INFO: renamed from: Y */
    private void m36069Y() {
        ExtractingLoadable extractingLoadable = new ExtractingLoadable(this.f42707b, this.f42708c, this.f42718n, this, this.f42719o);
        if (this.f42729y) {
            Assertions.m32646g(m36058E());
            long j3 = this.f42694C;
            if (j3 != C16907C.TIME_UNSET && this.f42702K > j3) {
                this.f42705N = true;
                this.f42702K = C16907C.TIME_UNSET;
                return;
            }
            extractingLoadable.m36104h(((SeekMap) Assertions.m32644e(this.f42693B)).getSeekPoints(this.f42702K).f44085a.f44091b, this.f42702K);
            for (SampleQueue sampleQueue : this.f42726v) {
                sampleQueue.m36173Y(this.f42702K);
            }
            this.f42702K = C16907C.TIME_UNSET;
        }
        this.f42704M = m36056B();
        this.f42711g.m36039z(new LoadEventInfo(extractingLoadable.f42732a, extractingLoadable.f42742k, this.f42717m.m36788n(extractingLoadable, this, this.f42710f.mo36770b(this.f42696E))), 1, -1, null, 0, null, extractingLoadable.f42741j, this.f42694C);
    }

    /* JADX INFO: renamed from: Z */
    private boolean m36070Z() {
        return this.f42698G || m36058E();
    }

    /* JADX INFO: renamed from: y */
    private void m36086y() {
        Assertions.m32646g(this.f42729y);
        Assertions.m32644e(this.f42692A);
        Assertions.m32644e(this.f42693B);
    }

    /* JADX INFO: renamed from: z */
    private boolean m36087z(ExtractingLoadable extractingLoadable, int i3) {
        SeekMap seekMap;
        if (this.f42700I || !((seekMap = this.f42693B) == null || seekMap.getDurationUs() == C16907C.TIME_UNSET)) {
            this.f42704M = i3;
            return true;
        }
        if (this.f42729y && !m36070Z()) {
            this.f42703L = true;
            return false;
        }
        this.f42698G = this.f42729y;
        this.f42701J = 0L;
        this.f42704M = 0;
        for (SampleQueue sampleQueue : this.f42726v) {
            sampleQueue.m36168S();
        }
        extractingLoadable.m36104h(0L, 0L);
        return true;
    }

    /* JADX INFO: renamed from: D */
    TrackOutput m36088D() {
        return m36066S(new TrackId(0, true));
    }

    /* JADX INFO: renamed from: F */
    boolean m36089F(int i3) {
        return !m36070Z() && this.f42726v[i3].m36162H(this.f42705N);
    }

    /* JADX INFO: renamed from: M */
    void m36090M() throws IOException {
        this.f42717m.m36785k(this.f42710f.mo36770b(this.f42696E));
    }

    /* JADX INFO: renamed from: N */
    void m36091N(int i3) throws IOException {
        this.f42726v[i3].m36163K();
        m36090M();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void mo35214m(ExtractingLoadable extractingLoadable, long j3, long j4, boolean z2) {
        StatsDataSource statsDataSource = extractingLoadable.f42734c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(extractingLoadable.f42732a, extractingLoadable.f42742k, statsDataSource.m33188e(), statsDataSource.m33189f(), j3, j4, statsDataSource.m33187d());
        this.f42710f.mo36769a(extractingLoadable.f42732a);
        this.f42711g.m36030q(loadEventInfo, 1, -1, null, 0, null, extractingLoadable.f42741j, this.f42694C);
        if (z2) {
            return;
        }
        for (SampleQueue sampleQueue : this.f42726v) {
            sampleQueue.m36168S();
        }
        if (this.f42699H > 0) {
            ((MediaPeriod.Callback) Assertions.m32644e(this.f42724t)).mo33809h(this);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void mo35215o(ExtractingLoadable extractingLoadable, long j3, long j4) {
        SeekMap seekMap;
        if (this.f42694C == C16907C.TIME_UNSET && (seekMap = this.f42693B) != null) {
            boolean zIsSeekable = seekMap.isSeekable();
            long jM36057C = m36057C(true);
            long j5 = jM36057C == Long.MIN_VALUE ? 0L : jM36057C + 10000;
            this.f42694C = j5;
            this.f42713i.mo36105r(j5, zIsSeekable, this.f42695D);
        }
        StatsDataSource statsDataSource = extractingLoadable.f42734c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(extractingLoadable.f42732a, extractingLoadable.f42742k, statsDataSource.m33188e(), statsDataSource.m33189f(), j3, j4, statsDataSource.m33187d());
        this.f42710f.mo36769a(extractingLoadable.f42732a);
        this.f42711g.m36033t(loadEventInfo, 1, -1, null, 0, null, extractingLoadable.f42741j, this.f42694C);
        this.f42705N = true;
        ((MediaPeriod.Callback) Assertions.m32644e(this.f42724t)).mo33809h(this);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction mo35212j(ExtractingLoadable extractingLoadable, long j3, long j4, IOException iOException, int i3) {
        Loader.LoadErrorAction loadErrorActionM36779g;
        StatsDataSource statsDataSource = extractingLoadable.f42734c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(extractingLoadable.f42732a, extractingLoadable.f42742k, statsDataSource.m33188e(), statsDataSource.m33189f(), j3, j4, statsDataSource.m33187d());
        long jMo36772d = this.f42710f.mo36772d(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(1, -1, null, 0, null, Util.m33016n1(extractingLoadable.f42741j), Util.m33016n1(this.f42694C)), iOException, i3));
        if (jMo36772d == C16907C.TIME_UNSET) {
            loadErrorActionM36779g = Loader.f43486g;
        } else {
            int iM36056B = m36056B();
            loadErrorActionM36779g = m36087z(extractingLoadable, iM36056B) ? Loader.m36779g(iM36056B > this.f42704M, jMo36772d) : Loader.f43485f;
        }
        boolean zM36791c = loadErrorActionM36779g.m36791c();
        this.f42711g.m36035v(loadEventInfo, 1, -1, null, 0, null, extractingLoadable.f42741j, this.f42694C, iOException, !zM36791c);
        if (!zM36791c) {
            this.f42710f.mo36769a(extractingLoadable.f42732a);
        }
        return loadErrorActionM36779g;
    }

    /* JADX INFO: renamed from: T */
    int m36095T(int i3, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i4) {
        if (m36070Z()) {
            return -3;
        }
        m36063K(i3);
        int iM36166P = this.f42726v[i3].m36166P(formatHolder, decoderInputBuffer, i4, this.f42705N);
        if (iM36166P == -3) {
            m36064L(i3);
        }
        return iM36166P;
    }

    /* JADX INFO: renamed from: U */
    public void m36096U() {
        if (this.f42729y) {
            for (SampleQueue sampleQueue : this.f42726v) {
                sampleQueue.m36165O();
            }
        }
        this.f42717m.m36787m(this);
        this.f42722r.removeCallbacksAndMessages(null);
        this.f42724t = null;
        this.f42706O = true;
    }

    /* JADX INFO: renamed from: X */
    int m36097X(int i3, long j3) {
        if (m36070Z()) {
            return 0;
        }
        m36063K(i3);
        SampleQueue sampleQueue = this.f42726v[i3];
        int iM36157B = sampleQueue.m36157B(j3, this.f42705N);
        sampleQueue.m36175b0(iM36157B);
        if (iM36157B == 0) {
            m36064L(i3);
        }
        return iM36157B;
    }

    @Override // androidx.media3.exoplayer.source.SampleQueue.UpstreamFormatChangedListener
    /* JADX INFO: renamed from: a */
    public void mo35205a(Format format) {
        this.f42722r.post(this.f42720p);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: b */
    public boolean mo35129b(LoadingInfo loadingInfo) {
        if (this.f42705N || this.f42717m.m36782h() || this.f42703L) {
            return false;
        }
        if (this.f42729y && this.f42699H == 0) {
            return false;
        }
        boolean zM32685f = this.f42719o.m32685f();
        if (this.f42717m.m36783i()) {
            return zM32685f;
        }
        m36069Y();
        return true;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    /* JADX INFO: renamed from: c */
    public void mo35208c(final SeekMap seekMap) {
        this.f42722r.post(new Runnable() { // from class: androidx.media3.exoplayer.source.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f43133b.m36061I(seekMap);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: d */
    public long mo35131d(long j3, SeekParameters seekParameters) {
        m36086y();
        if (!this.f42693B.isSeekable()) {
            return 0L;
        }
        SeekMap.SeekPoints seekPoints = this.f42693B.getSeekPoints(j3);
        return seekParameters.m34029a(j3, seekPoints.f44085a.f44090a, seekPoints.f44086b.f44090a);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public void discardBuffer(long j3, boolean z2) {
        if (this.f42723s) {
            return;
        }
        m36086y();
        if (m36058E()) {
            return;
        }
        boolean[] zArr = this.f42692A.f42752c;
        int length = this.f42726v.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f42726v[i3].m36178o(j3, z2, zArr[i3]);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: e */
    public long mo35132e(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
        ExoTrackSelection exoTrackSelection;
        m36086y();
        TrackState trackState = this.f42692A;
        TrackGroupArray trackGroupArray = trackState.f42750a;
        boolean[] zArr3 = trackState.f42752c;
        int i3 = this.f42699H;
        int i4 = 0;
        for (int i5 = 0; i5 < exoTrackSelectionArr.length; i5++) {
            SampleStream sampleStream = sampleStreamArr[i5];
            if (sampleStream != null && (exoTrackSelectionArr[i5] == null || !zArr[i5])) {
                int i6 = ((SampleStreamImpl) sampleStream).f42746b;
                Assertions.m32646g(zArr3[i6]);
                this.f42699H--;
                zArr3[i6] = false;
                sampleStreamArr[i5] = null;
            }
        }
        boolean z2 = !this.f42723s && (!this.f42697F ? j3 == 0 : i3 != 0);
        for (int i7 = 0; i7 < exoTrackSelectionArr.length; i7++) {
            if (sampleStreamArr[i7] == null && (exoTrackSelection = exoTrackSelectionArr[i7]) != null) {
                Assertions.m32646g(exoTrackSelection.length() == 1);
                Assertions.m32646g(exoTrackSelection.getIndexInTrackGroup(0) == 0);
                int iM36220c = trackGroupArray.m36220c(exoTrackSelection.getTrackGroup());
                Assertions.m32646g(!zArr3[iM36220c]);
                this.f42699H++;
                zArr3[iM36220c] = true;
                sampleStreamArr[i7] = new SampleStreamImpl(iM36220c);
                zArr2[i7] = true;
                if (!z2) {
                    SampleQueue sampleQueue = this.f42726v[iM36220c];
                    z2 = (sampleQueue.m36184z() == 0 || sampleQueue.m36171W(j3, true)) ? false : true;
                }
            }
        }
        if (this.f42699H == 0) {
            this.f42703L = false;
            this.f42698G = false;
            if (this.f42717m.m36783i()) {
                SampleQueue[] sampleQueueArr = this.f42726v;
                int length = sampleQueueArr.length;
                while (i4 < length) {
                    sampleQueueArr[i4].m36179p();
                    i4++;
                }
                this.f42717m.m36780e();
            } else {
                SampleQueue[] sampleQueueArr2 = this.f42726v;
                int length2 = sampleQueueArr2.length;
                while (i4 < length2) {
                    sampleQueueArr2[i4].m36168S();
                    i4++;
                }
            }
        } else if (z2) {
            j3 = seekToUs(j3);
            while (i4 < sampleStreamArr.length) {
                if (sampleStreamArr[i4] != null) {
                    zArr2[i4] = true;
                }
                i4++;
            }
        }
        this.f42697F = true;
        return j3;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void endTracks() {
        this.f42728x = true;
        this.f42722r.post(this.f42720p);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: f */
    public void mo35133f(MediaPeriod.Callback callback, long j3) {
        this.f42724t = callback;
        this.f42719o.m32685f();
        m36069Y();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public long getBufferedPositionUs() {
        long jM36057C;
        m36086y();
        if (this.f42705N || this.f42699H == 0) {
            return Long.MIN_VALUE;
        }
        if (m36058E()) {
            return this.f42702K;
        }
        if (this.f42730z) {
            int length = this.f42726v.length;
            jM36057C = Long.MAX_VALUE;
            for (int i3 = 0; i3 < length; i3++) {
                TrackState trackState = this.f42692A;
                if (trackState.f42751b[i3] && trackState.f42752c[i3] && !this.f42726v[i3].m36161G()) {
                    jM36057C = Math.min(jM36057C, this.f42726v[i3].m36182w());
                }
            }
        } else {
            jM36057C = Long.MAX_VALUE;
        }
        if (jM36057C == Long.MAX_VALUE) {
            jM36057C = m36057C(false);
        }
        return jM36057C == Long.MIN_VALUE ? this.f42701J : jM36057C;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        m36086y();
        return this.f42692A.f42750a;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public boolean isLoading() {
        return this.f42717m.m36783i() && this.f42719o.m32684e();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public void maybeThrowPrepareError() throws IOException {
        m36090M();
        if (this.f42705N && !this.f42729y) {
            throw ParserException.m32133a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.ReleaseCallback
    public void onLoaderReleased() {
        for (SampleQueue sampleQueue : this.f42726v) {
            sampleQueue.m36167Q();
        }
        this.f42718n.release();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public long readDiscontinuity() {
        if (!this.f42698G) {
            return C16907C.TIME_UNSET;
        }
        if (!this.f42705N && m36056B() <= this.f42704M) {
            return C16907C.TIME_UNSET;
        }
        this.f42698G = false;
        return this.f42701J;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public long seekToUs(long j3) {
        m36086y();
        boolean[] zArr = this.f42692A.f42751b;
        if (!this.f42693B.isSeekable()) {
            j3 = 0;
        }
        int i3 = 0;
        this.f42698G = false;
        this.f42701J = j3;
        if (m36058E()) {
            this.f42702K = j3;
            return j3;
        }
        if (this.f42696E != 7 && m36067V(zArr, j3)) {
            return j3;
        }
        this.f42703L = false;
        this.f42702K = j3;
        this.f42705N = false;
        if (this.f42717m.m36783i()) {
            SampleQueue[] sampleQueueArr = this.f42726v;
            int length = sampleQueueArr.length;
            while (i3 < length) {
                sampleQueueArr[i3].m36179p();
                i3++;
            }
            this.f42717m.m36780e();
        } else {
            this.f42717m.m36781f();
            SampleQueue[] sampleQueueArr2 = this.f42726v;
            int length2 = sampleQueueArr2.length;
            while (i3 < length2) {
                sampleQueueArr2[i3].m36168S();
                i3++;
            }
        }
        return j3;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public TrackOutput track(int i3, int i4) {
        return m36066S(new TrackId(i3, false));
    }
}

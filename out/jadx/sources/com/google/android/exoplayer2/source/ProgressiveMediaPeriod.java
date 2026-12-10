package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.StatsDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ConditionVariable;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class ProgressiveMediaPeriod implements MediaPeriod, ExtractorOutput, Loader.Callback<ExtractingLoadable>, Loader.ReleaseCallback, SampleQueue.UpstreamFormatChangedListener {

    /* JADX INFO: renamed from: O */
    private static final Map f77096O = m70889v();

    /* JADX INFO: renamed from: P */
    private static final Format f77097P = new Format.Builder().m67622U("icy").m67634g0("application/x-icy").m67608G();

    /* JADX INFO: renamed from: A */
    private SeekMap f77098A;

    /* JADX INFO: renamed from: C */
    private boolean f77100C;

    /* JADX INFO: renamed from: E */
    private boolean f77102E;

    /* JADX INFO: renamed from: F */
    private boolean f77103F;

    /* JADX INFO: renamed from: G */
    private int f77104G;

    /* JADX INFO: renamed from: H */
    private boolean f77105H;

    /* JADX INFO: renamed from: I */
    private long f77106I;

    /* JADX INFO: renamed from: K */
    private boolean f77108K;

    /* JADX INFO: renamed from: L */
    private int f77109L;

    /* JADX INFO: renamed from: M */
    private boolean f77110M;

    /* JADX INFO: renamed from: N */
    private boolean f77111N;

    /* JADX INFO: renamed from: b */
    private final Uri f77112b;

    /* JADX INFO: renamed from: c */
    private final DataSource f77113c;

    /* JADX INFO: renamed from: d */
    private final DrmSessionManager f77114d;

    /* JADX INFO: renamed from: f */
    private final LoadErrorHandlingPolicy f77115f;

    /* JADX INFO: renamed from: g */
    private final MediaSourceEventListener.EventDispatcher f77116g;

    /* JADX INFO: renamed from: h */
    private final DrmSessionEventListener.EventDispatcher f77117h;

    /* JADX INFO: renamed from: i */
    private final Listener f77118i;

    /* JADX INFO: renamed from: j */
    private final Allocator f77119j;

    /* JADX INFO: renamed from: k */
    private final String f77120k;

    /* JADX INFO: renamed from: l */
    private final long f77121l;

    /* JADX INFO: renamed from: n */
    private final ProgressiveMediaExtractor f77123n;

    /* JADX INFO: renamed from: s */
    private MediaPeriod.Callback f77128s;

    /* JADX INFO: renamed from: t */
    private IcyHeaders f77129t;

    /* JADX INFO: renamed from: w */
    private boolean f77132w;

    /* JADX INFO: renamed from: x */
    private boolean f77133x;

    /* JADX INFO: renamed from: y */
    private boolean f77134y;

    /* JADX INFO: renamed from: z */
    private TrackState f77135z;

    /* JADX INFO: renamed from: m */
    private final Loader f77122m = new Loader("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: o */
    private final ConditionVariable f77124o = new ConditionVariable();

    /* JADX INFO: renamed from: p */
    private final Runnable f77125p = new Runnable() { // from class: com.google.android.exoplayer2.source.s
        @Override // java.lang.Runnable
        public final void run() {
            this.f78614b.m70864E();
        }
    };

    /* JADX INFO: renamed from: q */
    private final Runnable f77126q = new Runnable() { // from class: com.google.android.exoplayer2.source.t
        @Override // java.lang.Runnable
        public final void run() {
            this.f78737b.m70861B();
        }
    };

    /* JADX INFO: renamed from: r */
    private final Handler f77127r = Util.m74062w();

    /* JADX INFO: renamed from: v */
    private TrackId[] f77131v = new TrackId[0];

    /* JADX INFO: renamed from: u */
    private SampleQueue[] f77130u = new SampleQueue[0];

    /* JADX INFO: renamed from: J */
    private long f77107J = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: B */
    private long f77099B = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: D */
    private int f77101D = 1;

    /* JADX INFO: loaded from: classes11.dex */
    final class ExtractingLoadable implements Loader.Loadable, IcyDataSource.Listener {

        /* JADX INFO: renamed from: b */
        private final Uri f77137b;

        /* JADX INFO: renamed from: c */
        private final StatsDataSource f77138c;

        /* JADX INFO: renamed from: d */
        private final ProgressiveMediaExtractor f77139d;

        /* JADX INFO: renamed from: e */
        private final ExtractorOutput f77140e;

        /* JADX INFO: renamed from: f */
        private final ConditionVariable f77141f;

        /* JADX INFO: renamed from: h */
        private volatile boolean f77143h;

        /* JADX INFO: renamed from: j */
        private long f77145j;

        /* JADX INFO: renamed from: l */
        private TrackOutput f77147l;

        /* JADX INFO: renamed from: m */
        private boolean f77148m;

        /* JADX INFO: renamed from: g */
        private final PositionHolder f77142g = new PositionHolder();

        /* JADX INFO: renamed from: i */
        private boolean f77144i = true;

        /* JADX INFO: renamed from: a */
        private final long f77136a = LoadEventInfo.m70782a();

        /* JADX INFO: renamed from: k */
        private DataSpec f77146k = m70912g(0);

        public ExtractingLoadable(Uri uri, DataSource dataSource, ProgressiveMediaExtractor progressiveMediaExtractor, ExtractorOutput extractorOutput, ConditionVariable conditionVariable) {
            this.f77137b = uri;
            this.f77138c = new StatsDataSource(dataSource);
            this.f77139d = progressiveMediaExtractor;
            this.f77140e = extractorOutput;
            this.f77141f = conditionVariable;
        }

        /* JADX INFO: renamed from: g */
        private DataSpec m70912g(long j3) {
            return new DataSpec.Builder().m73302i(this.f77137b).m73301h(j3).m73299f(ProgressiveMediaPeriod.this.f77120k).m73295b(6).m73298e(ProgressiveMediaPeriod.f77096O).m73294a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public void m70913h(long j3, long j4) {
            this.f77142g.f75315a = j3;
            this.f77145j = j4;
            this.f77144i = true;
            this.f77148m = false;
        }

        @Override // com.google.android.exoplayer2.source.IcyDataSource.Listener
        /* JADX INFO: renamed from: a */
        public void mo70781a(ParsableByteArray parsableByteArray) {
            long jMax = !this.f77148m ? this.f77145j : Math.max(ProgressiveMediaPeriod.this.m70891x(true), this.f77145j);
            int iM73855a = parsableByteArray.m73855a();
            TrackOutput trackOutput = (TrackOutput) Assertions.m73586e(this.f77147l);
            trackOutput.mo69331c(parsableByteArray, iM73855a);
            trackOutput.mo69333e(jMax, 1, iM73855a, 0, null);
            this.f77148m = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void cancelLoad() {
            this.f77143h = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void load() {
            int iMo70670c = 0;
            while (iMo70670c == 0 && !this.f77143h) {
                try {
                    long j3 = this.f77142g.f75315a;
                    DataSpec dataSpecM70912g = m70912g(j3);
                    this.f77146k = dataSpecM70912g;
                    long jMo70779b = this.f77138c.mo70779b(dataSpecM70912g);
                    if (jMo70779b != -1) {
                        jMo70779b += j3;
                        ProgressiveMediaPeriod.this.m70867L();
                    }
                    long j4 = jMo70779b;
                    ProgressiveMediaPeriod.this.f77129t = IcyHeaders.m70302a(this.f77138c.getResponseHeaders());
                    DataReader icyDataSource = this.f77138c;
                    if (ProgressiveMediaPeriod.this.f77129t != null && ProgressiveMediaPeriod.this.f77129t.f76588h != -1) {
                        icyDataSource = new IcyDataSource(this.f77138c, ProgressiveMediaPeriod.this.f77129t.f76588h, this);
                        TrackOutput trackOutputM70906y = ProgressiveMediaPeriod.this.m70906y();
                        this.f77147l = trackOutputM70906y;
                        trackOutputM70906y.mo69332d(ProgressiveMediaPeriod.f77097P);
                    }
                    long jMo70668a = j3;
                    this.f77139d.mo70671d(icyDataSource, this.f77137b, this.f77138c.getResponseHeaders(), j3, j4, this.f77140e);
                    if (ProgressiveMediaPeriod.this.f77129t != null) {
                        this.f77139d.mo70669b();
                    }
                    if (this.f77144i) {
                        this.f77139d.seek(jMo70668a, this.f77145j);
                        this.f77144i = false;
                    }
                    while (true) {
                        long j5 = jMo70668a;
                        while (true) {
                            if (iMo70670c != 0 || this.f77143h) {
                                break;
                            }
                            try {
                                this.f77141f.m73626a();
                                iMo70670c = this.f77139d.mo70670c(this.f77142g);
                                jMo70668a = this.f77139d.mo70668a();
                                if (jMo70668a > ProgressiveMediaPeriod.this.f77121l + j5) {
                                    this.f77141f.m73629d();
                                    ProgressiveMediaPeriod.this.f77127r.post(ProgressiveMediaPeriod.this.f77126q);
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                    }
                    if (iMo70670c == 1) {
                        iMo70670c = 0;
                    } else if (this.f77139d.mo70668a() != -1) {
                        this.f77142g.f75315a = this.f77139d.mo70668a();
                    }
                    DataSourceUtil.m73287a(this.f77138c);
                } catch (Throwable th) {
                    if (iMo70670c != 1 && this.f77139d.mo70668a() != -1) {
                        this.f77142g.f75315a = this.f77139d.mo70668a();
                    }
                    DataSourceUtil.m73287a(this.f77138c);
                    throw th;
                }
            }
        }
    }

    interface Listener {
        /* JADX INFO: renamed from: r */
        void mo70914r(long j3, boolean z2, boolean z3);
    }

    private final class SampleStreamImpl implements SampleStream {

        /* JADX INFO: renamed from: b */
        private final int f77150b;

        public SampleStreamImpl(int i3) {
            this.f77150b = i3;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* JADX INFO: renamed from: a */
        public int mo70681a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
            return ProgressiveMediaPeriod.this.m70902R(this.f77150b, formatHolder, decoderInputBuffer, i3);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public boolean isReady() {
            return ProgressiveMediaPeriod.this.m70893A(this.f77150b);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() throws IOException {
            ProgressiveMediaPeriod.this.m70897K(this.f77150b);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long j3) {
            return ProgressiveMediaPeriod.this.m70904V(this.f77150b, j3);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class TrackId {

        /* JADX INFO: renamed from: a */
        public final int f77152a;

        /* JADX INFO: renamed from: b */
        public final boolean f77153b;

        public TrackId(int i3, boolean z2) {
            this.f77152a = i3;
            this.f77153b = z2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || TrackId.class != obj.getClass()) {
                return false;
            }
            TrackId trackId = (TrackId) obj;
            return this.f77152a == trackId.f77152a && this.f77153b == trackId.f77153b;
        }

        public int hashCode() {
            return (this.f77152a * 31) + (this.f77153b ? 1 : 0);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class TrackState {

        /* JADX INFO: renamed from: a */
        public final TrackGroupArray f77154a;

        /* JADX INFO: renamed from: b */
        public final boolean[] f77155b;

        /* JADX INFO: renamed from: c */
        public final boolean[] f77156c;

        /* JADX INFO: renamed from: d */
        public final boolean[] f77157d;

        public TrackState(TrackGroupArray trackGroupArray, boolean[] zArr) {
            this.f77154a = trackGroupArray;
            this.f77155b = zArr;
            int i3 = trackGroupArray.f77304b;
            this.f77156c = new boolean[i3];
            this.f77157d = new boolean[i3];
        }
    }

    public ProgressiveMediaPeriod(Uri uri, DataSource dataSource, ProgressiveMediaExtractor progressiveMediaExtractor, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, Listener listener, Allocator allocator, String str, int i3) {
        this.f77112b = uri;
        this.f77113c = dataSource;
        this.f77114d = drmSessionManager;
        this.f77117h = eventDispatcher;
        this.f77115f = loadErrorHandlingPolicy;
        this.f77116g = eventDispatcher2;
        this.f77118i = listener;
        this.f77119j = allocator;
        this.f77120k = str;
        this.f77121l = i3;
        this.f77123n = progressiveMediaExtractor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public /* synthetic */ void m70861B() {
        if (this.f77111N) {
            return;
        }
        ((MediaPeriod.Callback) Assertions.m73586e(this.f77128s)).mo67543e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public /* synthetic */ void m70862C() {
        this.f77105H = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public void m70864E() {
        if (this.f77111N || this.f77133x || !this.f77132w || this.f77098A == null) {
            return;
        }
        for (SampleQueue sampleQueue : this.f77130u) {
            if (sampleQueue.m70968F() == null) {
                return;
            }
        }
        this.f77124o.m73629d();
        int length = this.f77130u.length;
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        boolean[] zArr = new boolean[length];
        for (int i3 = 0; i3 < length; i3++) {
            Format formatM67608G = (Format) Assertions.m73586e(this.f77130u[i3].m70968F());
            String str = formatM67608G.f73597n;
            boolean zM73778o = MimeTypes.m73778o(str);
            boolean z2 = zM73778o || MimeTypes.m73782s(str);
            zArr[i3] = z2;
            this.f77134y = z2 | this.f77134y;
            IcyHeaders icyHeaders = this.f77129t;
            if (icyHeaders != null) {
                if (zM73778o || this.f77131v[i3].f77153b) {
                    Metadata metadata = formatM67608G.f73595l;
                    formatM67608G = formatM67608G.m67570b().m67627Z(metadata == null ? new Metadata(icyHeaders) : metadata.m70268a(icyHeaders)).m67608G();
                }
                if (zM73778o && formatM67608G.f73591h == -1 && formatM67608G.f73592i == -1 && icyHeaders.f76583b != -1) {
                    formatM67608G = formatM67608G.m67570b().m67610I(icyHeaders.f76583b).m67608G();
                }
            }
            trackGroupArr[i3] = new TrackGroup(Integer.toString(i3), formatM67608G.m67571c(this.f77114d.mo69157c(formatM67608G)));
        }
        this.f77135z = new TrackState(new TrackGroupArray(trackGroupArr), zArr);
        this.f77133x = true;
        ((MediaPeriod.Callback) Assertions.m73586e(this.f77128s)).mo67545g(this);
    }

    /* JADX INFO: renamed from: G */
    private void m70865G(int i3) {
        m70887t();
        TrackState trackState = this.f77135z;
        boolean[] zArr = trackState.f77157d;
        if (zArr[i3]) {
            return;
        }
        Format formatM71032c = trackState.f77154a.m71037b(i3).m71032c(0);
        this.f77116g.m70828h(MimeTypes.m73774k(formatM71032c.f73597n), formatM71032c, 0, null, this.f77106I);
        zArr[i3] = true;
    }

    /* JADX INFO: renamed from: H */
    private void m70866H(int i3) {
        m70887t();
        boolean[] zArr = this.f77135z.f77155b;
        if (this.f77108K && zArr[i3]) {
            if (this.f77130u[i3].m70972K(false)) {
                return;
            }
            this.f77107J = 0L;
            this.f77108K = false;
            this.f77103F = true;
            this.f77106I = 0L;
            this.f77109L = 0;
            for (SampleQueue sampleQueue : this.f77130u) {
                sampleQueue.m70978V();
            }
            ((MediaPeriod.Callback) Assertions.m73586e(this.f77128s)).mo67543e(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public void m70867L() {
        this.f77127r.post(new Runnable() { // from class: com.google.android.exoplayer2.source.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f78738b.m70862C();
            }
        });
    }

    /* JADX INFO: renamed from: Q */
    private TrackOutput m70868Q(TrackId trackId) {
        int length = this.f77130u.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (trackId.equals(this.f77131v[i3])) {
                return this.f77130u[i3];
            }
        }
        SampleQueue sampleQueueM70958k = SampleQueue.m70958k(this.f77119j, this.f77114d, this.f77117h);
        sampleQueueM70958k.m70984d0(this);
        int i4 = length + 1;
        TrackId[] trackIdArr = (TrackId[]) Arrays.copyOf(this.f77131v, i4);
        trackIdArr[length] = trackId;
        this.f77131v = (TrackId[]) Util.m74038k(trackIdArr);
        SampleQueue[] sampleQueueArr = (SampleQueue[]) Arrays.copyOf(this.f77130u, i4);
        sampleQueueArr[length] = sampleQueueM70958k;
        this.f77130u = (SampleQueue[]) Util.m74038k(sampleQueueArr);
        return sampleQueueM70958k;
    }

    /* JADX INFO: renamed from: T */
    private boolean m70869T(boolean[] zArr, long j3) {
        int length = this.f77130u.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (!this.f77130u[i3].m70981Z(j3, false) && (zArr[i3] || !this.f77134y)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public void m70863D(SeekMap seekMap) {
        this.f77098A = this.f77129t == null ? seekMap : new SeekMap.Unseekable(C16907C.TIME_UNSET);
        this.f77099B = seekMap.getDurationUs();
        boolean z2 = !this.f77105H && seekMap.getDurationUs() == C16907C.TIME_UNSET;
        this.f77100C = z2;
        this.f77101D = z2 ? 7 : 1;
        this.f77118i.mo70914r(this.f77099B, seekMap.isSeekable(), this.f77100C);
        if (this.f77133x) {
            return;
        }
        m70864E();
    }

    /* JADX INFO: renamed from: W */
    private void m70871W() {
        ExtractingLoadable extractingLoadable = new ExtractingLoadable(this.f77112b, this.f77113c, this.f77123n, this, this.f77124o);
        if (this.f77133x) {
            Assertions.m73588g(m70892z());
            long j3 = this.f77099B;
            if (j3 != C16907C.TIME_UNSET && this.f77107J > j3) {
                this.f77110M = true;
                this.f77107J = C16907C.TIME_UNSET;
                return;
            }
            extractingLoadable.m70913h(((SeekMap) Assertions.m73586e(this.f77098A)).getSeekPoints(this.f77107J).f75316a.f75322b, this.f77107J);
            for (SampleQueue sampleQueue : this.f77130u) {
                sampleQueue.m70983b0(this.f77107J);
            }
            this.f77107J = C16907C.TIME_UNSET;
        }
        this.f77109L = m70890w();
        this.f77116g.m70840z(new LoadEventInfo(extractingLoadable.f77136a, extractingLoadable.f77146k, this.f77122m.m73370m(extractingLoadable, this, this.f77115f.mo73341b(this.f77101D))), 1, -1, null, 0, null, extractingLoadable.f77145j, this.f77099B);
    }

    /* JADX INFO: renamed from: X */
    private boolean m70872X() {
        return this.f77103F || m70892z();
    }

    /* JADX INFO: renamed from: t */
    private void m70887t() {
        Assertions.m73588g(this.f77133x);
        Assertions.m73586e(this.f77135z);
        Assertions.m73586e(this.f77098A);
    }

    /* JADX INFO: renamed from: u */
    private boolean m70888u(ExtractingLoadable extractingLoadable, int i3) {
        SeekMap seekMap;
        if (this.f77105H || !((seekMap = this.f77098A) == null || seekMap.getDurationUs() == C16907C.TIME_UNSET)) {
            this.f77109L = i3;
            return true;
        }
        if (this.f77133x && !m70872X()) {
            this.f77108K = true;
            return false;
        }
        this.f77103F = this.f77133x;
        this.f77106I = 0L;
        this.f77109L = 0;
        for (SampleQueue sampleQueue : this.f77130u) {
            sampleQueue.m70978V();
        }
        extractingLoadable.m70913h(0L, 0L);
        return true;
    }

    /* JADX INFO: renamed from: v */
    private static Map m70889v() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: w */
    private int m70890w() {
        int iM70969G = 0;
        for (SampleQueue sampleQueue : this.f77130u) {
            iM70969G += sampleQueue.m70969G();
        }
        return iM70969G;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public long m70891x(boolean z2) {
        long jMax = Long.MIN_VALUE;
        for (int i3 = 0; i3 < this.f77130u.length; i3++) {
            if (z2 || ((TrackState) Assertions.m73586e(this.f77135z)).f77156c[i3]) {
                jMax = Math.max(jMax, this.f77130u[i3].m70996z());
            }
        }
        return jMax;
    }

    /* JADX INFO: renamed from: z */
    private boolean m70892z() {
        return this.f77107J != C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: A */
    boolean m70893A(int i3) {
        return !m70872X() && this.f77130u[i3].m70972K(this.f77110M);
    }

    /* JADX INFO: renamed from: J */
    void m70896J() throws IOException {
        this.f77122m.m73367j(this.f77115f.mo73341b(this.f77101D));
    }

    /* JADX INFO: renamed from: K */
    void m70897K(int i3) throws IOException {
        this.f77130u[i3].m70973N();
        m70896J();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void mo70894F(ExtractingLoadable extractingLoadable, long j3, long j4, boolean z2) {
        StatsDataSource statsDataSource = extractingLoadable.f77138c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(extractingLoadable.f77136a, extractingLoadable.f77146k, statsDataSource.m73400i(), statsDataSource.m73401j(), j3, j4, statsDataSource.m73399g());
        this.f77115f.mo73340a(extractingLoadable.f77136a);
        this.f77116g.m70831q(loadEventInfo, 1, -1, null, 0, null, extractingLoadable.f77145j, this.f77099B);
        if (z2) {
            return;
        }
        for (SampleQueue sampleQueue : this.f77130u) {
            sampleQueue.m70978V();
        }
        if (this.f77104G > 0) {
            ((MediaPeriod.Callback) Assertions.m73586e(this.f77128s)).mo67543e(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public void mo70895I(ExtractingLoadable extractingLoadable, long j3, long j4) {
        SeekMap seekMap;
        if (this.f77099B == C16907C.TIME_UNSET && (seekMap = this.f77098A) != null) {
            boolean zIsSeekable = seekMap.isSeekable();
            long jM70891x = m70891x(true);
            long j5 = jM70891x == Long.MIN_VALUE ? 0L : jM70891x + 10000;
            this.f77099B = j5;
            this.f77118i.mo70914r(j5, zIsSeekable, this.f77100C);
        }
        StatsDataSource statsDataSource = extractingLoadable.f77138c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(extractingLoadable.f77136a, extractingLoadable.f77146k, statsDataSource.m73400i(), statsDataSource.m73401j(), j3, j4, statsDataSource.m73399g());
        this.f77115f.mo73340a(extractingLoadable.f77136a);
        this.f77116g.m70834t(loadEventInfo, 1, -1, null, 0, null, extractingLoadable.f77145j, this.f77099B);
        this.f77110M = true;
        ((MediaPeriod.Callback) Assertions.m73586e(this.f77128s)).mo67543e(this);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction mo70901P(ExtractingLoadable extractingLoadable, long j3, long j4, IOException iOException, int i3) {
        Loader.LoadErrorAction loadErrorActionM73362g;
        StatsDataSource statsDataSource = extractingLoadable.f77138c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(extractingLoadable.f77136a, extractingLoadable.f77146k, statsDataSource.m73400i(), statsDataSource.m73401j(), j3, j4, statsDataSource.m73399g());
        long jMo73342c = this.f77115f.mo73342c(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(1, -1, null, 0, null, Util.m74032h1(extractingLoadable.f77145j), Util.m74032h1(this.f77099B)), iOException, i3));
        if (jMo73342c == C16907C.TIME_UNSET) {
            loadErrorActionM73362g = Loader.f80151g;
        } else {
            int iM70890w = m70890w();
            loadErrorActionM73362g = m70888u(extractingLoadable, iM70890w) ? Loader.m73362g(iM70890w > this.f77109L, jMo73342c) : Loader.f80150f;
        }
        boolean zM73373c = loadErrorActionM73362g.m73373c();
        this.f77116g.m70836v(loadEventInfo, 1, -1, null, 0, null, extractingLoadable.f77145j, this.f77099B, iOException, !zM73373c);
        if (!zM73373c) {
            this.f77115f.mo73340a(extractingLoadable.f77136a);
        }
        return loadErrorActionM73362g;
    }

    /* JADX INFO: renamed from: R */
    int m70902R(int i3, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i4) {
        if (m70872X()) {
            return -3;
        }
        m70865G(i3);
        int iM70976S = this.f77130u[i3].m70976S(formatHolder, decoderInputBuffer, i4, this.f77110M);
        if (iM70976S == -3) {
            m70866H(i3);
        }
        return iM70976S;
    }

    /* JADX INFO: renamed from: S */
    public void m70903S() {
        if (this.f77133x) {
            for (SampleQueue sampleQueue : this.f77130u) {
                sampleQueue.m70975R();
            }
        }
        this.f77122m.m73369l(this);
        this.f77127r.removeCallbacksAndMessages(null);
        this.f77128s = null;
        this.f77111N = true;
    }

    /* JADX INFO: renamed from: V */
    int m70904V(int i3, long j3) {
        if (m70872X()) {
            return 0;
        }
        m70865G(i3);
        SampleQueue sampleQueue = this.f77130u[i3];
        int iM70967E = sampleQueue.m70967E(j3, this.f77110M);
        sampleQueue.m70985e0(iM70967E);
        if (iM70967E == 0) {
            m70866H(i3);
        }
        return iM70967E;
    }

    @Override // com.google.android.exoplayer2.source.SampleQueue.UpstreamFormatChangedListener
    /* JADX INFO: renamed from: a */
    public void mo70905a(Format format) {
        this.f77127r.post(this.f77125p);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: b */
    public long mo70674b(long j3, SeekParameters seekParameters) {
        m70887t();
        if (!this.f77098A.isSeekable()) {
            return 0L;
        }
        SeekMap.SeekPoints seekPoints = this.f77098A.getSeekPoints(j3);
        return seekParameters.m68037a(j3, seekPoints.f75316a.f75321a, seekPoints.f75317b.f75321a);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j3) {
        if (this.f77110M || this.f77122m.m73365h() || this.f77108K) {
            return false;
        }
        if (this.f77133x && this.f77104G == 0) {
            return false;
        }
        boolean zM73631f = this.f77124o.m73631f();
        if (this.f77122m.m73366i()) {
            return zM73631f;
        }
        m70871W();
        return true;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: d */
    public long mo70675d(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
        ExoTrackSelection exoTrackSelection;
        m70887t();
        TrackState trackState = this.f77135z;
        TrackGroupArray trackGroupArray = trackState.f77154a;
        boolean[] zArr3 = trackState.f77156c;
        int i3 = this.f77104G;
        int i4 = 0;
        for (int i5 = 0; i5 < exoTrackSelectionArr.length; i5++) {
            SampleStream sampleStream = sampleStreamArr[i5];
            if (sampleStream != null && (exoTrackSelectionArr[i5] == null || !zArr[i5])) {
                int i6 = ((SampleStreamImpl) sampleStream).f77150b;
                Assertions.m73588g(zArr3[i6]);
                this.f77104G--;
                zArr3[i6] = false;
                sampleStreamArr[i5] = null;
            }
        }
        boolean z2 = !this.f77102E ? j3 == 0 : i3 != 0;
        for (int i7 = 0; i7 < exoTrackSelectionArr.length; i7++) {
            if (sampleStreamArr[i7] == null && (exoTrackSelection = exoTrackSelectionArr[i7]) != null) {
                Assertions.m73588g(exoTrackSelection.length() == 1);
                Assertions.m73588g(exoTrackSelection.getIndexInTrackGroup(0) == 0);
                int iM71038c = trackGroupArray.m71038c(exoTrackSelection.getTrackGroup());
                Assertions.m73588g(!zArr3[iM71038c]);
                this.f77104G++;
                zArr3[iM71038c] = true;
                sampleStreamArr[i7] = new SampleStreamImpl(iM71038c);
                zArr2[i7] = true;
                if (!z2) {
                    SampleQueue sampleQueue = this.f77130u[iM71038c];
                    z2 = (sampleQueue.m70981Z(j3, true) || sampleQueue.m70966C() == 0) ? false : true;
                }
            }
        }
        if (this.f77104G == 0) {
            this.f77108K = false;
            this.f77103F = false;
            if (this.f77122m.m73366i()) {
                SampleQueue[] sampleQueueArr = this.f77130u;
                int length = sampleQueueArr.length;
                while (i4 < length) {
                    sampleQueueArr[i4].m70990r();
                    i4++;
                }
                this.f77122m.m73363e();
            } else {
                SampleQueue[] sampleQueueArr2 = this.f77130u;
                int length2 = sampleQueueArr2.length;
                while (i4 < length2) {
                    sampleQueueArr2[i4].m70978V();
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
        this.f77102E = true;
        return j3;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long j3, boolean z2) {
        m70887t();
        if (m70892z()) {
            return;
        }
        boolean[] zArr = this.f77135z.f77156c;
        int length = this.f77130u.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f77130u[i3].m70989q(j3, z2, zArr[i3]);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* JADX INFO: renamed from: e */
    public void mo69328e(final SeekMap seekMap) {
        this.f77127r.post(new Runnable() { // from class: com.google.android.exoplayer2.source.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f78739b.m70863D(seekMap);
            }
        });
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public void endTracks() {
        this.f77132w = true;
        this.f77127r.post(this.f77125p);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: f */
    public void mo70676f(MediaPeriod.Callback callback, long j3) {
        this.f77128s = callback;
        this.f77124o.m73631f();
        m70871W();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        long jM70891x;
        m70887t();
        if (this.f77110M || this.f77104G == 0) {
            return Long.MIN_VALUE;
        }
        if (m70892z()) {
            return this.f77107J;
        }
        if (this.f77134y) {
            int length = this.f77130u.length;
            jM70891x = Long.MAX_VALUE;
            for (int i3 = 0; i3 < length; i3++) {
                TrackState trackState = this.f77135z;
                if (trackState.f77155b[i3] && trackState.f77156c[i3] && !this.f77130u[i3].m70971J()) {
                    jM70891x = Math.min(jM70891x, this.f77130u[i3].m70996z());
                }
            }
        } else {
            jM70891x = Long.MAX_VALUE;
        }
        if (jM70891x == Long.MAX_VALUE) {
            jM70891x = m70891x(false);
        }
        return jM70891x == Long.MIN_VALUE ? this.f77106I : jM70891x;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        m70887t();
        return this.f77135z.f77154a;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f77122m.m73366i() && this.f77124o.m73630e();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws IOException {
        m70896J();
        if (this.f77110M && !this.f77133x) {
            throw ParserException.m67974a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.ReleaseCallback
    public void onLoaderReleased() {
        for (SampleQueue sampleQueue : this.f77130u) {
            sampleQueue.m70977T();
        }
        this.f77123n.release();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        if (!this.f77103F) {
            return C16907C.TIME_UNSET;
        }
        if (!this.f77110M && m70890w() <= this.f77109L) {
            return C16907C.TIME_UNSET;
        }
        this.f77103F = false;
        return this.f77106I;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long j3) {
        m70887t();
        boolean[] zArr = this.f77135z.f77155b;
        if (!this.f77098A.isSeekable()) {
            j3 = 0;
        }
        int i3 = 0;
        this.f77103F = false;
        this.f77106I = j3;
        if (m70892z()) {
            this.f77107J = j3;
            return j3;
        }
        if (this.f77101D != 7 && m70869T(zArr, j3)) {
            return j3;
        }
        this.f77108K = false;
        this.f77107J = j3;
        this.f77110M = false;
        if (this.f77122m.m73366i()) {
            SampleQueue[] sampleQueueArr = this.f77130u;
            int length = sampleQueueArr.length;
            while (i3 < length) {
                sampleQueueArr[i3].m70990r();
                i3++;
            }
            this.f77122m.m73363e();
        } else {
            this.f77122m.m73364f();
            SampleQueue[] sampleQueueArr2 = this.f77130u;
            int length2 = sampleQueueArr2.length;
            while (i3 < length2) {
                sampleQueueArr2[i3].m70978V();
                i3++;
            }
        }
        return j3;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public TrackOutput track(int i3, int i4) {
        return m70868Q(new TrackId(i3, false));
    }

    /* JADX INFO: renamed from: y */
    TrackOutput m70906y() {
        return m70868Q(new TrackId(0, true));
    }
}

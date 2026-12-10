package androidx.media3.exoplayer.hls;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.media3.common.DataReader;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.source.chunk.Chunk;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelectionUtil;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.extractor.AbstractC3087g;
import androidx.media3.extractor.DummyTrackOutput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.metadata.emsg.EventMessage;
import androidx.media3.extractor.metadata.emsg.EventMessageDecoder;
import androidx.media3.extractor.metadata.id3.PrivFrame;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.primitives.Ints;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
final class HlsSampleStreamWrapper implements Loader.Callback<Chunk>, Loader.ReleaseCallback, SequenceableLoader, ExtractorOutput, SampleQueue.UpstreamFormatChangedListener {

    /* JADX INFO: renamed from: a0 */
    private static final Set f41824a0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* JADX INFO: renamed from: A */
    private SparseIntArray f41825A;

    /* JADX INFO: renamed from: B */
    private TrackOutput f41826B;

    /* JADX INFO: renamed from: C */
    private int f41827C;

    /* JADX INFO: renamed from: D */
    private int f41828D;

    /* JADX INFO: renamed from: E */
    private boolean f41829E;

    /* JADX INFO: renamed from: F */
    private boolean f41830F;

    /* JADX INFO: renamed from: G */
    private int f41831G;

    /* JADX INFO: renamed from: H */
    private Format f41832H;

    /* JADX INFO: renamed from: I */
    private Format f41833I;

    /* JADX INFO: renamed from: J */
    private boolean f41834J;

    /* JADX INFO: renamed from: K */
    private TrackGroupArray f41835K;

    /* JADX INFO: renamed from: L */
    private Set f41836L;

    /* JADX INFO: renamed from: M */
    private int[] f41837M;

    /* JADX INFO: renamed from: N */
    private int f41838N;

    /* JADX INFO: renamed from: O */
    private boolean f41839O;

    /* JADX INFO: renamed from: P */
    private boolean[] f41840P;

    /* JADX INFO: renamed from: Q */
    private boolean[] f41841Q;

    /* JADX INFO: renamed from: R */
    private long f41842R;

    /* JADX INFO: renamed from: S */
    private long f41843S;

    /* JADX INFO: renamed from: T */
    private boolean f41844T;

    /* JADX INFO: renamed from: U */
    private boolean f41845U;

    /* JADX INFO: renamed from: V */
    private boolean f41846V;

    /* JADX INFO: renamed from: W */
    private boolean f41847W;

    /* JADX INFO: renamed from: X */
    private long f41848X;

    /* JADX INFO: renamed from: Y */
    private DrmInitData f41849Y;

    /* JADX INFO: renamed from: Z */
    private HlsMediaChunk f41850Z;

    /* JADX INFO: renamed from: b */
    private final String f41851b;

    /* JADX INFO: renamed from: c */
    private final int f41852c;

    /* JADX INFO: renamed from: d */
    private final Callback f41853d;

    /* JADX INFO: renamed from: f */
    private final HlsChunkSource f41854f;

    /* JADX INFO: renamed from: g */
    private final Allocator f41855g;

    /* JADX INFO: renamed from: h */
    private final Format f41856h;

    /* JADX INFO: renamed from: i */
    private final DrmSessionManager f41857i;

    /* JADX INFO: renamed from: j */
    private final DrmSessionEventListener.EventDispatcher f41858j;

    /* JADX INFO: renamed from: k */
    private final LoadErrorHandlingPolicy f41859k;

    /* JADX INFO: renamed from: m */
    private final MediaSourceEventListener.EventDispatcher f41861m;

    /* JADX INFO: renamed from: n */
    private final int f41862n;

    /* JADX INFO: renamed from: p */
    private final ArrayList f41864p;

    /* JADX INFO: renamed from: q */
    private final List f41865q;

    /* JADX INFO: renamed from: r */
    private final Runnable f41866r;

    /* JADX INFO: renamed from: s */
    private final Runnable f41867s;

    /* JADX INFO: renamed from: t */
    private final Handler f41868t;

    /* JADX INFO: renamed from: u */
    private final ArrayList f41869u;

    /* JADX INFO: renamed from: v */
    private final Map f41870v;

    /* JADX INFO: renamed from: w */
    private Chunk f41871w;

    /* JADX INFO: renamed from: x */
    private HlsSampleQueue[] f41872x;

    /* JADX INFO: renamed from: z */
    private Set f41874z;

    /* JADX INFO: renamed from: l */
    private final Loader f41860l = new Loader("Loader:HlsSampleStreamWrapper");

    /* JADX INFO: renamed from: o */
    private final HlsChunkSource.HlsChunkHolder f41863o = new HlsChunkSource.HlsChunkHolder();

    /* JADX INFO: renamed from: y */
    private int[] f41873y = new int[0];

    /* JADX INFO: loaded from: classes6.dex */
    public interface Callback extends SequenceableLoader.Callback<HlsSampleStreamWrapper> {
        /* JADX INFO: renamed from: c */
        void mo35136c(Uri uri);

        void onPrepared();
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static class EmsgUnwrappingTrackOutput implements TrackOutput {

        /* JADX INFO: renamed from: g */
        private static final Format f41875g = new Format.Builder().m31909i0(MimeTypes.APPLICATION_ID3).m31882H();

        /* JADX INFO: renamed from: h */
        private static final Format f41876h = new Format.Builder().m31909i0(MimeTypes.APPLICATION_EMSG).m31882H();

        /* JADX INFO: renamed from: a */
        private final EventMessageDecoder f41877a = new EventMessageDecoder();

        /* JADX INFO: renamed from: b */
        private final TrackOutput f41878b;

        /* JADX INFO: renamed from: c */
        private final Format f41879c;

        /* JADX INFO: renamed from: d */
        private Format f41880d;

        /* JADX INFO: renamed from: e */
        private byte[] f41881e;

        /* JADX INFO: renamed from: f */
        private int f41882f;

        public EmsgUnwrappingTrackOutput(TrackOutput trackOutput, int i3) {
            this.f41878b = trackOutput;
            if (i3 == 1) {
                this.f41879c = f41875g;
            } else {
                if (i3 != 3) {
                    throw new IllegalArgumentException("Unknown metadataType: " + i3);
                }
                this.f41879c = f41876h;
            }
            this.f41881e = new byte[0];
            this.f41882f = 0;
        }

        /* JADX INFO: renamed from: g */
        private boolean m35217g(EventMessage eventMessage) {
            Format formatMo32112v = eventMessage.mo32112v();
            return formatMo32112v != null && Util.m32981c(this.f41879c.f38947n, formatMo32112v.f38947n);
        }

        /* JADX INFO: renamed from: h */
        private void m35218h(int i3) {
            byte[] bArr = this.f41881e;
            if (bArr.length < i3) {
                this.f41881e = Arrays.copyOf(bArr, i3 + (i3 / 2));
            }
        }

        /* JADX INFO: renamed from: i */
        private ParsableByteArray m35219i(int i3, int i4) {
            int i5 = this.f41882f - i4;
            ParsableByteArray parsableByteArray = new ParsableByteArray(Arrays.copyOfRange(this.f41881e, i5 - i3, i5));
            byte[] bArr = this.f41881e;
            System.arraycopy(bArr, i5, bArr, 0, i4);
            this.f41882f = i4;
            return parsableByteArray;
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: a */
        public void mo35220a(ParsableByteArray parsableByteArray, int i3, int i4) {
            m35218h(this.f41882f + i3);
            parsableByteArray.m32863l(this.f41881e, this.f41882f, i3);
            this.f41882f += i3;
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo35221b(ParsableByteArray parsableByteArray, int i3) {
            AbstractC3087g.m37446b(this, parsableByteArray, i3);
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: c */
        public int mo35222c(DataReader dataReader, int i3, boolean z2, int i4) throws EOFException {
            m35218h(this.f41882f + i3);
            int i5 = dataReader.read(this.f41881e, this.f41882f, i3);
            if (i5 != -1) {
                this.f41882f += i5;
                return i5;
            }
            if (z2) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: d */
        public void mo35223d(Format format) {
            this.f41880d = format;
            this.f41878b.mo35223d(this.f41879c);
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: e */
        public /* synthetic */ int mo35224e(DataReader dataReader, int i3, boolean z2) {
            return AbstractC3087g.m37445a(this, dataReader, i3, z2);
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: f */
        public void mo35225f(long j3, int i3, int i4, int i5, TrackOutput.CryptoData cryptoData) {
            Assertions.m32644e(this.f41880d);
            ParsableByteArray parsableByteArrayM35219i = m35219i(i4, i5);
            if (!Util.m32981c(this.f41880d.f38947n, this.f41879c.f38947n)) {
                if (!MimeTypes.APPLICATION_EMSG.equals(this.f41880d.f38947n)) {
                    Log.m32767i("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.f41880d.f38947n);
                    return;
                }
                EventMessage eventMessageM37473c = this.f41877a.m37473c(parsableByteArrayM35219i);
                if (!m35217g(eventMessageM37473c)) {
                    Log.m32767i("HlsSampleStreamWrapper", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f41879c.f38947n, eventMessageM37473c.mo32112v()));
                    return;
                }
                parsableByteArrayM35219i = new ParsableByteArray((byte[]) Assertions.m32644e(eventMessageM37473c.mo32111u()));
            }
            int iM32854a = parsableByteArrayM35219i.m32854a();
            this.f41878b.mo35221b(parsableByteArrayM35219i, iM32854a);
            this.f41878b.mo35225f(j3, i3, iM32854a, i5, cryptoData);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class HlsSampleQueue extends SampleQueue {

        /* JADX INFO: renamed from: H */
        private final Map f41883H;

        /* JADX INFO: renamed from: I */
        private DrmInitData f41884I;

        private HlsSampleQueue(Allocator allocator, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, Map map) {
            super(allocator, drmSessionManager, eventDispatcher);
            this.f41883H = map;
        }

        /* JADX INFO: renamed from: e0 */
        private Metadata m35226e0(Metadata metadata) {
            if (metadata == null) {
                return null;
            }
            int iM32107e = metadata.m32107e();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i4 >= iM32107e) {
                    i4 = -1;
                    break;
                }
                Metadata.Entry entryM32106d = metadata.m32106d(i4);
                if ((entryM32106d instanceof PrivFrame) && "com.apple.streaming.transportStreamTimestamp".equals(((PrivFrame) entryM32106d).f44349c)) {
                    break;
                }
                i4++;
            }
            if (i4 == -1) {
                return metadata;
            }
            if (iM32107e == 1) {
                return null;
            }
            Metadata.Entry[] entryArr = new Metadata.Entry[iM32107e - 1];
            while (i3 < iM32107e) {
                if (i3 != i4) {
                    entryArr[i3 < i4 ? i3 : i3 - 1] = metadata.m32106d(i3);
                }
                i3++;
            }
            return new Metadata(entryArr);
        }

        @Override // androidx.media3.exoplayer.source.SampleQueue, androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: f */
        public void mo35225f(long j3, int i3, int i4, int i5, TrackOutput.CryptoData cryptoData) {
            super.mo35225f(j3, i3, i4, i5, cryptoData);
        }

        /* JADX INFO: renamed from: f0 */
        public void m35227f0(DrmInitData drmInitData) {
            this.f41884I = drmInitData;
            m36160F();
        }

        /* JADX INFO: renamed from: g0 */
        public void m35228g0(HlsMediaChunk hlsMediaChunk) {
            m36176c0(hlsMediaChunk.f41749k);
        }

        @Override // androidx.media3.exoplayer.source.SampleQueue
        /* JADX INFO: renamed from: u */
        public Format mo35229u(Format format) {
            DrmInitData drmInitData;
            DrmInitData drmInitData2 = this.f41884I;
            if (drmInitData2 == null) {
                drmInitData2 = format.f38950q;
            }
            if (drmInitData2 != null && (drmInitData = (DrmInitData) this.f41883H.get(drmInitData2.f38881d)) != null) {
                drmInitData2 = drmInitData;
            }
            Metadata metadataM35226e0 = m35226e0(format.f38945l);
            if (drmInitData2 != format.f38950q || metadataM35226e0 != format.f38945l) {
                format = format.m31843b().m31891Q(drmInitData2).m31902b0(metadataM35226e0).m31882H();
            }
            return super.mo35229u(format);
        }
    }

    public HlsSampleStreamWrapper(String str, int i3, Callback callback, HlsChunkSource hlsChunkSource, Map map, Allocator allocator, long j3, Format format, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, int i4) {
        this.f41851b = str;
        this.f41852c = i3;
        this.f41853d = callback;
        this.f41854f = hlsChunkSource;
        this.f41870v = map;
        this.f41855g = allocator;
        this.f41856h = format;
        this.f41857i = drmSessionManager;
        this.f41858j = eventDispatcher;
        this.f41859k = loadErrorHandlingPolicy;
        this.f41861m = eventDispatcher2;
        this.f41862n = i4;
        Set set = f41824a0;
        this.f41874z = new HashSet(set.size());
        this.f41825A = new SparseIntArray(set.size());
        this.f41872x = new HlsSampleQueue[0];
        this.f41841Q = new boolean[0];
        this.f41840P = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.f41864p = arrayList;
        this.f41865q = Collections.unmodifiableList(arrayList);
        this.f41869u = new ArrayList();
        this.f41866r = new Runnable() { // from class: androidx.media3.exoplayer.hls.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f41920b.m35168H();
            }
        };
        this.f41867s = new Runnable() { // from class: androidx.media3.exoplayer.hls.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f41921b.m35169Q();
            }
        };
        this.f41868t = Util.m33032v();
        this.f41842R = j3;
        this.f41843S = j3;
    }

    /* JADX INFO: renamed from: A */
    private static int m35163A(int i3) {
        if (i3 == 1) {
            return 2;
        }
        if (i3 != 2) {
            return i3 != 3 ? 0 : 1;
        }
        return 3;
    }

    /* JADX INFO: renamed from: B */
    private void m35164B(HlsMediaChunk hlsMediaChunk) {
        this.f41850Z = hlsMediaChunk;
        this.f41832H = hlsMediaChunk.f43005d;
        this.f41843S = C16907C.TIME_UNSET;
        this.f41864p.add(hlsMediaChunk);
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        for (HlsSampleQueue hlsSampleQueue : this.f41872x) {
            builderM80202o.mo80186a(Integer.valueOf(hlsSampleQueue.m36159D()));
        }
        hlsMediaChunk.m35112l(this, builderM80202o.m80218m());
        for (HlsSampleQueue hlsSampleQueue2 : this.f41872x) {
            hlsSampleQueue2.m35228g0(hlsMediaChunk);
            if (hlsMediaChunk.f41752n) {
                hlsSampleQueue2.m36177d0();
            }
        }
    }

    /* JADX INFO: renamed from: C */
    private static boolean m35165C(Chunk chunk) {
        return chunk instanceof HlsMediaChunk;
    }

    /* JADX INFO: renamed from: D */
    private boolean m35166D() {
        return this.f41843S != C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: G */
    private void m35167G() {
        int i3 = this.f41835K.f42897b;
        int[] iArr = new int[i3];
        this.f41837M = iArr;
        Arrays.fill(iArr, -1);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = 0;
            while (true) {
                HlsSampleQueue[] hlsSampleQueueArr = this.f41872x;
                if (i5 >= hlsSampleQueueArr.length) {
                    break;
                }
                if (m35186x((Format) Assertions.m32648i(hlsSampleQueueArr[i5].m36158C()), this.f41835K.m36219b(i4).m32404c(0))) {
                    this.f41837M[i4] = i5;
                    break;
                }
                i5++;
            }
        }
        Iterator it = this.f41869u.iterator();
        while (it.hasNext()) {
            ((HlsSampleStream) it.next()).m35161b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public void m35168H() {
        if (!this.f41834J && this.f41837M == null && this.f41829E) {
            for (HlsSampleQueue hlsSampleQueue : this.f41872x) {
                if (hlsSampleQueue.m36158C() == null) {
                    return;
                }
            }
            if (this.f41835K != null) {
                m35167G();
                return;
            }
            m35177l();
            m35172Z();
            this.f41853d.onPrepared();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public void m35169Q() {
        this.f41829E = true;
        m35168H();
    }

    /* JADX INFO: renamed from: U */
    private void m35170U() {
        for (HlsSampleQueue hlsSampleQueue : this.f41872x) {
            hlsSampleQueue.m36169T(this.f41844T);
        }
        this.f41844T = false;
    }

    /* JADX INFO: renamed from: V */
    private boolean m35171V(long j3) {
        int length = this.f41872x.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (!this.f41872x[i3].m36171W(j3, false) && (this.f41841Q[i3] || !this.f41839O)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Z */
    private void m35172Z() {
        this.f41830F = true;
    }

    /* JADX INFO: renamed from: e0 */
    private void m35173e0(SampleStream[] sampleStreamArr) {
        this.f41869u.clear();
        for (SampleStream sampleStream : sampleStreamArr) {
            if (sampleStream != null) {
                this.f41869u.add((HlsSampleStream) sampleStream);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m35176i() {
        Assertions.m32646g(this.f41830F);
        Assertions.m32644e(this.f41835K);
        Assertions.m32644e(this.f41836L);
    }

    /* JADX INFO: renamed from: l */
    private void m35177l() {
        Format format;
        int length = this.f41872x.length;
        int i3 = 0;
        int i4 = -2;
        int i5 = -1;
        while (true) {
            int i6 = 2;
            if (i3 >= length) {
                break;
            }
            String str = ((Format) Assertions.m32648i(this.f41872x[i3].m36158C())).f38947n;
            if (!androidx.media3.common.MimeTypes.m32130r(str)) {
                i6 = androidx.media3.common.MimeTypes.m32127o(str) ? 1 : androidx.media3.common.MimeTypes.m32129q(str) ? 3 : -2;
            }
            if (m35163A(i6) > m35163A(i4)) {
                i5 = i3;
                i4 = i6;
            } else if (i6 == i4 && i5 != -1) {
                i5 = -1;
            }
            i3++;
        }
        TrackGroup trackGroupM35083k = this.f41854f.m35083k();
        int i7 = trackGroupM35083k.f39523b;
        this.f41838N = -1;
        this.f41837M = new int[length];
        for (int i8 = 0; i8 < length; i8++) {
            this.f41837M[i8] = i8;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        int i9 = 0;
        while (i9 < length) {
            Format format2 = (Format) Assertions.m32648i(this.f41872x[i9].m36158C());
            if (i9 == i5) {
                Format[] formatArr = new Format[i7];
                for (int i10 = 0; i10 < i7; i10++) {
                    Format formatM32404c = trackGroupM35083k.m32404c(i10);
                    if (i4 == 1 && (format = this.f41856h) != null) {
                        formatM32404c = formatM32404c.m31848k(format);
                    }
                    formatArr[i10] = i7 == 1 ? format2.m31848k(formatM32404c) : m35182t(formatM32404c, format2, true);
                }
                trackGroupArr[i9] = new TrackGroup(this.f41851b, formatArr);
                this.f41838N = i9;
            } else {
                Format format3 = (i4 == 2 && androidx.media3.common.MimeTypes.m32127o(format2.f38947n)) ? this.f41856h : null;
                StringBuilder sb = new StringBuilder();
                sb.append(this.f41851b);
                sb.append(":muxed:");
                sb.append(i9 < i5 ? i9 : i9 - 1);
                trackGroupArr[i9] = new TrackGroup(sb.toString(), m35182t(format3, format2, false));
            }
            i9++;
        }
        this.f41835K = m35181s(trackGroupArr);
        Assertions.m32646g(this.f41836L == null);
        this.f41836L = Collections.emptySet();
    }

    /* JADX INFO: renamed from: n */
    private boolean m35178n(int i3) {
        for (int i4 = i3; i4 < this.f41864p.size(); i4++) {
            if (((HlsMediaChunk) this.f41864p.get(i4)).f41752n) {
                return false;
            }
        }
        HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) this.f41864p.get(i3);
        for (int i5 = 0; i5 < this.f41872x.length; i5++) {
            if (this.f41872x[i5].m36184z() > hlsMediaChunk.m35111k(i5)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    private static DummyTrackOutput m35179q(int i3, int i4) {
        Log.m32767i("HlsSampleStreamWrapper", "Unmapped track with id " + i3 + " of type " + i4);
        return new DummyTrackOutput();
    }

    /* JADX INFO: renamed from: r */
    private SampleQueue m35180r(int i3, int i4) {
        int length = this.f41872x.length;
        boolean z2 = true;
        if (i4 != 1 && i4 != 2) {
            z2 = false;
        }
        HlsSampleQueue hlsSampleQueue = new HlsSampleQueue(this.f41855g, this.f41857i, this.f41858j, this.f41870v);
        hlsSampleQueue.m36173Y(this.f41842R);
        if (z2) {
            hlsSampleQueue.m35227f0(this.f41849Y);
        }
        hlsSampleQueue.m36172X(this.f41848X);
        HlsMediaChunk hlsMediaChunk = this.f41850Z;
        if (hlsMediaChunk != null) {
            hlsSampleQueue.m35228g0(hlsMediaChunk);
        }
        hlsSampleQueue.m36174a0(this);
        int i5 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.f41873y, i5);
        this.f41873y = iArrCopyOf;
        iArrCopyOf[length] = i3;
        this.f41872x = (HlsSampleQueue[]) Util.m32942J0(this.f41872x, hlsSampleQueue);
        boolean[] zArrCopyOf = Arrays.copyOf(this.f41841Q, i5);
        this.f41841Q = zArrCopyOf;
        zArrCopyOf[length] = z2;
        this.f41839O |= z2;
        this.f41874z.add(Integer.valueOf(i4));
        this.f41825A.append(i4, length);
        if (m35163A(i4) > m35163A(this.f41827C)) {
            this.f41828D = length;
            this.f41827C = i4;
        }
        this.f41840P = Arrays.copyOf(this.f41840P, i5);
        return hlsSampleQueue;
    }

    /* JADX INFO: renamed from: s */
    private TrackGroupArray m35181s(TrackGroup[] trackGroupArr) {
        for (int i3 = 0; i3 < trackGroupArr.length; i3++) {
            TrackGroup trackGroup = trackGroupArr[i3];
            Format[] formatArr = new Format[trackGroup.f39523b];
            for (int i4 = 0; i4 < trackGroup.f39523b; i4++) {
                Format formatM32404c = trackGroup.m32404c(i4);
                formatArr[i4] = formatM32404c.m31844c(this.f41857i.mo34947a(formatM32404c));
            }
            trackGroupArr[i3] = new TrackGroup(trackGroup.f39524c, formatArr);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    /* JADX INFO: renamed from: t */
    private static Format m35182t(Format format, Format format2, boolean z2) {
        String strM32116d;
        String strM32119g;
        if (format == null) {
            return format2;
        }
        int iM32123k = androidx.media3.common.MimeTypes.m32123k(format2.f38947n);
        if (Util.m32945L(format.f38944k, iM32123k) == 1) {
            strM32116d = Util.m32947M(format.f38944k, iM32123k);
            strM32119g = androidx.media3.common.MimeTypes.m32119g(strM32116d);
        } else {
            strM32116d = androidx.media3.common.MimeTypes.m32116d(format.f38944k, format2.f38947n);
            strM32119g = format2.f38947n;
        }
        Format.Builder builderM31886L = format2.m31843b().m31897W(format.f38936b).m31899Y(format.f38937c).m31900Z(format.f38938d).m31911k0(format.f38939f).m31907g0(format.f38940g).m31884J(z2 ? format.f38941h : -1).m31904d0(z2 ? format.f38942i : -1).m31886L(strM32116d);
        if (iM32123k == 2) {
            builderM31886L.m31916p0(format.f38952s).m31895U(format.f38953t).m31894T(format.f38954u);
        }
        if (strM32119g != null) {
            builderM31886L.m31909i0(strM32119g);
        }
        int i3 = format.f38925A;
        if (i3 != -1 && iM32123k == 1) {
            builderM31886L.m31885K(i3);
        }
        Metadata metadataM32104b = format.f38945l;
        if (metadataM32104b != null) {
            Metadata metadata = format2.f38945l;
            if (metadata != null) {
                metadataM32104b = metadata.m32104b(metadataM32104b);
            }
            builderM31886L.m31902b0(metadataM32104b);
        }
        return builderM31886L.m31882H();
    }

    /* JADX INFO: renamed from: u */
    private void m35183u(int i3) {
        Assertions.m32646g(!this.f41860l.m36783i());
        while (true) {
            if (i3 >= this.f41864p.size()) {
                i3 = -1;
                break;
            } else if (m35178n(i3)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 == -1) {
            return;
        }
        long j3 = m35187y().f43009h;
        HlsMediaChunk hlsMediaChunkM35184v = m35184v(i3);
        if (this.f41864p.isEmpty()) {
            this.f41843S = this.f41842R;
        } else {
            ((HlsMediaChunk) Iterables.m80393i(this.f41864p)).m35113m();
        }
        this.f41846V = false;
        this.f41861m.m36023C(this.f41827C, hlsMediaChunkM35184v.f43008g, j3);
    }

    /* JADX INFO: renamed from: v */
    private HlsMediaChunk m35184v(int i3) {
        HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) this.f41864p.get(i3);
        ArrayList arrayList = this.f41864p;
        Util.m32956Q0(arrayList, i3, arrayList.size());
        for (int i4 = 0; i4 < this.f41872x.length; i4++) {
            this.f41872x[i4].m36180r(hlsMediaChunk.m35111k(i4));
        }
        return hlsMediaChunk;
    }

    /* JADX INFO: renamed from: w */
    private boolean m35185w(HlsMediaChunk hlsMediaChunk) {
        int i3 = hlsMediaChunk.f41749k;
        int length = this.f41872x.length;
        for (int i4 = 0; i4 < length; i4++) {
            if (this.f41840P[i4] && this.f41872x[i4].m36164N() == i3) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: x */
    private static boolean m35186x(Format format, Format format2) {
        String str = format.f38947n;
        String str2 = format2.f38947n;
        int iM32123k = androidx.media3.common.MimeTypes.m32123k(str);
        if (iM32123k != 3) {
            return iM32123k == androidx.media3.common.MimeTypes.m32123k(str2);
        }
        if (Util.m32981c(str, str2)) {
            return !(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str)) || format.f38930F == format2.f38930F;
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    private HlsMediaChunk m35187y() {
        ArrayList arrayList = this.f41864p;
        return (HlsMediaChunk) arrayList.get(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: z */
    private TrackOutput m35188z(int i3, int i4) {
        Assertions.m32640a(f41824a0.contains(Integer.valueOf(i4)));
        int i5 = this.f41825A.get(i4, -1);
        if (i5 == -1) {
            return null;
        }
        if (this.f41874z.add(Integer.valueOf(i4))) {
            this.f41873y[i5] = i3;
        }
        return this.f41873y[i5] == i3 ? this.f41872x[i5] : m35179q(i3, i4);
    }

    /* JADX INFO: renamed from: E */
    public boolean m35189E(int i3) {
        return !m35166D() && this.f41872x[i3].m36162H(this.f41846V);
    }

    /* JADX INFO: renamed from: F */
    public boolean m35190F() {
        return this.f41827C == 2;
    }

    /* JADX INFO: renamed from: I */
    public void m35191I() {
        this.f41860l.m36784j();
        this.f41854f.m35086o();
    }

    /* JADX INFO: renamed from: J */
    public void m35192J(int i3) {
        m35191I();
        this.f41872x[i3].m36163K();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public void mo35214m(Chunk chunk, long j3, long j4, boolean z2) {
        this.f41871w = null;
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f43002a, chunk.f43003b, chunk.m36328d(), chunk.m36327c(), j3, j4, chunk.m36325a());
        this.f41859k.mo36769a(chunk.f43002a);
        this.f41861m.m36030q(loadEventInfo, chunk.f43004c, this.f41852c, chunk.f43005d, chunk.f43006e, chunk.f43007f, chunk.f43008g, chunk.f43009h);
        if (z2) {
            return;
        }
        if (m35166D() || this.f41831G == 0) {
            m35170U();
        }
        if (this.f41831G > 0) {
            this.f41853d.mo33809h(this);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void mo35215o(Chunk chunk, long j3, long j4) {
        this.f41871w = null;
        this.f41854f.m35088q(chunk);
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f43002a, chunk.f43003b, chunk.m36328d(), chunk.m36327c(), j3, j4, chunk.m36325a());
        this.f41859k.mo36769a(chunk.f43002a);
        this.f41861m.m36033t(loadEventInfo, chunk.f43004c, this.f41852c, chunk.f43005d, chunk.f43006e, chunk.f43007f, chunk.f43008g, chunk.f43009h);
        if (this.f41830F) {
            this.f41853d.mo33809h(this);
        } else {
            mo35129b(new LoadingInfo.Builder().m33839f(this.f41842R).m33837d());
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction mo35212j(Chunk chunk, long j3, long j4, IOException iOException, int i3) {
        Loader.LoadErrorAction loadErrorActionM36779g;
        int i4;
        boolean zM35165C = m35165C(chunk);
        if (zM35165C && !((HlsMediaChunk) chunk).m35114o() && (iOException instanceof HttpDataSource.InvalidResponseCodeException) && ((i4 = ((HttpDataSource.InvalidResponseCodeException) iOException).f40145f) == 410 || i4 == 404)) {
            return Loader.f43483d;
        }
        long jM36325a = chunk.m36325a();
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f43002a, chunk.f43003b, chunk.m36328d(), chunk.m36327c(), j3, j4, jM36325a);
        LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo = new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(chunk.f43004c, this.f41852c, chunk.f43005d, chunk.f43006e, chunk.f43007f, Util.m33016n1(chunk.f43008g), Util.m33016n1(chunk.f43009h)), iOException, i3);
        LoadErrorHandlingPolicy.FallbackSelection fallbackSelectionMo36771c = this.f41859k.mo36771c(TrackSelectionUtil.m36640c(this.f41854f.m35084l()), loadErrorInfo);
        boolean zM35085n = (fallbackSelectionMo36771c == null || fallbackSelectionMo36771c.f43477a != 2) ? false : this.f41854f.m35085n(chunk, fallbackSelectionMo36771c.f43478b);
        if (zM35085n) {
            if (zM35165C && jM36325a == 0) {
                ArrayList arrayList = this.f41864p;
                Assertions.m32646g(((HlsMediaChunk) arrayList.remove(arrayList.size() - 1)) == chunk);
                if (this.f41864p.isEmpty()) {
                    this.f41843S = this.f41842R;
                } else {
                    ((HlsMediaChunk) Iterables.m80393i(this.f41864p)).m35113m();
                }
            }
            loadErrorActionM36779g = Loader.f43485f;
        } else {
            long jMo36772d = this.f41859k.mo36772d(loadErrorInfo);
            loadErrorActionM36779g = jMo36772d != C16907C.TIME_UNSET ? Loader.m36779g(false, jMo36772d) : Loader.f43486g;
        }
        Loader.LoadErrorAction loadErrorAction = loadErrorActionM36779g;
        boolean zM36791c = loadErrorAction.m36791c();
        this.f41861m.m36035v(loadEventInfo, chunk.f43004c, this.f41852c, chunk.f43005d, chunk.f43006e, chunk.f43007f, chunk.f43008g, chunk.f43009h, iOException, !zM36791c);
        if (!zM36791c) {
            this.f41871w = null;
            this.f41859k.mo36769a(chunk.f43002a);
        }
        if (zM35085n) {
            if (this.f41830F) {
                this.f41853d.mo33809h(this);
            } else {
                mo35129b(new LoadingInfo.Builder().m33839f(this.f41842R).m33837d());
            }
        }
        return loadErrorAction;
    }

    /* JADX INFO: renamed from: N */
    public void m35196N() {
        this.f41874z.clear();
    }

    /* JADX INFO: renamed from: O */
    public boolean m35197O(Uri uri, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, boolean z2) {
        LoadErrorHandlingPolicy.FallbackSelection fallbackSelectionMo36771c;
        if (!this.f41854f.m35087p(uri)) {
            return true;
        }
        long j3 = (z2 || (fallbackSelectionMo36771c = this.f41859k.mo36771c(TrackSelectionUtil.m36640c(this.f41854f.m35084l()), loadErrorInfo)) == null || fallbackSelectionMo36771c.f43477a != 2) ? -9223372036854775807L : fallbackSelectionMo36771c.f43478b;
        return this.f41854f.m35089r(uri, j3) && j3 != C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: P */
    public void m35198P() {
        if (this.f41864p.isEmpty()) {
            return;
        }
        HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) Iterables.m80393i(this.f41864p);
        int iM35080c = this.f41854f.m35080c(hlsMediaChunk);
        if (iM35080c == 1) {
            hlsMediaChunk.m35115t();
        } else if (iM35080c == 2 && !this.f41846V && this.f41860l.m36783i()) {
            this.f41860l.m36780e();
        }
    }

    /* JADX INFO: renamed from: R */
    public void m35199R(TrackGroup[] trackGroupArr, int i3, int... iArr) {
        this.f41835K = m35181s(trackGroupArr);
        this.f41836L = new HashSet();
        for (int i4 : iArr) {
            this.f41836L.add(this.f41835K.m36219b(i4));
        }
        this.f41838N = i3;
        Handler handler = this.f41868t;
        final Callback callback = this.f41853d;
        Objects.requireNonNull(callback);
        handler.post(new Runnable() { // from class: androidx.media3.exoplayer.hls.c
            @Override // java.lang.Runnable
            public final void run() {
                callback.onPrepared();
            }
        });
        m35172Z();
    }

    /* JADX INFO: renamed from: S */
    public int m35200S(int i3, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i4) {
        if (m35166D()) {
            return -3;
        }
        int i5 = 0;
        if (!this.f41864p.isEmpty()) {
            int i6 = 0;
            while (i6 < this.f41864p.size() - 1 && m35185w((HlsMediaChunk) this.f41864p.get(i6))) {
                i6++;
            }
            Util.m32956Q0(this.f41864p, 0, i6);
            HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) this.f41864p.get(0);
            Format format = hlsMediaChunk.f43005d;
            if (!format.equals(this.f41833I)) {
                this.f41861m.m36027h(this.f41852c, format, hlsMediaChunk.f43006e, hlsMediaChunk.f43007f, hlsMediaChunk.f43008g);
            }
            this.f41833I = format;
        }
        if (!this.f41864p.isEmpty() && !((HlsMediaChunk) this.f41864p.get(0)).m35114o()) {
            return -3;
        }
        int iM36166P = this.f41872x[i3].m36166P(formatHolder, decoderInputBuffer, i4, this.f41846V);
        if (iM36166P == -5) {
            Format formatM31848k = (Format) Assertions.m32644e(formatHolder.f40669b);
            if (i3 == this.f41828D) {
                int iM81710d = Ints.m81710d(this.f41872x[i3].m36164N());
                while (i5 < this.f41864p.size() && ((HlsMediaChunk) this.f41864p.get(i5)).f41749k != iM81710d) {
                    i5++;
                }
                formatM31848k = formatM31848k.m31848k(i5 < this.f41864p.size() ? ((HlsMediaChunk) this.f41864p.get(i5)).f43005d : (Format) Assertions.m32644e(this.f41832H));
            }
            formatHolder.f40669b = formatM31848k;
        }
        return iM36166P;
    }

    /* JADX INFO: renamed from: T */
    public void m35201T() {
        if (this.f41830F) {
            for (HlsSampleQueue hlsSampleQueue : this.f41872x) {
                hlsSampleQueue.m36165O();
            }
        }
        this.f41860l.m36787m(this);
        this.f41868t.removeCallbacksAndMessages(null);
        this.f41834J = true;
        this.f41869u.clear();
    }

    /* JADX INFO: renamed from: W */
    public boolean m35202W(long j3, boolean z2) {
        this.f41842R = j3;
        if (m35166D()) {
            this.f41843S = j3;
            return true;
        }
        if (this.f41829E && !z2 && m35171V(j3)) {
            return false;
        }
        this.f41843S = j3;
        this.f41846V = false;
        this.f41864p.clear();
        if (this.f41860l.m36783i()) {
            if (this.f41829E) {
                for (HlsSampleQueue hlsSampleQueue : this.f41872x) {
                    hlsSampleQueue.m36179p();
                }
            }
            this.f41860l.m36780e();
        } else {
            this.f41860l.m36781f();
            m35170U();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0121  */
    /* JADX INFO: renamed from: X */
    public boolean m35203X(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3, boolean z2) {
        boolean z3;
        m35176i();
        int i3 = this.f41831G;
        int i4 = 0;
        for (int i5 = 0; i5 < exoTrackSelectionArr.length; i5++) {
            HlsSampleStream hlsSampleStream = (HlsSampleStream) sampleStreamArr[i5];
            if (hlsSampleStream != null && (exoTrackSelectionArr[i5] == null || !zArr[i5])) {
                this.f41831G--;
                hlsSampleStream.m35162d();
                sampleStreamArr[i5] = null;
            }
        }
        boolean z4 = z2 || (!this.f41845U ? j3 == this.f41842R : i3 != 0);
        ExoTrackSelection exoTrackSelectionM35084l = this.f41854f.m35084l();
        boolean z5 = z4;
        ExoTrackSelection exoTrackSelection = exoTrackSelectionM35084l;
        for (int i6 = 0; i6 < exoTrackSelectionArr.length; i6++) {
            ExoTrackSelection exoTrackSelection2 = exoTrackSelectionArr[i6];
            if (exoTrackSelection2 != null) {
                int iM36220c = this.f41835K.m36220c(exoTrackSelection2.getTrackGroup());
                if (iM36220c == this.f41838N) {
                    this.f41854f.m35092v(exoTrackSelection2);
                    exoTrackSelection = exoTrackSelection2;
                }
                if (sampleStreamArr[i6] == null) {
                    this.f41831G++;
                    HlsSampleStream hlsSampleStream2 = new HlsSampleStream(this, iM36220c);
                    sampleStreamArr[i6] = hlsSampleStream2;
                    zArr2[i6] = true;
                    if (this.f41837M != null) {
                        hlsSampleStream2.m35161b();
                        if (!z5) {
                            HlsSampleQueue hlsSampleQueue = this.f41872x[this.f41837M[iM36220c]];
                            z5 = (hlsSampleQueue.m36184z() == 0 || hlsSampleQueue.m36171W(j3, true)) ? false : true;
                        }
                    }
                }
            }
        }
        if (this.f41831G == 0) {
            this.f41854f.m35090s();
            this.f41833I = null;
            this.f41844T = true;
            this.f41864p.clear();
            if (this.f41860l.m36783i()) {
                if (this.f41829E) {
                    HlsSampleQueue[] hlsSampleQueueArr = this.f41872x;
                    int length = hlsSampleQueueArr.length;
                    while (i4 < length) {
                        hlsSampleQueueArr[i4].m36179p();
                        i4++;
                    }
                }
                this.f41860l.m36780e();
            } else {
                m35170U();
            }
        } else {
            if (this.f41864p.isEmpty() || Util.m32981c(exoTrackSelection, exoTrackSelectionM35084l)) {
                z3 = z2;
            } else {
                if (!this.f41845U) {
                    long j4 = j3 < 0 ? -j3 : 0L;
                    HlsMediaChunk hlsMediaChunkM35187y = m35187y();
                    exoTrackSelection.mo35099h(j3, j4, C16907C.TIME_UNSET, this.f41865q, this.f41854f.m35078a(hlsMediaChunkM35187y, j3));
                    if (exoTrackSelection.getSelectedIndexInTrackGroup() == this.f41854f.m35083k().m32405d(hlsMediaChunkM35187y.f43005d)) {
                        z3 = z2;
                    }
                }
                this.f41844T = true;
                z3 = true;
                z5 = true;
            }
            if (z5) {
                m35202W(j3, z3);
                while (i4 < sampleStreamArr.length) {
                    if (sampleStreamArr[i4] != null) {
                        zArr2[i4] = true;
                    }
                    i4++;
                }
            }
        }
        m35173e0(sampleStreamArr);
        this.f41845U = true;
        return z5;
    }

    /* JADX INFO: renamed from: Y */
    public void m35204Y(DrmInitData drmInitData) {
        if (Util.m32981c(this.f41849Y, drmInitData)) {
            return;
        }
        this.f41849Y = drmInitData;
        int i3 = 0;
        while (true) {
            HlsSampleQueue[] hlsSampleQueueArr = this.f41872x;
            if (i3 >= hlsSampleQueueArr.length) {
                return;
            }
            if (this.f41841Q[i3]) {
                hlsSampleQueueArr[i3].m35227f0(drmInitData);
            }
            i3++;
        }
    }

    @Override // androidx.media3.exoplayer.source.SampleQueue.UpstreamFormatChangedListener
    /* JADX INFO: renamed from: a */
    public void mo35205a(Format format) {
        this.f41868t.post(this.f41866r);
    }

    /* JADX INFO: renamed from: a0 */
    public void m35206a0(boolean z2) {
        this.f41854f.m35091u(z2);
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: b */
    public boolean mo35129b(LoadingInfo loadingInfo) {
        List listEmptyList;
        long jMax;
        if (this.f41846V || this.f41860l.m36783i() || this.f41860l.m36782h()) {
            return false;
        }
        if (m35166D()) {
            listEmptyList = Collections.emptyList();
            jMax = this.f41843S;
            for (HlsSampleQueue hlsSampleQueue : this.f41872x) {
                hlsSampleQueue.m36173Y(this.f41843S);
            }
        } else {
            listEmptyList = this.f41865q;
            HlsMediaChunk hlsMediaChunkM35187y = m35187y();
            jMax = hlsMediaChunkM35187y.mo35110f() ? hlsMediaChunkM35187y.f43009h : Math.max(this.f41842R, hlsMediaChunkM35187y.f43008g);
        }
        List list = listEmptyList;
        long j3 = jMax;
        this.f41863o.m35096a();
        this.f41854f.m35081f(loadingInfo, j3, list, this.f41830F || !list.isEmpty(), this.f41863o);
        HlsChunkSource.HlsChunkHolder hlsChunkHolder = this.f41863o;
        boolean z2 = hlsChunkHolder.f41722b;
        Chunk chunk = hlsChunkHolder.f41721a;
        Uri uri = hlsChunkHolder.f41723c;
        if (z2) {
            this.f41843S = C16907C.TIME_UNSET;
            this.f41846V = true;
            return true;
        }
        if (chunk == null) {
            if (uri != null) {
                this.f41853d.mo35136c(uri);
            }
            return false;
        }
        if (m35165C(chunk)) {
            m35164B((HlsMediaChunk) chunk);
        }
        this.f41871w = chunk;
        this.f41861m.m36039z(new LoadEventInfo(chunk.f43002a, chunk.f43003b, this.f41860l.m36788n(chunk, this, this.f41859k.mo36770b(chunk.f43004c))), chunk.f43004c, this.f41852c, chunk.f43005d, chunk.f43006e, chunk.f43007f, chunk.f43008g, chunk.f43009h);
        return true;
    }

    /* JADX INFO: renamed from: b0 */
    public void m35207b0(long j3) {
        if (this.f41848X != j3) {
            this.f41848X = j3;
            for (HlsSampleQueue hlsSampleQueue : this.f41872x) {
                hlsSampleQueue.m36172X(j3);
            }
        }
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    /* JADX INFO: renamed from: c */
    public void mo35208c(SeekMap seekMap) {
    }

    /* JADX INFO: renamed from: c0 */
    public int m35209c0(int i3, long j3) {
        if (m35166D()) {
            return 0;
        }
        HlsSampleQueue hlsSampleQueue = this.f41872x[i3];
        int iM36157B = hlsSampleQueue.m36157B(j3, this.f41846V);
        HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) Iterables.m80394j(this.f41864p, null);
        if (hlsMediaChunk != null && !hlsMediaChunk.m35114o()) {
            iM36157B = Math.min(iM36157B, hlsMediaChunk.m35111k(i3) - hlsSampleQueue.m36184z());
        }
        hlsSampleQueue.m36175b0(iM36157B);
        return iM36157B;
    }

    /* JADX INFO: renamed from: d */
    public long m35210d(long j3, SeekParameters seekParameters) {
        return this.f41854f.m35079b(j3, seekParameters);
    }

    /* JADX INFO: renamed from: d0 */
    public void m35211d0(int i3) {
        m35176i();
        Assertions.m32644e(this.f41837M);
        int i4 = this.f41837M[i3];
        Assertions.m32646g(this.f41840P[i4]);
        this.f41840P[i4] = false;
    }

    public void discardBuffer(long j3, boolean z2) {
        if (!this.f41829E || m35166D()) {
            return;
        }
        int length = this.f41872x.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f41872x[i3].m36178o(j3, z2, this.f41840P[i3]);
        }
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void endTracks() {
        this.f41847W = true;
        this.f41868t.post(this.f41867s);
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public long getBufferedPositionUs() {
        if (this.f41846V) {
            return Long.MIN_VALUE;
        }
        if (m35166D()) {
            return this.f41843S;
        }
        long jMax = this.f41842R;
        HlsMediaChunk hlsMediaChunkM35187y = m35187y();
        if (!hlsMediaChunkM35187y.mo35110f()) {
            if (this.f41864p.size() > 1) {
                ArrayList arrayList = this.f41864p;
                hlsMediaChunkM35187y = (HlsMediaChunk) arrayList.get(arrayList.size() - 2);
            } else {
                hlsMediaChunkM35187y = null;
            }
        }
        if (hlsMediaChunkM35187y != null) {
            jMax = Math.max(jMax, hlsMediaChunkM35187y.f43009h);
        }
        if (this.f41829E) {
            for (HlsSampleQueue hlsSampleQueue : this.f41872x) {
                jMax = Math.max(jMax, hlsSampleQueue.m36182w());
            }
        }
        return jMax;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        if (m35166D()) {
            return this.f41843S;
        }
        if (this.f41846V) {
            return Long.MIN_VALUE;
        }
        return m35187y().f43009h;
    }

    public TrackGroupArray getTrackGroups() {
        m35176i();
        return this.f41835K;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public boolean isLoading() {
        return this.f41860l.m36783i();
    }

    /* JADX INFO: renamed from: k */
    public int m35213k(int i3) {
        m35176i();
        Assertions.m32644e(this.f41837M);
        int i4 = this.f41837M[i3];
        if (i4 == -1) {
            return this.f41836L.contains(this.f41835K.m36219b(i3)) ? -3 : -2;
        }
        boolean[] zArr = this.f41840P;
        if (zArr[i4]) {
            return -2;
        }
        zArr[i4] = true;
        return i4;
    }

    public void maybeThrowPrepareError() throws ParserException {
        m35191I();
        if (this.f41846V && !this.f41830F) {
            throw ParserException.m32133a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.ReleaseCallback
    public void onLoaderReleased() {
        for (HlsSampleQueue hlsSampleQueue : this.f41872x) {
            hlsSampleQueue.m36167Q();
        }
    }

    /* JADX INFO: renamed from: p */
    public void m35216p() {
        if (this.f41830F) {
            return;
        }
        mo35129b(new LoadingInfo.Builder().m33839f(this.f41842R).m33837d());
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
        if (this.f41860l.m36782h() || m35166D()) {
            return;
        }
        if (this.f41860l.m36783i()) {
            Assertions.m32644e(this.f41871w);
            if (this.f41854f.m35093w(j3, this.f41871w, this.f41865q)) {
                this.f41860l.m36780e();
                return;
            }
            return;
        }
        int size = this.f41865q.size();
        while (size > 0 && this.f41854f.m35080c((HlsMediaChunk) this.f41865q.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.f41865q.size()) {
            m35183u(size);
        }
        int iM35082i = this.f41854f.m35082i(j3, this.f41865q);
        if (iM35082i < this.f41864p.size()) {
            m35183u(iM35082i);
        }
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public TrackOutput track(int i3, int i4) {
        TrackOutput trackOutputM35180r;
        if (!f41824a0.contains(Integer.valueOf(i4))) {
            int i5 = 0;
            while (true) {
                TrackOutput[] trackOutputArr = this.f41872x;
                if (i5 >= trackOutputArr.length) {
                    trackOutputM35180r = null;
                    break;
                }
                if (this.f41873y[i5] == i3) {
                    trackOutputM35180r = trackOutputArr[i5];
                    break;
                }
                i5++;
            }
        } else {
            trackOutputM35180r = m35188z(i3, i4);
        }
        if (trackOutputM35180r == null) {
            if (this.f41847W) {
                return m35179q(i3, i4);
            }
            trackOutputM35180r = m35180r(i3, i4);
        }
        if (i4 != 5) {
            return trackOutputM35180r;
        }
        if (this.f41826B == null) {
            this.f41826B = new EmsgUnwrappingTrackOutput(trackOutputM35180r, this.f41862n);
        }
        return this.f41826B;
    }
}

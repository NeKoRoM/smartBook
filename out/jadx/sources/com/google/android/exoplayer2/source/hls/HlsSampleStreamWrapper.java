package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.extractor.AbstractC9871f;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.emsg.EventMessageDecoder;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionUtil;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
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

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
final class HlsSampleStreamWrapper implements Loader.Callback<Chunk>, Loader.ReleaseCallback, SequenceableLoader, ExtractorOutput, SampleQueue.UpstreamFormatChangedListener {

    /* JADX INFO: renamed from: a0 */
    private static final Set f77922a0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* JADX INFO: renamed from: A */
    private SparseIntArray f77923A;

    /* JADX INFO: renamed from: B */
    private TrackOutput f77924B;

    /* JADX INFO: renamed from: C */
    private int f77925C;

    /* JADX INFO: renamed from: D */
    private int f77926D;

    /* JADX INFO: renamed from: E */
    private boolean f77927E;

    /* JADX INFO: renamed from: F */
    private boolean f77928F;

    /* JADX INFO: renamed from: G */
    private int f77929G;

    /* JADX INFO: renamed from: H */
    private Format f77930H;

    /* JADX INFO: renamed from: I */
    private Format f77931I;

    /* JADX INFO: renamed from: J */
    private boolean f77932J;

    /* JADX INFO: renamed from: K */
    private TrackGroupArray f77933K;

    /* JADX INFO: renamed from: L */
    private Set f77934L;

    /* JADX INFO: renamed from: M */
    private int[] f77935M;

    /* JADX INFO: renamed from: N */
    private int f77936N;

    /* JADX INFO: renamed from: O */
    private boolean f77937O;

    /* JADX INFO: renamed from: P */
    private boolean[] f77938P;

    /* JADX INFO: renamed from: Q */
    private boolean[] f77939Q;

    /* JADX INFO: renamed from: R */
    private long f77940R;

    /* JADX INFO: renamed from: S */
    private long f77941S;

    /* JADX INFO: renamed from: T */
    private boolean f77942T;

    /* JADX INFO: renamed from: U */
    private boolean f77943U;

    /* JADX INFO: renamed from: V */
    private boolean f77944V;

    /* JADX INFO: renamed from: W */
    private boolean f77945W;

    /* JADX INFO: renamed from: X */
    private long f77946X;

    /* JADX INFO: renamed from: Y */
    private DrmInitData f77947Y;

    /* JADX INFO: renamed from: Z */
    private HlsMediaChunk f77948Z;

    /* JADX INFO: renamed from: b */
    private final String f77949b;

    /* JADX INFO: renamed from: c */
    private final int f77950c;

    /* JADX INFO: renamed from: d */
    private final Callback f77951d;

    /* JADX INFO: renamed from: f */
    private final HlsChunkSource f77952f;

    /* JADX INFO: renamed from: g */
    private final Allocator f77953g;

    /* JADX INFO: renamed from: h */
    private final Format f77954h;

    /* JADX INFO: renamed from: i */
    private final DrmSessionManager f77955i;

    /* JADX INFO: renamed from: j */
    private final DrmSessionEventListener.EventDispatcher f77956j;

    /* JADX INFO: renamed from: k */
    private final LoadErrorHandlingPolicy f77957k;

    /* JADX INFO: renamed from: m */
    private final MediaSourceEventListener.EventDispatcher f77959m;

    /* JADX INFO: renamed from: n */
    private final int f77960n;

    /* JADX INFO: renamed from: p */
    private final ArrayList f77962p;

    /* JADX INFO: renamed from: q */
    private final List f77963q;

    /* JADX INFO: renamed from: r */
    private final Runnable f77964r;

    /* JADX INFO: renamed from: s */
    private final Runnable f77965s;

    /* JADX INFO: renamed from: t */
    private final Handler f77966t;

    /* JADX INFO: renamed from: u */
    private final ArrayList f77967u;

    /* JADX INFO: renamed from: v */
    private final Map f77968v;

    /* JADX INFO: renamed from: w */
    private Chunk f77969w;

    /* JADX INFO: renamed from: x */
    private HlsSampleQueue[] f77970x;

    /* JADX INFO: renamed from: z */
    private Set f77972z;

    /* JADX INFO: renamed from: l */
    private final Loader f77958l = new Loader("Loader:HlsSampleStreamWrapper");

    /* JADX INFO: renamed from: o */
    private final HlsChunkSource.HlsChunkHolder f77961o = new HlsChunkSource.HlsChunkHolder();

    /* JADX INFO: renamed from: y */
    private int[] f77971y = new int[0];

    /* JADX INFO: loaded from: classes2.dex */
    public interface Callback extends SequenceableLoader.Callback<HlsSampleStreamWrapper> {
        /* JADX INFO: renamed from: c */
        void mo71575c(Uri uri);

        void onPrepared();
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class EmsgUnwrappingTrackOutput implements TrackOutput {

        /* JADX INFO: renamed from: g */
        private static final Format f77973g = new Format.Builder().m67634g0(MimeTypes.APPLICATION_ID3).m67608G();

        /* JADX INFO: renamed from: h */
        private static final Format f77974h = new Format.Builder().m67634g0(MimeTypes.APPLICATION_EMSG).m67608G();

        /* JADX INFO: renamed from: a */
        private final EventMessageDecoder f77975a = new EventMessageDecoder();

        /* JADX INFO: renamed from: b */
        private final TrackOutput f77976b;

        /* JADX INFO: renamed from: c */
        private final Format f77977c;

        /* JADX INFO: renamed from: d */
        private Format f77978d;

        /* JADX INFO: renamed from: e */
        private byte[] f77979e;

        /* JADX INFO: renamed from: f */
        private int f77980f;

        public EmsgUnwrappingTrackOutput(TrackOutput trackOutput, int i3) {
            this.f77976b = trackOutput;
            if (i3 == 1) {
                this.f77977c = f77973g;
            } else {
                if (i3 != 3) {
                    throw new IllegalArgumentException("Unknown metadataType: " + i3);
                }
                this.f77977c = f77974h;
            }
            this.f77979e = new byte[0];
            this.f77980f = 0;
        }

        /* JADX INFO: renamed from: g */
        private boolean m71641g(EventMessage eventMessage) {
            Format formatMo69030v = eventMessage.mo69030v();
            return formatMo69030v != null && Util.m74015c(this.f77977c.f73597n, formatMo69030v.f73597n);
        }

        /* JADX INFO: renamed from: h */
        private void m71642h(int i3) {
            byte[] bArr = this.f77979e;
            if (bArr.length < i3) {
                this.f77979e = Arrays.copyOf(bArr, i3 + (i3 / 2));
            }
        }

        /* JADX INFO: renamed from: i */
        private ParsableByteArray m71643i(int i3, int i4) {
            int i5 = this.f77980f - i4;
            ParsableByteArray parsableByteArray = new ParsableByteArray(Arrays.copyOfRange(this.f77979e, i5 - i3, i5));
            byte[] bArr = this.f77979e;
            System.arraycopy(bArr, i5, bArr, 0, i4);
            this.f77980f = i4;
            return parsableByteArray;
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: a */
        public int mo69329a(DataReader dataReader, int i3, boolean z2, int i4) throws EOFException {
            m71642h(this.f77980f + i3);
            int i5 = dataReader.read(this.f77979e, this.f77980f, i3);
            if (i5 != -1) {
                this.f77980f += i5;
                return i5;
            }
            if (z2) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: b */
        public /* synthetic */ int mo69330b(DataReader dataReader, int i3, boolean z2) {
            return AbstractC9871f.m69459a(this, dataReader, i3, z2);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo69331c(ParsableByteArray parsableByteArray, int i3) {
            AbstractC9871f.m69460b(this, parsableByteArray, i3);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: d */
        public void mo69332d(Format format) {
            this.f77978d = format;
            this.f77976b.mo69332d(this.f77977c);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: e */
        public void mo69333e(long j3, int i3, int i4, int i5, TrackOutput.CryptoData cryptoData) {
            Assertions.m73586e(this.f77978d);
            ParsableByteArray parsableByteArrayM71643i = m71643i(i4, i5);
            if (!Util.m74015c(this.f77978d.f73597n, this.f77977c.f73597n)) {
                if (!MimeTypes.APPLICATION_EMSG.equals(this.f77978d.f73597n)) {
                    Log.m73742i("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.f77978d.f73597n);
                    return;
                }
                EventMessage eventMessageM70293c = this.f77975a.m70293c(parsableByteArrayM71643i);
                if (!m71641g(eventMessageM70293c)) {
                    Log.m73742i("HlsSampleStreamWrapper", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f77977c.f73597n, eventMessageM70293c.mo69030v()));
                    return;
                }
                parsableByteArrayM71643i = new ParsableByteArray((byte[]) Assertions.m73586e(eventMessageM70293c.mo69029u()));
            }
            int iM73855a = parsableByteArrayM71643i.m73855a();
            this.f77976b.mo69331c(parsableByteArrayM71643i, iM73855a);
            this.f77976b.mo69333e(j3, i3, iM73855a, i5, cryptoData);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: f */
        public void mo69334f(ParsableByteArray parsableByteArray, int i3, int i4) {
            m71642h(this.f77980f + i3);
            parsableByteArray.m73864l(this.f77979e, this.f77980f, i3);
            this.f77980f += i3;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class HlsSampleQueue extends SampleQueue {

        /* JADX INFO: renamed from: H */
        private final Map f77981H;

        /* JADX INFO: renamed from: I */
        private DrmInitData f77982I;

        private HlsSampleQueue(Allocator allocator, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, Map map) {
            super(allocator, drmSessionManager, eventDispatcher);
            this.f77981H = map;
        }

        /* JADX INFO: renamed from: h0 */
        private Metadata m71644h0(Metadata metadata) {
            if (metadata == null) {
                return null;
            }
            int iM70272e = metadata.m70272e();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i4 >= iM70272e) {
                    i4 = -1;
                    break;
                }
                Metadata.Entry entryM70271d = metadata.m70271d(i4);
                if ((entryM70271d instanceof PrivFrame) && "com.apple.streaming.transportStreamTimestamp".equals(((PrivFrame) entryM70271d).f76629c)) {
                    break;
                }
                i4++;
            }
            if (i4 == -1) {
                return metadata;
            }
            if (iM70272e == 1) {
                return null;
            }
            Metadata.Entry[] entryArr = new Metadata.Entry[iM70272e - 1];
            while (i3 < iM70272e) {
                if (i3 != i4) {
                    entryArr[i3 < i4 ? i3 : i3 - 1] = metadata.m70271d(i3);
                }
                i3++;
            }
            return new Metadata(entryArr);
        }

        @Override // com.google.android.exoplayer2.source.SampleQueue, com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: e */
        public void mo69333e(long j3, int i3, int i4, int i5, TrackOutput.CryptoData cryptoData) {
            super.mo69333e(j3, i3, i4, i5, cryptoData);
        }

        /* JADX INFO: renamed from: i0 */
        public void m71645i0(DrmInitData drmInitData) {
            this.f77982I = drmInitData;
            m70970I();
        }

        /* JADX INFO: renamed from: j0 */
        public void m71646j0(HlsMediaChunk hlsMediaChunk) {
            m70986f0(hlsMediaChunk.f77846k);
        }

        @Override // com.google.android.exoplayer2.source.SampleQueue
        /* JADX INFO: renamed from: w */
        public Format mo70993w(Format format) {
            DrmInitData drmInitData;
            DrmInitData drmInitData2 = this.f77982I;
            if (drmInitData2 == null) {
                drmInitData2 = format.f73600q;
            }
            if (drmInitData2 != null && (drmInitData = (DrmInitData) this.f77981H.get(drmInitData2.f75152d)) != null) {
                drmInitData2 = drmInitData;
            }
            Metadata metadataM71644h0 = m71644h0(format.f73595l);
            if (drmInitData2 != format.f73600q || metadataM71644h0 != format.f73595l) {
                format = format.m67570b().m67616O(drmInitData2).m67627Z(metadataM71644h0).m67608G();
            }
            return super.mo70993w(format);
        }
    }

    public HlsSampleStreamWrapper(String str, int i3, Callback callback, HlsChunkSource hlsChunkSource, Map map, Allocator allocator, long j3, Format format, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, int i4) {
        this.f77949b = str;
        this.f77950c = i3;
        this.f77951d = callback;
        this.f77952f = hlsChunkSource;
        this.f77968v = map;
        this.f77953g = allocator;
        this.f77954h = format;
        this.f77955i = drmSessionManager;
        this.f77956j = eventDispatcher;
        this.f77957k = loadErrorHandlingPolicy;
        this.f77959m = eventDispatcher2;
        this.f77960n = i4;
        Set set = f77922a0;
        this.f77972z = new HashSet(set.size());
        this.f77923A = new SparseIntArray(set.size());
        this.f77970x = new HlsSampleQueue[0];
        this.f77939Q = new boolean[0];
        this.f77938P = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.f77962p = arrayList;
        this.f77963q = Collections.unmodifiableList(arrayList);
        this.f77967u = new ArrayList();
        this.f77964r = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f78019b.m71593D();
            }
        };
        this.f77965s = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f78020b.m71594O();
            }
        };
        this.f77966t = Util.m74062w();
        this.f77940R = j3;
        this.f77941S = j3;
    }

    /* JADX INFO: renamed from: C */
    private void m71592C() {
        int i3 = this.f77933K.f77304b;
        int[] iArr = new int[i3];
        this.f77935M = iArr;
        Arrays.fill(iArr, -1);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = 0;
            while (true) {
                HlsSampleQueue[] hlsSampleQueueArr = this.f77970x;
                if (i5 >= hlsSampleQueueArr.length) {
                    break;
                }
                if (m71611t((Format) Assertions.m73590i(hlsSampleQueueArr[i5].m70968F()), this.f77933K.m71037b(i4).m71032c(0))) {
                    this.f77935M[i4] = i5;
                    break;
                }
                i5++;
            }
        }
        Iterator it = this.f77967u.iterator();
        while (it.hasNext()) {
            ((HlsSampleStream) it.next()).m71590b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public void m71593D() {
        if (!this.f77932J && this.f77935M == null && this.f77927E) {
            for (HlsSampleQueue hlsSampleQueue : this.f77970x) {
                if (hlsSampleQueue.m70968F() == null) {
                    return;
                }
            }
            if (this.f77933K != null) {
                m71592C();
                return;
            }
            m71602j();
            m71597Y();
            this.f77951d.onPrepared();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public void m71594O() {
        this.f77927E = true;
        m71593D();
    }

    /* JADX INFO: renamed from: T */
    private void m71595T() {
        for (HlsSampleQueue hlsSampleQueue : this.f77970x) {
            hlsSampleQueue.m70979W(this.f77942T);
        }
        this.f77942T = false;
    }

    /* JADX INFO: renamed from: U */
    private boolean m71596U(long j3) {
        int length = this.f77970x.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (!this.f77970x[i3].m70981Z(j3, false) && (this.f77939Q[i3] || !this.f77937O)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Y */
    private void m71597Y() {
        this.f77928F = true;
    }

    /* JADX INFO: renamed from: d0 */
    private void m71599d0(SampleStream[] sampleStreamArr) {
        this.f77967u.clear();
        for (SampleStream sampleStream : sampleStreamArr) {
            if (sampleStream != null) {
                this.f77967u.add((HlsSampleStream) sampleStream);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private void m71601h() {
        Assertions.m73588g(this.f77928F);
        Assertions.m73586e(this.f77933K);
        Assertions.m73586e(this.f77934L);
    }

    /* JADX INFO: renamed from: j */
    private void m71602j() {
        Format format;
        int length = this.f77970x.length;
        int i3 = 0;
        int i4 = -2;
        int i5 = -1;
        while (true) {
            int i6 = 2;
            if (i3 >= length) {
                break;
            }
            String str = ((Format) Assertions.m73590i(this.f77970x[i3].m70968F())).f73597n;
            if (!com.google.android.exoplayer2.util.MimeTypes.m73782s(str)) {
                i6 = com.google.android.exoplayer2.util.MimeTypes.m73778o(str) ? 1 : com.google.android.exoplayer2.util.MimeTypes.m73781r(str) ? 3 : -2;
            }
            if (m71614w(i6) > m71614w(i4)) {
                i5 = i3;
                i4 = i6;
            } else if (i6 == i4 && i5 != -1) {
                i5 = -1;
            }
            i3++;
        }
        TrackGroup trackGroupM71531k = this.f77952f.m71531k();
        int i7 = trackGroupM71531k.f77296b;
        this.f77936N = -1;
        this.f77935M = new int[length];
        for (int i8 = 0; i8 < length; i8++) {
            this.f77935M[i8] = i8;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        int i9 = 0;
        while (i9 < length) {
            Format format2 = (Format) Assertions.m73590i(this.f77970x[i9].m70968F());
            if (i9 == i5) {
                Format[] formatArr = new Format[i7];
                for (int i10 = 0; i10 < i7; i10++) {
                    Format formatM71032c = trackGroupM71531k.m71032c(i10);
                    if (i4 == 1 && (format = this.f77954h) != null) {
                        formatM71032c = formatM71032c.m67575k(format);
                    }
                    formatArr[i10] = i7 == 1 ? format2.m67575k(formatM71032c) : m71607p(formatM71032c, format2, true);
                }
                trackGroupArr[i9] = new TrackGroup(this.f77949b, formatArr);
                this.f77936N = i9;
            } else {
                Format format3 = (i4 == 2 && com.google.android.exoplayer2.util.MimeTypes.m73778o(format2.f73597n)) ? this.f77954h : null;
                StringBuilder sb = new StringBuilder();
                sb.append(this.f77949b);
                sb.append(":muxed:");
                sb.append(i9 < i5 ? i9 : i9 - 1);
                trackGroupArr[i9] = new TrackGroup(sb.toString(), m71607p(format3, format2, false));
            }
            i9++;
        }
        this.f77933K = m71606o(trackGroupArr);
        Assertions.m73588g(this.f77934L == null);
        this.f77934L = Collections.emptySet();
    }

    /* JADX INFO: renamed from: k */
    private boolean m71603k(int i3) {
        for (int i4 = i3; i4 < this.f77962p.size(); i4++) {
            if (((HlsMediaChunk) this.f77962p.get(i4)).f77849n) {
                return false;
            }
        }
        HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) this.f77962p.get(i3);
        for (int i5 = 0; i5 < this.f77970x.length; i5++) {
            if (this.f77970x[i5].m70966C() > hlsMediaChunk.m71554k(i5)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    private static DummyTrackOutput m71604m(int i3, int i4) {
        Log.m73742i("HlsSampleStreamWrapper", "Unmapped track with id " + i3 + " of type " + i4);
        return new DummyTrackOutput();
    }

    /* JADX INFO: renamed from: n */
    private SampleQueue m71605n(int i3, int i4) {
        int length = this.f77970x.length;
        boolean z2 = true;
        if (i4 != 1 && i4 != 2) {
            z2 = false;
        }
        HlsSampleQueue hlsSampleQueue = new HlsSampleQueue(this.f77953g, this.f77955i, this.f77956j, this.f77968v);
        hlsSampleQueue.m70983b0(this.f77940R);
        if (z2) {
            hlsSampleQueue.m71645i0(this.f77947Y);
        }
        hlsSampleQueue.m70982a0(this.f77946X);
        HlsMediaChunk hlsMediaChunk = this.f77948Z;
        if (hlsMediaChunk != null) {
            hlsSampleQueue.m71646j0(hlsMediaChunk);
        }
        hlsSampleQueue.m70984d0(this);
        int i5 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.f77971y, i5);
        this.f77971y = iArrCopyOf;
        iArrCopyOf[length] = i3;
        this.f77970x = (HlsSampleQueue[]) Util.m73966E0(this.f77970x, hlsSampleQueue);
        boolean[] zArrCopyOf = Arrays.copyOf(this.f77939Q, i5);
        this.f77939Q = zArrCopyOf;
        zArrCopyOf[length] = z2;
        this.f77937O |= z2;
        this.f77972z.add(Integer.valueOf(i4));
        this.f77923A.append(i4, length);
        if (m71614w(i4) > m71614w(this.f77925C)) {
            this.f77926D = length;
            this.f77925C = i4;
        }
        this.f77938P = Arrays.copyOf(this.f77938P, i5);
        return hlsSampleQueue;
    }

    /* JADX INFO: renamed from: o */
    private TrackGroupArray m71606o(TrackGroup[] trackGroupArr) {
        for (int i3 = 0; i3 < trackGroupArr.length; i3++) {
            TrackGroup trackGroup = trackGroupArr[i3];
            Format[] formatArr = new Format[trackGroup.f77296b];
            for (int i4 = 0; i4 < trackGroup.f77296b; i4++) {
                Format formatM71032c = trackGroup.m71032c(i4);
                formatArr[i4] = formatM71032c.m67571c(this.f77955i.mo69157c(formatM71032c));
            }
            trackGroupArr[i3] = new TrackGroup(trackGroup.f77297c, formatArr);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    /* JADX INFO: renamed from: p */
    private static Format m71607p(Format format, Format format2, boolean z2) {
        String strM73767d;
        String strM73770g;
        if (format == null) {
            return format2;
        }
        int iM73774k = com.google.android.exoplayer2.util.MimeTypes.m73774k(format2.f73597n);
        if (Util.m73977K(format.f73594k, iM73774k) == 1) {
            strM73767d = Util.m73979L(format.f73594k, iM73774k);
            strM73770g = com.google.android.exoplayer2.util.MimeTypes.m73770g(strM73767d);
        } else {
            strM73767d = com.google.android.exoplayer2.util.MimeTypes.m73767d(format.f73594k, format2.f73597n);
            strM73770g = format2.f73597n;
        }
        Format.Builder builderM67612K = format2.m67570b().m67622U(format.f73586b).m67624W(format.f73587c).m67625X(format.f73588d).m67636i0(format.f73589f).m67632e0(format.f73590g).m67610I(z2 ? format.f73591h : -1).m67629b0(z2 ? format.f73592i : -1).m67612K(strM73767d);
        if (iM73774k == 2) {
            builderM67612K.m67641n0(format.f73602s).m67620S(format.f73603t).m67619R(format.f73604u);
        }
        if (strM73770g != null) {
            builderM67612K.m67634g0(strM73770g);
        }
        int i3 = format.f73576A;
        if (i3 != -1 && iM73774k == 1) {
            builderM67612K.m67611J(i3);
        }
        Metadata metadataM70269b = format.f73595l;
        if (metadataM70269b != null) {
            Metadata metadata = format2.f73595l;
            if (metadata != null) {
                metadataM70269b = metadata.m70269b(metadataM70269b);
            }
            builderM67612K.m67627Z(metadataM70269b);
        }
        return builderM67612K.m67608G();
    }

    /* JADX INFO: renamed from: q */
    private void m71608q(int i3) {
        Assertions.m73588g(!this.f77958l.m73366i());
        while (true) {
            if (i3 >= this.f77962p.size()) {
                i3 = -1;
                break;
            } else if (m71603k(i3)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 == -1) {
            return;
        }
        long j3 = m71612u().f77446h;
        HlsMediaChunk hlsMediaChunkM71609r = m71609r(i3);
        if (this.f77962p.isEmpty()) {
            this.f77941S = this.f77940R;
        } else {
            ((HlsMediaChunk) Iterables.m80393i(this.f77962p)).m71556m();
        }
        this.f77944V = false;
        this.f77959m.m70824C(this.f77925C, hlsMediaChunkM71609r.f77445g, j3);
    }

    /* JADX INFO: renamed from: r */
    private HlsMediaChunk m71609r(int i3) {
        HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) this.f77962p.get(i3);
        ArrayList arrayList = this.f77962p;
        Util.m73982M0(arrayList, i3, arrayList.size());
        for (int i4 = 0; i4 < this.f77970x.length; i4++) {
            this.f77970x[i4].m70992u(hlsMediaChunk.m71554k(i4));
        }
        return hlsMediaChunk;
    }

    /* JADX INFO: renamed from: s */
    private boolean m71610s(HlsMediaChunk hlsMediaChunk) {
        int i3 = hlsMediaChunk.f77846k;
        int length = this.f77970x.length;
        for (int i4 = 0; i4 < length; i4++) {
            if (this.f77938P[i4] && this.f77970x[i4].m70974Q() == i3) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    private static boolean m71611t(Format format, Format format2) {
        String str = format.f73597n;
        String str2 = format2.f73597n;
        int iM73774k = com.google.android.exoplayer2.util.MimeTypes.m73774k(str);
        if (iM73774k != 3) {
            return iM73774k == com.google.android.exoplayer2.util.MimeTypes.m73774k(str2);
        }
        if (Util.m74015c(str, str2)) {
            return !(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str)) || format.f73581F == format2.f73581F;
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    private HlsMediaChunk m71612u() {
        ArrayList arrayList = this.f77962p;
        return (HlsMediaChunk) arrayList.get(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: v */
    private TrackOutput m71613v(int i3, int i4) {
        Assertions.m73582a(f77922a0.contains(Integer.valueOf(i4)));
        int i5 = this.f77923A.get(i4, -1);
        if (i5 == -1) {
            return null;
        }
        if (this.f77972z.add(Integer.valueOf(i4))) {
            this.f77971y[i5] = i3;
        }
        return this.f77971y[i5] == i3 ? this.f77970x[i5] : m71604m(i3, i4);
    }

    /* JADX INFO: renamed from: w */
    private static int m71614w(int i3) {
        if (i3 == 1) {
            return 2;
        }
        if (i3 != 2) {
            return i3 != 3 ? 0 : 1;
        }
        return 3;
    }

    /* JADX INFO: renamed from: x */
    private void m71615x(HlsMediaChunk hlsMediaChunk) {
        this.f77948Z = hlsMediaChunk;
        this.f77930H = hlsMediaChunk.f77442d;
        this.f77941S = C16907C.TIME_UNSET;
        this.f77962p.add(hlsMediaChunk);
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        for (HlsSampleQueue hlsSampleQueue : this.f77970x) {
            builderM80202o.mo80186a(Integer.valueOf(hlsSampleQueue.m70969G()));
        }
        hlsMediaChunk.m71555l(this, builderM80202o.m80218m());
        for (HlsSampleQueue hlsSampleQueue2 : this.f77970x) {
            hlsSampleQueue2.m71646j0(hlsMediaChunk);
            if (hlsMediaChunk.f77849n) {
                hlsSampleQueue2.m70987g0();
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private static boolean m71616y(Chunk chunk) {
        return chunk instanceof HlsMediaChunk;
    }

    /* JADX INFO: renamed from: z */
    private boolean m71617z() {
        return this.f77941S != C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: A */
    public boolean m71618A(int i3) {
        return !m71617z() && this.f77970x[i3].m70972K(this.f77944V);
    }

    /* JADX INFO: renamed from: B */
    public boolean m71619B() {
        return this.f77925C == 2;
    }

    /* JADX INFO: renamed from: E */
    public void m71620E() {
        this.f77958l.maybeThrowError();
        this.f77952f.m71534o();
    }

    /* JADX INFO: renamed from: G */
    public void m71621G(int i3) {
        m71620E();
        this.f77970x[i3].m70973N();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public void mo70894F(Chunk chunk, long j3, long j4, boolean z2) {
        this.f77969w = null;
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f77439a, chunk.f77440b, chunk.m71181d(), chunk.m71180c(), j3, j4, chunk.m71178a());
        this.f77957k.mo73340a(chunk.f77439a);
        this.f77959m.m70831q(loadEventInfo, chunk.f77441c, this.f77950c, chunk.f77442d, chunk.f77443e, chunk.f77444f, chunk.f77445g, chunk.f77446h);
        if (z2) {
            return;
        }
        if (m71617z() || this.f77929G == 0) {
            m71595T();
        }
        if (this.f77929G > 0) {
            this.f77951d.mo67543e(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void mo70895I(Chunk chunk, long j3, long j4) {
        this.f77969w = null;
        this.f77952f.m71536q(chunk);
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f77439a, chunk.f77440b, chunk.m71181d(), chunk.m71180c(), j3, j4, chunk.m71178a());
        this.f77957k.mo73340a(chunk.f77439a);
        this.f77959m.m70834t(loadEventInfo, chunk.f77441c, this.f77950c, chunk.f77442d, chunk.f77443e, chunk.f77444f, chunk.f77445g, chunk.f77446h);
        if (this.f77928F) {
            this.f77951d.mo67543e(this);
        } else {
            continueLoading(this.f77940R);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction mo70901P(Chunk chunk, long j3, long j4, IOException iOException, int i3) {
        Loader.LoadErrorAction loadErrorActionM73362g;
        int i4;
        boolean zM71616y = m71616y(chunk);
        if (zM71616y && !((HlsMediaChunk) chunk).m71557o() && (iOException instanceof HttpDataSource.InvalidResponseCodeException) && ((i4 = ((HttpDataSource.InvalidResponseCodeException) iOException).f80130f) == 410 || i4 == 404)) {
            return Loader.f80148d;
        }
        long jM71178a = chunk.m71178a();
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f77439a, chunk.f77440b, chunk.m71181d(), chunk.m71180c(), j3, j4, jM71178a);
        LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo = new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(chunk.f77441c, this.f77950c, chunk.f77442d, chunk.f77443e, chunk.f77444f, Util.m74032h1(chunk.f77445g), Util.m74032h1(chunk.f77446h)), iOException, i3);
        LoadErrorHandlingPolicy.FallbackSelection fallbackSelectionMo73343d = this.f77957k.mo73343d(TrackSelectionUtil.m72844c(this.f77952f.m71532l()), loadErrorInfo);
        boolean zM71533n = (fallbackSelectionMo73343d == null || fallbackSelectionMo73343d.f80142a != 2) ? false : this.f77952f.m71533n(chunk, fallbackSelectionMo73343d.f80143b);
        if (zM71533n) {
            if (zM71616y && jM71178a == 0) {
                ArrayList arrayList = this.f77962p;
                Assertions.m73588g(((HlsMediaChunk) arrayList.remove(arrayList.size() - 1)) == chunk);
                if (this.f77962p.isEmpty()) {
                    this.f77941S = this.f77940R;
                } else {
                    ((HlsMediaChunk) Iterables.m80393i(this.f77962p)).m71556m();
                }
            }
            loadErrorActionM73362g = Loader.f80150f;
        } else {
            long jMo73342c = this.f77957k.mo73342c(loadErrorInfo);
            loadErrorActionM73362g = jMo73342c != C16907C.TIME_UNSET ? Loader.m73362g(false, jMo73342c) : Loader.f80151g;
        }
        Loader.LoadErrorAction loadErrorAction = loadErrorActionM73362g;
        boolean zM73373c = loadErrorAction.m73373c();
        this.f77959m.m70836v(loadEventInfo, chunk.f77441c, this.f77950c, chunk.f77442d, chunk.f77443e, chunk.f77444f, chunk.f77445g, chunk.f77446h, iOException, !zM73373c);
        if (!zM73373c) {
            this.f77969w = null;
            this.f77957k.mo73340a(chunk.f77439a);
        }
        if (zM71533n) {
            if (this.f77928F) {
                this.f77951d.mo67543e(this);
            } else {
                continueLoading(this.f77940R);
            }
        }
        return loadErrorAction;
    }

    /* JADX INFO: renamed from: L */
    public void m71625L() {
        this.f77972z.clear();
    }

    /* JADX INFO: renamed from: M */
    public boolean m71626M(Uri uri, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, boolean z2) {
        LoadErrorHandlingPolicy.FallbackSelection fallbackSelectionMo73343d;
        if (!this.f77952f.m71535p(uri)) {
            return true;
        }
        long j3 = (z2 || (fallbackSelectionMo73343d = this.f77957k.mo73343d(TrackSelectionUtil.m72844c(this.f77952f.m71532l()), loadErrorInfo)) == null || fallbackSelectionMo73343d.f80142a != 2) ? -9223372036854775807L : fallbackSelectionMo73343d.f80143b;
        return this.f77952f.m71537r(uri, j3) && j3 != C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: N */
    public void m71627N() {
        if (this.f77962p.isEmpty()) {
            return;
        }
        HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) Iterables.m80393i(this.f77962p);
        int iM71528c = this.f77952f.m71528c(hlsMediaChunk);
        if (iM71528c == 1) {
            hlsMediaChunk.m71558t();
        } else if (iM71528c == 2 && !this.f77944V && this.f77958l.m73366i()) {
            this.f77958l.m73363e();
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m71628Q(TrackGroup[] trackGroupArr, int i3, int... iArr) {
        this.f77933K = m71606o(trackGroupArr);
        this.f77934L = new HashSet();
        for (int i4 : iArr) {
            this.f77934L.add(this.f77933K.m71037b(i4));
        }
        this.f77936N = i3;
        Handler handler = this.f77966t;
        final Callback callback = this.f77951d;
        Objects.requireNonNull(callback);
        handler.post(new Runnable() { // from class: com.google.android.exoplayer2.source.hls.a
            @Override // java.lang.Runnable
            public final void run() {
                callback.onPrepared();
            }
        });
        m71597Y();
    }

    /* JADX INFO: renamed from: R */
    public int m71629R(int i3, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i4) {
        if (m71617z()) {
            return -3;
        }
        int i5 = 0;
        if (!this.f77962p.isEmpty()) {
            int i6 = 0;
            while (i6 < this.f77962p.size() - 1 && m71610s((HlsMediaChunk) this.f77962p.get(i6))) {
                i6++;
            }
            Util.m73982M0(this.f77962p, 0, i6);
            HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) this.f77962p.get(0);
            Format format = hlsMediaChunk.f77442d;
            if (!format.equals(this.f77931I)) {
                this.f77959m.m70828h(this.f77950c, format, hlsMediaChunk.f77443e, hlsMediaChunk.f77444f, hlsMediaChunk.f77445g);
            }
            this.f77931I = format;
        }
        if (!this.f77962p.isEmpty() && !((HlsMediaChunk) this.f77962p.get(0)).m71557o()) {
            return -3;
        }
        int iM70976S = this.f77970x[i3].m70976S(formatHolder, decoderInputBuffer, i4, this.f77944V);
        if (iM70976S == -5) {
            Format formatM67575k = (Format) Assertions.m73586e(formatHolder.f73643b);
            if (i3 == this.f77926D) {
                int iM81710d = Ints.m81710d(this.f77970x[i3].m70974Q());
                while (i5 < this.f77962p.size() && ((HlsMediaChunk) this.f77962p.get(i5)).f77846k != iM81710d) {
                    i5++;
                }
                formatM67575k = formatM67575k.m67575k(i5 < this.f77962p.size() ? ((HlsMediaChunk) this.f77962p.get(i5)).f77442d : (Format) Assertions.m73586e(this.f77930H));
            }
            formatHolder.f73643b = formatM67575k;
        }
        return iM70976S;
    }

    /* JADX INFO: renamed from: S */
    public void m71630S() {
        if (this.f77928F) {
            for (HlsSampleQueue hlsSampleQueue : this.f77970x) {
                hlsSampleQueue.m70975R();
            }
        }
        this.f77958l.m73369l(this);
        this.f77966t.removeCallbacksAndMessages(null);
        this.f77932J = true;
        this.f77967u.clear();
    }

    /* JADX INFO: renamed from: V */
    public boolean m71631V(long j3, boolean z2) {
        this.f77940R = j3;
        if (m71617z()) {
            this.f77941S = j3;
            return true;
        }
        if (this.f77927E && !z2 && m71596U(j3)) {
            return false;
        }
        this.f77941S = j3;
        this.f77944V = false;
        this.f77962p.clear();
        if (this.f77958l.m73366i()) {
            if (this.f77927E) {
                for (HlsSampleQueue hlsSampleQueue : this.f77970x) {
                    hlsSampleQueue.m70990r();
                }
            }
            this.f77958l.m73363e();
        } else {
            this.f77958l.m73364f();
            m71595T();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0121  */
    /* JADX INFO: renamed from: W */
    public boolean m71632W(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3, boolean z2) {
        boolean z3;
        m71601h();
        int i3 = this.f77929G;
        int i4 = 0;
        for (int i5 = 0; i5 < exoTrackSelectionArr.length; i5++) {
            HlsSampleStream hlsSampleStream = (HlsSampleStream) sampleStreamArr[i5];
            if (hlsSampleStream != null && (exoTrackSelectionArr[i5] == null || !zArr[i5])) {
                this.f77929G--;
                hlsSampleStream.m71591d();
                sampleStreamArr[i5] = null;
            }
        }
        boolean z4 = z2 || (!this.f77943U ? j3 == this.f77940R : i3 != 0);
        ExoTrackSelection exoTrackSelectionM71532l = this.f77952f.m71532l();
        boolean z5 = z4;
        ExoTrackSelection exoTrackSelection = exoTrackSelectionM71532l;
        for (int i6 = 0; i6 < exoTrackSelectionArr.length; i6++) {
            ExoTrackSelection exoTrackSelection2 = exoTrackSelectionArr[i6];
            if (exoTrackSelection2 != null) {
                int iM71038c = this.f77933K.m71038c(exoTrackSelection2.getTrackGroup());
                if (iM71038c == this.f77936N) {
                    this.f77952f.m71540v(exoTrackSelection2);
                    exoTrackSelection = exoTrackSelection2;
                }
                if (sampleStreamArr[i6] == null) {
                    this.f77929G++;
                    HlsSampleStream hlsSampleStream2 = new HlsSampleStream(this, iM71038c);
                    sampleStreamArr[i6] = hlsSampleStream2;
                    zArr2[i6] = true;
                    if (this.f77935M != null) {
                        hlsSampleStream2.m71590b();
                        if (!z5) {
                            HlsSampleQueue hlsSampleQueue = this.f77970x[this.f77935M[iM71038c]];
                            z5 = (hlsSampleQueue.m70981Z(j3, true) || hlsSampleQueue.m70966C() == 0) ? false : true;
                        }
                    }
                }
            }
        }
        if (this.f77929G == 0) {
            this.f77952f.m71538s();
            this.f77931I = null;
            this.f77942T = true;
            this.f77962p.clear();
            if (this.f77958l.m73366i()) {
                if (this.f77927E) {
                    HlsSampleQueue[] hlsSampleQueueArr = this.f77970x;
                    int length = hlsSampleQueueArr.length;
                    while (i4 < length) {
                        hlsSampleQueueArr[i4].m70990r();
                        i4++;
                    }
                }
                this.f77958l.m73363e();
            } else {
                m71595T();
            }
        } else {
            if (this.f77962p.isEmpty() || Util.m74015c(exoTrackSelection, exoTrackSelectionM71532l)) {
                z3 = z2;
            } else {
                if (!this.f77943U) {
                    long j4 = j3 < 0 ? -j3 : 0L;
                    HlsMediaChunk hlsMediaChunkM71612u = m71612u();
                    exoTrackSelection.mo70470h(j3, j4, C16907C.TIME_UNSET, this.f77963q, this.f77952f.m71526a(hlsMediaChunkM71612u, j3));
                    if (exoTrackSelection.getSelectedIndexInTrackGroup() == this.f77952f.m71531k().m71033d(hlsMediaChunkM71612u.f77442d)) {
                        z3 = z2;
                    }
                }
                this.f77942T = true;
                z3 = true;
                z5 = true;
            }
            if (z5) {
                m71631V(j3, z3);
                while (i4 < sampleStreamArr.length) {
                    if (sampleStreamArr[i4] != null) {
                        zArr2[i4] = true;
                    }
                    i4++;
                }
            }
        }
        m71599d0(sampleStreamArr);
        this.f77943U = true;
        return z5;
    }

    /* JADX INFO: renamed from: X */
    public void m71633X(DrmInitData drmInitData) {
        if (Util.m74015c(this.f77947Y, drmInitData)) {
            return;
        }
        this.f77947Y = drmInitData;
        int i3 = 0;
        while (true) {
            HlsSampleQueue[] hlsSampleQueueArr = this.f77970x;
            if (i3 >= hlsSampleQueueArr.length) {
                return;
            }
            if (this.f77939Q[i3]) {
                hlsSampleQueueArr[i3].m71645i0(drmInitData);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m71634Z(boolean z2) {
        this.f77952f.m71539u(z2);
    }

    @Override // com.google.android.exoplayer2.source.SampleQueue.UpstreamFormatChangedListener
    /* JADX INFO: renamed from: a */
    public void mo70905a(Format format) {
        this.f77966t.post(this.f77964r);
    }

    /* JADX INFO: renamed from: a0 */
    public void m71635a0(long j3) {
        if (this.f77946X != j3) {
            this.f77946X = j3;
            for (HlsSampleQueue hlsSampleQueue : this.f77970x) {
                hlsSampleQueue.m70982a0(j3);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public long m71636b(long j3, SeekParameters seekParameters) {
        return this.f77952f.m71527b(j3, seekParameters);
    }

    /* JADX INFO: renamed from: b0 */
    public int m71637b0(int i3, long j3) {
        if (m71617z()) {
            return 0;
        }
        HlsSampleQueue hlsSampleQueue = this.f77970x[i3];
        int iM70967E = hlsSampleQueue.m70967E(j3, this.f77944V);
        HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) Iterables.m80394j(this.f77962p, null);
        if (hlsMediaChunk != null && !hlsMediaChunk.m71557o()) {
            iM70967E = Math.min(iM70967E, hlsMediaChunk.m71554k(i3) - hlsSampleQueue.m70966C());
        }
        hlsSampleQueue.m70985e0(iM70967E);
        return iM70967E;
    }

    /* JADX INFO: renamed from: c0 */
    public void m71638c0(int i3) {
        m71601h();
        Assertions.m73586e(this.f77935M);
        int i4 = this.f77935M[i3];
        Assertions.m73588g(this.f77938P[i4]);
        this.f77938P[i4] = false;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j3) {
        List listEmptyList;
        long jMax;
        if (this.f77944V || this.f77958l.m73366i() || this.f77958l.m73365h()) {
            return false;
        }
        if (m71617z()) {
            listEmptyList = Collections.emptyList();
            jMax = this.f77941S;
            for (HlsSampleQueue hlsSampleQueue : this.f77970x) {
                hlsSampleQueue.m70983b0(this.f77941S);
            }
        } else {
            listEmptyList = this.f77963q;
            HlsMediaChunk hlsMediaChunkM71612u = m71612u();
            jMax = hlsMediaChunkM71612u.mo71219f() ? hlsMediaChunkM71612u.f77446h : Math.max(this.f77940R, hlsMediaChunkM71612u.f77445g);
        }
        List list = listEmptyList;
        long j4 = jMax;
        this.f77961o.m71543a();
        this.f77952f.m71529f(j3, j4, list, this.f77928F || !list.isEmpty(), this.f77961o);
        HlsChunkSource.HlsChunkHolder hlsChunkHolder = this.f77961o;
        boolean z2 = hlsChunkHolder.f77819b;
        Chunk chunk = hlsChunkHolder.f77818a;
        Uri uri = hlsChunkHolder.f77820c;
        if (z2) {
            this.f77941S = C16907C.TIME_UNSET;
            this.f77944V = true;
            return true;
        }
        if (chunk == null) {
            if (uri != null) {
                this.f77951d.mo71575c(uri);
            }
            return false;
        }
        if (m71616y(chunk)) {
            m71615x((HlsMediaChunk) chunk);
        }
        this.f77969w = chunk;
        this.f77959m.m70840z(new LoadEventInfo(chunk.f77439a, chunk.f77440b, this.f77958l.m73370m(chunk, this, this.f77957k.mo73341b(chunk.f77441c))), chunk.f77441c, this.f77950c, chunk.f77442d, chunk.f77443e, chunk.f77444f, chunk.f77445g, chunk.f77446h);
        return true;
    }

    public void discardBuffer(long j3, boolean z2) {
        if (!this.f77927E || m71617z()) {
            return;
        }
        int length = this.f77970x.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f77970x[i3].m70989q(j3, z2, this.f77938P[i3]);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* JADX INFO: renamed from: e */
    public void mo69328e(SeekMap seekMap) {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public void endTracks() {
        this.f77945W = true;
        this.f77966t.post(this.f77965s);
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        if (this.f77944V) {
            return Long.MIN_VALUE;
        }
        if (m71617z()) {
            return this.f77941S;
        }
        long jMax = this.f77940R;
        HlsMediaChunk hlsMediaChunkM71612u = m71612u();
        if (!hlsMediaChunkM71612u.mo71219f()) {
            if (this.f77962p.size() > 1) {
                ArrayList arrayList = this.f77962p;
                hlsMediaChunkM71612u = (HlsMediaChunk) arrayList.get(arrayList.size() - 2);
            } else {
                hlsMediaChunkM71612u = null;
            }
        }
        if (hlsMediaChunkM71612u != null) {
            jMax = Math.max(jMax, hlsMediaChunkM71612u.f77446h);
        }
        if (this.f77927E) {
            for (HlsSampleQueue hlsSampleQueue : this.f77970x) {
                jMax = Math.max(jMax, hlsSampleQueue.m70996z());
            }
        }
        return jMax;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        if (m71617z()) {
            return this.f77941S;
        }
        if (this.f77944V) {
            return Long.MIN_VALUE;
        }
        return m71612u().f77446h;
    }

    public TrackGroupArray getTrackGroups() {
        m71601h();
        return this.f77933K;
    }

    /* JADX INFO: renamed from: i */
    public int m71639i(int i3) {
        m71601h();
        Assertions.m73586e(this.f77935M);
        int i4 = this.f77935M[i3];
        if (i4 == -1) {
            return this.f77934L.contains(this.f77933K.m71037b(i3)) ? -3 : -2;
        }
        boolean[] zArr = this.f77938P;
        if (zArr[i4]) {
            return -2;
        }
        zArr[i4] = true;
        return i4;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f77958l.m73366i();
    }

    /* JADX INFO: renamed from: l */
    public void m71640l() {
        if (this.f77928F) {
            return;
        }
        continueLoading(this.f77940R);
    }

    public void maybeThrowPrepareError() throws ParserException {
        m71620E();
        if (this.f77944V && !this.f77928F) {
            throw ParserException.m67974a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.ReleaseCallback
    public void onLoaderReleased() {
        for (HlsSampleQueue hlsSampleQueue : this.f77970x) {
            hlsSampleQueue.m70977T();
        }
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
        if (this.f77958l.m73365h() || m71617z()) {
            return;
        }
        if (this.f77958l.m73366i()) {
            Assertions.m73586e(this.f77969w);
            if (this.f77952f.m71541w(j3, this.f77969w, this.f77963q)) {
                this.f77958l.m73363e();
                return;
            }
            return;
        }
        int size = this.f77963q.size();
        while (size > 0 && this.f77952f.m71528c((HlsMediaChunk) this.f77963q.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.f77963q.size()) {
            m71608q(size);
        }
        int iM71530i = this.f77952f.m71530i(j3, this.f77963q);
        if (iM71530i < this.f77962p.size()) {
            m71608q(iM71530i);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public TrackOutput track(int i3, int i4) {
        TrackOutput trackOutputM71605n;
        if (!f77922a0.contains(Integer.valueOf(i4))) {
            int i5 = 0;
            while (true) {
                TrackOutput[] trackOutputArr = this.f77970x;
                if (i5 >= trackOutputArr.length) {
                    trackOutputM71605n = null;
                    break;
                }
                if (this.f77971y[i5] == i3) {
                    trackOutputM71605n = trackOutputArr[i5];
                    break;
                }
                i5++;
            }
        } else {
            trackOutputM71605n = m71613v(i3, i4);
        }
        if (trackOutputM71605n == null) {
            if (this.f77945W) {
                return m71604m(i3, i4);
            }
            trackOutputM71605n = m71605n(i3, i4);
        }
        if (i4 != 5) {
            return trackOutputM71605n;
        }
        if (this.f77924B == null) {
            this.f77924B = new EmsgUnwrappingTrackOutput(trackOutputM71605n, this.f77960n);
        }
        return this.f77924B;
    }
}

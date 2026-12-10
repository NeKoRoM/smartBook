package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.chunk.ChunkSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class ChunkSampleStream<T extends ChunkSource> implements SampleStream, SequenceableLoader, Loader.Callback<Chunk>, Loader.ReleaseCallback {

    /* JADX INFO: renamed from: b */
    public final int f77450b;

    /* JADX INFO: renamed from: c */
    private final int[] f77451c;

    /* JADX INFO: renamed from: d */
    private final Format[] f77452d;

    /* JADX INFO: renamed from: f */
    private final boolean[] f77453f;

    /* JADX INFO: renamed from: g */
    private final ChunkSource f77454g;

    /* JADX INFO: renamed from: h */
    private final SequenceableLoader.Callback f77455h;

    /* JADX INFO: renamed from: i */
    private final MediaSourceEventListener.EventDispatcher f77456i;

    /* JADX INFO: renamed from: j */
    private final LoadErrorHandlingPolicy f77457j;

    /* JADX INFO: renamed from: k */
    private final Loader f77458k;

    /* JADX INFO: renamed from: l */
    private final ChunkHolder f77459l;

    /* JADX INFO: renamed from: m */
    private final ArrayList f77460m;

    /* JADX INFO: renamed from: n */
    private final List f77461n;

    /* JADX INFO: renamed from: o */
    private final SampleQueue f77462o;

    /* JADX INFO: renamed from: p */
    private final SampleQueue[] f77463p;

    /* JADX INFO: renamed from: q */
    private final BaseMediaChunkOutput f77464q;

    /* JADX INFO: renamed from: r */
    private Chunk f77465r;

    /* JADX INFO: renamed from: s */
    private Format f77466s;

    /* JADX INFO: renamed from: t */
    private ReleaseCallback f77467t;

    /* JADX INFO: renamed from: u */
    private long f77468u;

    /* JADX INFO: renamed from: v */
    private long f77469v;

    /* JADX INFO: renamed from: w */
    private int f77470w;

    /* JADX INFO: renamed from: x */
    private BaseMediaChunk f77471x;

    /* JADX INFO: renamed from: y */
    boolean f77472y;

    /* JADX INFO: loaded from: classes14.dex */
    public final class EmbeddedSampleStream implements SampleStream {

        /* JADX INFO: renamed from: b */
        public final ChunkSampleStream f77473b;

        /* JADX INFO: renamed from: c */
        private final SampleQueue f77474c;

        /* JADX INFO: renamed from: d */
        private final int f77475d;

        /* JADX INFO: renamed from: f */
        private boolean f77476f;

        public EmbeddedSampleStream(ChunkSampleStream chunkSampleStream, SampleQueue sampleQueue, int i3) {
            this.f77473b = chunkSampleStream;
            this.f77474c = sampleQueue;
            this.f77475d = i3;
        }

        /* JADX INFO: renamed from: b */
        private void m71210b() {
            if (this.f77476f) {
                return;
            }
            ChunkSampleStream.this.f77456i.m70828h(ChunkSampleStream.this.f77451c[this.f77475d], ChunkSampleStream.this.f77452d[this.f77475d], 0, null, ChunkSampleStream.this.f77469v);
            this.f77476f = true;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* JADX INFO: renamed from: a */
        public int mo70681a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
            if (ChunkSampleStream.this.m71204r()) {
                return -3;
            }
            if (ChunkSampleStream.this.f77471x != null && ChunkSampleStream.this.f77471x.m71162g(this.f77475d + 1) <= this.f77474c.m70966C()) {
                return -3;
            }
            m71210b();
            return this.f77474c.m70976S(formatHolder, decoderInputBuffer, i3, ChunkSampleStream.this.f77472y);
        }

        /* JADX INFO: renamed from: c */
        public void m71211c() {
            Assertions.m73588g(ChunkSampleStream.this.f77453f[this.f77475d]);
            ChunkSampleStream.this.f77453f[this.f77475d] = false;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public boolean isReady() {
            return !ChunkSampleStream.this.m71204r() && this.f77474c.m70972K(ChunkSampleStream.this.f77472y);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() {
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long j3) {
            if (ChunkSampleStream.this.m71204r()) {
                return 0;
            }
            int iM70967E = this.f77474c.m70967E(j3, ChunkSampleStream.this.f77472y);
            if (ChunkSampleStream.this.f77471x != null) {
                iM70967E = Math.min(iM70967E, ChunkSampleStream.this.f77471x.m71162g(this.f77475d + 1) - this.f77474c.m70966C());
            }
            this.f77474c.m70985e0(iM70967E);
            if (iM70967E > 0) {
                m71210b();
            }
            return iM70967E;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface ReleaseCallback<T extends ChunkSource> {
        /* JADX INFO: renamed from: a */
        void mo71212a(ChunkSampleStream chunkSampleStream);
    }

    public ChunkSampleStream(int i3, int[] iArr, Format[] formatArr, ChunkSource chunkSource, SequenceableLoader.Callback callback, Allocator allocator, long j3, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2) {
        this.f77450b = i3;
        int i4 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f77451c = iArr;
        this.f77452d = formatArr == null ? new Format[0] : formatArr;
        this.f77454g = chunkSource;
        this.f77455h = callback;
        this.f77456i = eventDispatcher2;
        this.f77457j = loadErrorHandlingPolicy;
        this.f77458k = new Loader("ChunkSampleStream");
        this.f77459l = new ChunkHolder();
        ArrayList arrayList = new ArrayList();
        this.f77460m = arrayList;
        this.f77461n = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f77463p = new SampleQueue[length];
        this.f77453f = new boolean[length];
        int i5 = length + 1;
        int[] iArr2 = new int[i5];
        SampleQueue[] sampleQueueArr = new SampleQueue[i5];
        SampleQueue sampleQueueM70958k = SampleQueue.m70958k(allocator, drmSessionManager, eventDispatcher);
        this.f77462o = sampleQueueM70958k;
        iArr2[0] = i3;
        sampleQueueArr[0] = sampleQueueM70958k;
        while (i4 < length) {
            SampleQueue sampleQueueM70959l = SampleQueue.m70959l(allocator);
            this.f77463p[i4] = sampleQueueM70959l;
            int i6 = i4 + 1;
            sampleQueueArr[i6] = sampleQueueM70959l;
            iArr2[i6] = this.f77451c[i4];
            i4 = i6;
        }
        this.f77464q = new BaseMediaChunkOutput(iArr2, sampleQueueArr);
        this.f77468u = j3;
        this.f77469v = j3;
    }

    /* JADX INFO: renamed from: A */
    private void m71184A() {
        this.f77462o.m70978V();
        for (SampleQueue sampleQueue : this.f77463p) {
            sampleQueue.m70978V();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m71191k(int i3) {
        int iMin = Math.min(m71199x(i3, 0), this.f77470w);
        if (iMin > 0) {
            Util.m73982M0(this.f77460m, 0, iMin);
            this.f77470w -= iMin;
        }
    }

    /* JADX INFO: renamed from: l */
    private void m71192l(int i3) {
        Assertions.m73588g(!this.f77458k.m73366i());
        int size = this.f77460m.size();
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (!m71195p(i3)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 == -1) {
            return;
        }
        long j3 = m71194o().f77446h;
        BaseMediaChunk baseMediaChunkM71193m = m71193m(i3);
        if (this.f77460m.isEmpty()) {
            this.f77468u = this.f77469v;
        }
        this.f77472y = false;
        this.f77456i.m70824C(this.f77450b, baseMediaChunkM71193m.f77445g, j3);
    }

    /* JADX INFO: renamed from: m */
    private BaseMediaChunk m71193m(int i3) {
        BaseMediaChunk baseMediaChunk = (BaseMediaChunk) this.f77460m.get(i3);
        ArrayList arrayList = this.f77460m;
        Util.m73982M0(arrayList, i3, arrayList.size());
        this.f77470w = Math.max(this.f77470w, this.f77460m.size());
        int i4 = 0;
        this.f77462o.m70992u(baseMediaChunk.m71162g(0));
        while (true) {
            SampleQueue[] sampleQueueArr = this.f77463p;
            if (i4 >= sampleQueueArr.length) {
                return baseMediaChunk;
            }
            SampleQueue sampleQueue = sampleQueueArr[i4];
            i4++;
            sampleQueue.m70992u(baseMediaChunk.m71162g(i4));
        }
    }

    /* JADX INFO: renamed from: o */
    private BaseMediaChunk m71194o() {
        ArrayList arrayList = this.f77460m;
        return (BaseMediaChunk) arrayList.get(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: p */
    private boolean m71195p(int i3) {
        int iM70966C;
        BaseMediaChunk baseMediaChunk = (BaseMediaChunk) this.f77460m.get(i3);
        if (this.f77462o.m70966C() > baseMediaChunk.m71162g(0)) {
            return true;
        }
        int i4 = 0;
        do {
            SampleQueue[] sampleQueueArr = this.f77463p;
            if (i4 >= sampleQueueArr.length) {
                return false;
            }
            iM70966C = sampleQueueArr[i4].m70966C();
            i4++;
        } while (iM70966C <= baseMediaChunk.m71162g(i4));
        return true;
    }

    /* JADX INFO: renamed from: q */
    private boolean m71196q(Chunk chunk) {
        return chunk instanceof BaseMediaChunk;
    }

    /* JADX INFO: renamed from: s */
    private void m71197s() {
        int iM71199x = m71199x(this.f77462o.m70966C(), this.f77470w - 1);
        while (true) {
            int i3 = this.f77470w;
            if (i3 > iM71199x) {
                return;
            }
            this.f77470w = i3 + 1;
            m71198t(i3);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m71198t(int i3) {
        BaseMediaChunk baseMediaChunk = (BaseMediaChunk) this.f77460m.get(i3);
        Format format = baseMediaChunk.f77442d;
        if (!format.equals(this.f77466s)) {
            this.f77456i.m70828h(this.f77450b, format, baseMediaChunk.f77443e, baseMediaChunk.f77444f, baseMediaChunk.f77445g);
        }
        this.f77466s = format;
    }

    /* JADX INFO: renamed from: x */
    private int m71199x(int i3, int i4) {
        do {
            i4++;
            if (i4 >= this.f77460m.size()) {
                return this.f77460m.size() - 1;
            }
        } while (((BaseMediaChunk) this.f77460m.get(i4)).m71162g(0) <= i3);
        return i4 - 1;
    }

    /* JADX INFO: renamed from: B */
    public void m71200B(long j3) {
        BaseMediaChunk baseMediaChunk;
        boolean zM70981Z;
        this.f77469v = j3;
        if (m71204r()) {
            this.f77468u = j3;
            return;
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 < this.f77460m.size()) {
                baseMediaChunk = (BaseMediaChunk) this.f77460m.get(i4);
                long j4 = baseMediaChunk.f77445g;
                if (j4 == j3 && baseMediaChunk.f77412k == C16907C.TIME_UNSET) {
                    break;
                } else if (j4 <= j3) {
                    i4++;
                }
            }
            baseMediaChunk = null;
            break;
        }
        if (baseMediaChunk != null) {
            zM70981Z = this.f77462o.m70980Y(baseMediaChunk.m71162g(0));
        } else {
            zM70981Z = this.f77462o.m70981Z(j3, j3 < getNextLoadPositionUs());
        }
        if (zM70981Z) {
            this.f77470w = m71199x(this.f77462o.m70966C(), 0);
            SampleQueue[] sampleQueueArr = this.f77463p;
            int length = sampleQueueArr.length;
            while (i3 < length) {
                sampleQueueArr[i3].m70981Z(j3, true);
                i3++;
            }
            return;
        }
        this.f77468u = j3;
        this.f77472y = false;
        this.f77460m.clear();
        this.f77470w = 0;
        if (!this.f77458k.m73366i()) {
            this.f77458k.m73364f();
            m71184A();
            return;
        }
        this.f77462o.m70990r();
        SampleQueue[] sampleQueueArr2 = this.f77463p;
        int length2 = sampleQueueArr2.length;
        while (i3 < length2) {
            sampleQueueArr2[i3].m70990r();
            i3++;
        }
        this.f77458k.m73363e();
    }

    /* JADX INFO: renamed from: C */
    public EmbeddedSampleStream m71201C(long j3, int i3) {
        for (int i4 = 0; i4 < this.f77463p.length; i4++) {
            if (this.f77451c[i4] == i3) {
                Assertions.m73588g(!this.f77453f[i4]);
                this.f77453f[i4] = true;
                this.f77463p[i4].m70981Z(j3, true);
                return new EmbeddedSampleStream(this, this.f77463p[i4], i4);
            }
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* JADX INFO: renamed from: a */
    public int mo70681a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
        if (m71204r()) {
            return -3;
        }
        BaseMediaChunk baseMediaChunk = this.f77471x;
        if (baseMediaChunk != null && baseMediaChunk.m71162g(0) <= this.f77462o.m70966C()) {
            return -3;
        }
        m71197s();
        return this.f77462o.m70976S(formatHolder, decoderInputBuffer, i3, this.f77472y);
    }

    /* JADX INFO: renamed from: b */
    public long m71202b(long j3, SeekParameters seekParameters) {
        return this.f77454g.mo71213b(j3, seekParameters);
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j3) {
        List listEmptyList;
        long j4;
        if (this.f77472y || this.f77458k.m73366i() || this.f77458k.m73365h()) {
            return false;
        }
        boolean zM71204r = m71204r();
        if (zM71204r) {
            listEmptyList = Collections.emptyList();
            j4 = this.f77468u;
        } else {
            listEmptyList = this.f77461n;
            j4 = m71194o().f77446h;
        }
        this.f77454g.mo71217h(j3, j4, listEmptyList, this.f77459l);
        ChunkHolder chunkHolder = this.f77459l;
        boolean z2 = chunkHolder.f77449b;
        Chunk chunk = chunkHolder.f77448a;
        chunkHolder.m71183a();
        if (z2) {
            this.f77468u = C16907C.TIME_UNSET;
            this.f77472y = true;
            return true;
        }
        if (chunk == null) {
            return false;
        }
        this.f77465r = chunk;
        if (m71196q(chunk)) {
            BaseMediaChunk baseMediaChunk = (BaseMediaChunk) chunk;
            if (zM71204r) {
                long j5 = baseMediaChunk.f77445g;
                long j6 = this.f77468u;
                if (j5 != j6) {
                    this.f77462o.m70983b0(j6);
                    for (SampleQueue sampleQueue : this.f77463p) {
                        sampleQueue.m70983b0(this.f77468u);
                    }
                }
                this.f77468u = C16907C.TIME_UNSET;
            }
            baseMediaChunk.m71164i(this.f77464q);
            this.f77460m.add(baseMediaChunk);
        } else if (chunk instanceof InitializationChunk) {
            ((InitializationChunk) chunk).m71224e(this.f77464q);
        }
        this.f77456i.m70840z(new LoadEventInfo(chunk.f77439a, chunk.f77440b, this.f77458k.m73370m(chunk, this, this.f77457j.mo73341b(chunk.f77441c))), chunk.f77441c, this.f77450b, chunk.f77442d, chunk.f77443e, chunk.f77444f, chunk.f77445g, chunk.f77446h);
        return true;
    }

    public void discardBuffer(long j3, boolean z2) {
        if (m71204r()) {
            return;
        }
        int iM70994x = this.f77462o.m70994x();
        this.f77462o.m70989q(j3, z2, true);
        int iM70994x2 = this.f77462o.m70994x();
        if (iM70994x2 > iM70994x) {
            long jM70995y = this.f77462o.m70995y();
            int i3 = 0;
            while (true) {
                SampleQueue[] sampleQueueArr = this.f77463p;
                if (i3 >= sampleQueueArr.length) {
                    break;
                }
                sampleQueueArr[i3].m70989q(jM70995y, z2, this.f77453f[i3]);
                i3++;
            }
        }
        m71191k(iM70994x2);
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        if (this.f77472y) {
            return Long.MIN_VALUE;
        }
        if (m71204r()) {
            return this.f77468u;
        }
        long jMax = this.f77469v;
        BaseMediaChunk baseMediaChunkM71194o = m71194o();
        if (!baseMediaChunkM71194o.mo71219f()) {
            if (this.f77460m.size() > 1) {
                ArrayList arrayList = this.f77460m;
                baseMediaChunkM71194o = (BaseMediaChunk) arrayList.get(arrayList.size() - 2);
            } else {
                baseMediaChunkM71194o = null;
            }
        }
        if (baseMediaChunkM71194o != null) {
            jMax = Math.max(jMax, baseMediaChunkM71194o.f77446h);
        }
        return Math.max(jMax, this.f77462o.m70996z());
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        if (m71204r()) {
            return this.f77468u;
        }
        if (this.f77472y) {
            return Long.MIN_VALUE;
        }
        return m71194o().f77446h;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f77458k.m73366i();
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public boolean isReady() {
        return !m71204r() && this.f77462o.m70972K(this.f77472y);
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public void maybeThrowError() throws IOException {
        this.f77458k.maybeThrowError();
        this.f77462o.m70973N();
        if (this.f77458k.m73366i()) {
            return;
        }
        this.f77454g.maybeThrowError();
    }

    /* JADX INFO: renamed from: n */
    public ChunkSource m71203n() {
        return this.f77454g;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.ReleaseCallback
    public void onLoaderReleased() {
        this.f77462o.m70977T();
        for (SampleQueue sampleQueue : this.f77463p) {
            sampleQueue.m70977T();
        }
        this.f77454g.release();
        ReleaseCallback releaseCallback = this.f77467t;
        if (releaseCallback != null) {
            releaseCallback.mo71212a(this);
        }
    }

    /* JADX INFO: renamed from: r */
    boolean m71204r() {
        return this.f77468u != C16907C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
        if (this.f77458k.m73365h() || m71204r()) {
            return;
        }
        if (!this.f77458k.m73366i()) {
            int preferredQueueSize = this.f77454g.getPreferredQueueSize(j3, this.f77461n);
            if (preferredQueueSize < this.f77460m.size()) {
                m71192l(preferredQueueSize);
                return;
            }
            return;
        }
        Chunk chunk = (Chunk) Assertions.m73586e(this.f77465r);
        if (!(m71196q(chunk) && m71195p(this.f77460m.size() - 1)) && this.f77454g.mo71214c(j3, chunk, this.f77461n)) {
            this.f77458k.m73363e();
            if (m71196q(chunk)) {
                this.f77471x = (BaseMediaChunk) chunk;
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int skipData(long j3) {
        if (m71204r()) {
            return 0;
        }
        int iM70967E = this.f77462o.m70967E(j3, this.f77472y);
        BaseMediaChunk baseMediaChunk = this.f77471x;
        if (baseMediaChunk != null) {
            iM70967E = Math.min(iM70967E, baseMediaChunk.m71162g(0) - this.f77462o.m70966C());
        }
        this.f77462o.m70985e0(iM70967E);
        m71197s();
        return iM70967E;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo70894F(Chunk chunk, long j3, long j4, boolean z2) {
        this.f77465r = null;
        this.f77471x = null;
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f77439a, chunk.f77440b, chunk.m71181d(), chunk.m71180c(), j3, j4, chunk.m71178a());
        this.f77457j.mo73340a(chunk.f77439a);
        this.f77456i.m70831q(loadEventInfo, chunk.f77441c, this.f77450b, chunk.f77442d, chunk.f77443e, chunk.f77444f, chunk.f77445g, chunk.f77446h);
        if (z2) {
            return;
        }
        if (m71204r()) {
            m71184A();
        } else if (m71196q(chunk)) {
            m71193m(this.f77460m.size() - 1);
            if (this.f77460m.isEmpty()) {
                this.f77468u = this.f77469v;
            }
        }
        this.f77455h.mo67543e(this);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo70895I(Chunk chunk, long j3, long j4) {
        this.f77465r = null;
        this.f77454g.mo71216f(chunk);
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f77439a, chunk.f77440b, chunk.m71181d(), chunk.m71180c(), j3, j4, chunk.m71178a());
        this.f77457j.mo73340a(chunk.f77439a);
        this.f77456i.m70834t(loadEventInfo, chunk.f77441c, this.f77450b, chunk.f77442d, chunk.f77443e, chunk.f77444f, chunk.f77445g, chunk.f77446h);
        this.f77455h.mo67543e(this);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction mo70901P(Chunk chunk, long j3, long j4, IOException iOException, int i3) {
        Loader.LoadErrorAction loadErrorActionM73362g;
        long jM71178a = chunk.m71178a();
        boolean zM71196q = m71196q(chunk);
        int size = this.f77460m.size() - 1;
        boolean z2 = (jM71178a != 0 && zM71196q && m71195p(size)) ? false : true;
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f77439a, chunk.f77440b, chunk.m71181d(), chunk.m71180c(), j3, j4, jM71178a);
        LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo = new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(chunk.f77441c, this.f77450b, chunk.f77442d, chunk.f77443e, chunk.f77444f, Util.m74032h1(chunk.f77445g), Util.m74032h1(chunk.f77446h)), iOException, i3);
        if (!this.f77454g.mo71215d(chunk, z2, loadErrorInfo, this.f77457j)) {
            loadErrorActionM73362g = null;
        } else if (z2) {
            loadErrorActionM73362g = Loader.f80150f;
            if (zM71196q) {
                Assertions.m73588g(m71193m(size) == chunk);
                if (this.f77460m.isEmpty()) {
                    this.f77468u = this.f77469v;
                }
            }
        } else {
            Log.m73742i("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            loadErrorActionM73362g = null;
        }
        if (loadErrorActionM73362g == null) {
            long jMo73342c = this.f77457j.mo73342c(loadErrorInfo);
            loadErrorActionM73362g = jMo73342c != C16907C.TIME_UNSET ? Loader.m73362g(false, jMo73342c) : Loader.f80151g;
        }
        boolean zM73373c = loadErrorActionM73362g.m73373c();
        this.f77456i.m70836v(loadEventInfo, chunk.f77441c, this.f77450b, chunk.f77442d, chunk.f77443e, chunk.f77444f, chunk.f77445g, chunk.f77446h, iOException, !zM73373c);
        if (!zM73373c) {
            this.f77465r = null;
            this.f77457j.mo73340a(chunk.f77439a);
            this.f77455h.mo67543e(this);
        }
        return loadErrorActionM73362g;
    }

    /* JADX INFO: renamed from: y */
    public void m71208y() {
        m71209z(null);
    }

    /* JADX INFO: renamed from: z */
    public void m71209z(ReleaseCallback releaseCallback) {
        this.f77467t = releaseCallback;
        this.f77462o.m70975R();
        for (SampleQueue sampleQueue : this.f77463p) {
            sampleQueue.m70975R();
        }
        this.f77458k.m73369l(this);
    }
}

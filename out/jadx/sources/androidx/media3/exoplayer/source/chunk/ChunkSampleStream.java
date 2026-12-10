package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.source.chunk.ChunkSource;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public class ChunkSampleStream<T extends ChunkSource> implements SampleStream, SequenceableLoader, Loader.Callback<Chunk>, Loader.ReleaseCallback {

    /* JADX INFO: renamed from: b */
    public final int f43013b;

    /* JADX INFO: renamed from: c */
    private final int[] f43014c;

    /* JADX INFO: renamed from: d */
    private final Format[] f43015d;

    /* JADX INFO: renamed from: f */
    private final ChunkSource f43016f;

    /* JADX INFO: renamed from: g */
    private final SequenceableLoader.Callback f43017g;

    /* JADX INFO: renamed from: h */
    private final MediaSourceEventListener.EventDispatcher f43018h;

    /* JADX INFO: renamed from: i */
    private final LoadErrorHandlingPolicy f43019i;

    /* JADX INFO: renamed from: j */
    private final Loader f43020j;

    /* JADX INFO: renamed from: k */
    private final ChunkHolder f43021k;

    /* JADX INFO: renamed from: l */
    private final ArrayList f43022l;

    /* JADX INFO: renamed from: m */
    private final List f43023m;

    /* JADX INFO: renamed from: n */
    private final SampleQueue f43024n;

    /* JADX INFO: renamed from: o */
    private final SampleQueue[] f43025o;

    /* JADX INFO: renamed from: p */
    private final BaseMediaChunkOutput f43026p;

    /* JADX INFO: renamed from: q */
    private Chunk f43027q;

    /* JADX INFO: renamed from: r */
    private Format f43028r;

    /* JADX INFO: renamed from: s */
    private ReleaseCallback f43029s;

    /* JADX INFO: renamed from: t */
    private long f43030t;

    /* JADX INFO: renamed from: u */
    private long f43031u;

    /* JADX INFO: renamed from: v */
    private int f43032v;

    /* JADX INFO: renamed from: w */
    private BaseMediaChunk f43033w;

    /* JADX INFO: renamed from: x */
    boolean f43034x;

    public final class EmbeddedSampleStream implements SampleStream {

        /* JADX INFO: renamed from: b */
        private final SampleQueue f43035b;

        /* JADX INFO: renamed from: c */
        private final int f43036c;

        /* JADX INFO: renamed from: d */
        private boolean f43037d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ ChunkSampleStream f43038f;

        /* JADX INFO: renamed from: b */
        private void m36348b() {
            if (this.f43037d) {
                return;
            }
            this.f43038f.f43018h.m36027h(this.f43038f.f43014c[this.f43036c], this.f43038f.f43015d[this.f43036c], 0, null, this.f43038f.f43031u);
            this.f43037d = true;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: a */
        public int mo35160a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
            if (this.f43038f.m36344s()) {
                return -3;
            }
            if (this.f43038f.f43033w != null && this.f43038f.f43033w.m36313g(this.f43036c + 1) <= this.f43035b.m36184z()) {
                return -3;
            }
            m36348b();
            return this.f43035b.m36166P(formatHolder, decoderInputBuffer, i3, this.f43038f.f43034x);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public boolean isReady() {
            return !this.f43038f.m36344s() && this.f43035b.m36162H(this.f43038f.f43034x);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public void maybeThrowError() {
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public int skipData(long j3) {
            if (this.f43038f.m36344s()) {
                return 0;
            }
            int iM36157B = this.f43035b.m36157B(j3, this.f43038f.f43034x);
            if (this.f43038f.f43033w != null) {
                iM36157B = Math.min(iM36157B, this.f43038f.f43033w.m36313g(this.f43036c + 1) - this.f43035b.m36184z());
            }
            this.f43035b.m36175b0(iM36157B);
            if (iM36157B > 0) {
                m36348b();
            }
            return iM36157B;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface ReleaseCallback<T extends ChunkSource> {
        /* JADX INFO: renamed from: a */
        void m36349a(ChunkSampleStream chunkSampleStream);
    }

    /* JADX INFO: renamed from: l */
    private void m36335l(int i3) {
        Assertions.m32646g(!this.f43020j.m36783i());
        int size = this.f43022l.size();
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (!m36338q(i3)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 == -1) {
            return;
        }
        long j3 = m36337p().f43009h;
        BaseMediaChunk baseMediaChunkM36336n = m36336n(i3);
        if (this.f43022l.isEmpty()) {
            this.f43030t = this.f43031u;
        }
        this.f43034x = false;
        this.f43018h.m36023C(this.f43013b, baseMediaChunkM36336n.f43008g, j3);
    }

    /* JADX INFO: renamed from: n */
    private BaseMediaChunk m36336n(int i3) {
        BaseMediaChunk baseMediaChunk = (BaseMediaChunk) this.f43022l.get(i3);
        ArrayList arrayList = this.f43022l;
        Util.m32956Q0(arrayList, i3, arrayList.size());
        this.f43032v = Math.max(this.f43032v, this.f43022l.size());
        int i4 = 0;
        this.f43024n.m36180r(baseMediaChunk.m36313g(0));
        while (true) {
            SampleQueue[] sampleQueueArr = this.f43025o;
            if (i4 >= sampleQueueArr.length) {
                return baseMediaChunk;
            }
            SampleQueue sampleQueue = sampleQueueArr[i4];
            i4++;
            sampleQueue.m36180r(baseMediaChunk.m36313g(i4));
        }
    }

    /* JADX INFO: renamed from: p */
    private BaseMediaChunk m36337p() {
        ArrayList arrayList = this.f43022l;
        return (BaseMediaChunk) arrayList.get(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: q */
    private boolean m36338q(int i3) {
        int iM36184z;
        BaseMediaChunk baseMediaChunk = (BaseMediaChunk) this.f43022l.get(i3);
        if (this.f43024n.m36184z() > baseMediaChunk.m36313g(0)) {
            return true;
        }
        int i4 = 0;
        do {
            SampleQueue[] sampleQueueArr = this.f43025o;
            if (i4 >= sampleQueueArr.length) {
                return false;
            }
            iM36184z = sampleQueueArr[i4].m36184z();
            i4++;
        } while (iM36184z <= baseMediaChunk.m36313g(i4));
        return true;
    }

    /* JADX INFO: renamed from: r */
    private boolean m36339r(Chunk chunk) {
        return chunk instanceof BaseMediaChunk;
    }

    /* JADX INFO: renamed from: t */
    private void m36340t() {
        int iM36342y = m36342y(this.f43024n.m36184z(), this.f43032v - 1);
        while (true) {
            int i3 = this.f43032v;
            if (i3 > iM36342y) {
                return;
            }
            this.f43032v = i3 + 1;
            m36341u(i3);
        }
    }

    /* JADX INFO: renamed from: u */
    private void m36341u(int i3) {
        BaseMediaChunk baseMediaChunk = (BaseMediaChunk) this.f43022l.get(i3);
        Format format = baseMediaChunk.f43005d;
        if (!format.equals(this.f43028r)) {
            this.f43018h.m36027h(this.f43013b, format, baseMediaChunk.f43006e, baseMediaChunk.f43007f, baseMediaChunk.f43008g);
        }
        this.f43028r = format;
    }

    /* JADX INFO: renamed from: y */
    private int m36342y(int i3, int i4) {
        do {
            i4++;
            if (i4 >= this.f43022l.size()) {
                return this.f43022l.size() - 1;
            }
        } while (((BaseMediaChunk) this.f43022l.get(i4)).m36313g(0) <= i3);
        return i4 - 1;
    }

    /* JADX INFO: renamed from: z */
    private void m36343z() {
        this.f43024n.m36168S();
        for (SampleQueue sampleQueue : this.f43025o) {
            sampleQueue.m36168S();
        }
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    /* JADX INFO: renamed from: a */
    public int mo35160a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
        if (m36344s()) {
            return -3;
        }
        BaseMediaChunk baseMediaChunk = this.f43033w;
        if (baseMediaChunk != null && baseMediaChunk.m36313g(0) <= this.f43024n.m36184z()) {
            return -3;
        }
        m36340t();
        return this.f43024n.m36166P(formatHolder, decoderInputBuffer, i3, this.f43034x);
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: b */
    public boolean mo35129b(LoadingInfo loadingInfo) {
        List listEmptyList;
        long j3;
        if (this.f43034x || this.f43020j.m36783i() || this.f43020j.m36782h()) {
            return false;
        }
        boolean zM36344s = m36344s();
        if (zM36344s) {
            listEmptyList = Collections.emptyList();
            j3 = this.f43030t;
        } else {
            listEmptyList = this.f43023m;
            j3 = m36337p().f43009h;
        }
        this.f43016f.m36352c(loadingInfo, j3, listEmptyList, this.f43021k);
        ChunkHolder chunkHolder = this.f43021k;
        boolean z2 = chunkHolder.f43012b;
        Chunk chunk = chunkHolder.f43011a;
        chunkHolder.m36329a();
        if (z2) {
            this.f43030t = C16907C.TIME_UNSET;
            this.f43034x = true;
            return true;
        }
        if (chunk == null) {
            return false;
        }
        this.f43027q = chunk;
        if (m36339r(chunk)) {
            BaseMediaChunk baseMediaChunk = (BaseMediaChunk) chunk;
            if (zM36344s) {
                long j4 = baseMediaChunk.f43008g;
                long j5 = this.f43030t;
                if (j4 != j5) {
                    this.f43024n.m36173Y(j5);
                    for (SampleQueue sampleQueue : this.f43025o) {
                        sampleQueue.m36173Y(this.f43030t);
                    }
                }
                this.f43030t = C16907C.TIME_UNSET;
            }
            baseMediaChunk.m36315i(this.f43026p);
            this.f43022l.add(baseMediaChunk);
        } else if (chunk instanceof InitializationChunk) {
            ((InitializationChunk) chunk).m36357e(this.f43026p);
        }
        this.f43018h.m36039z(new LoadEventInfo(chunk.f43002a, chunk.f43003b, this.f43020j.m36788n(chunk, this, this.f43019i.mo36770b(chunk.f43004c))), chunk.f43004c, this.f43013b, chunk.f43005d, chunk.f43006e, chunk.f43007f, chunk.f43008g, chunk.f43009h);
        return true;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public long getBufferedPositionUs() {
        if (this.f43034x) {
            return Long.MIN_VALUE;
        }
        if (m36344s()) {
            return this.f43030t;
        }
        long jMax = this.f43031u;
        BaseMediaChunk baseMediaChunkM36337p = m36337p();
        if (!baseMediaChunkM36337p.mo35110f()) {
            if (this.f43022l.size() > 1) {
                ArrayList arrayList = this.f43022l;
                baseMediaChunkM36337p = (BaseMediaChunk) arrayList.get(arrayList.size() - 2);
            } else {
                baseMediaChunkM36337p = null;
            }
        }
        if (baseMediaChunkM36337p != null) {
            jMax = Math.max(jMax, baseMediaChunkM36337p.f43009h);
        }
        return Math.max(jMax, this.f43024n.m36182w());
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        if (m36344s()) {
            return this.f43030t;
        }
        if (this.f43034x) {
            return Long.MIN_VALUE;
        }
        return m36337p().f43009h;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public boolean isLoading() {
        return this.f43020j.m36783i();
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public boolean isReady() {
        return !m36344s() && this.f43024n.m36162H(this.f43034x);
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public void maybeThrowError() throws IOException {
        this.f43020j.m36784j();
        this.f43024n.m36163K();
        if (this.f43020j.m36783i()) {
            return;
        }
        this.f43016f.maybeThrowError();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.ReleaseCallback
    public void onLoaderReleased() {
        this.f43024n.m36167Q();
        for (SampleQueue sampleQueue : this.f43025o) {
            sampleQueue.m36167Q();
        }
        this.f43016f.release();
        ReleaseCallback releaseCallback = this.f43029s;
        if (releaseCallback != null) {
            releaseCallback.m36349a(this);
        }
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
        if (this.f43020j.m36782h() || m36344s()) {
            return;
        }
        if (!this.f43020j.m36783i()) {
            int preferredQueueSize = this.f43016f.getPreferredQueueSize(j3, this.f43023m);
            if (preferredQueueSize < this.f43022l.size()) {
                m36335l(preferredQueueSize);
                return;
            }
            return;
        }
        Chunk chunk = (Chunk) Assertions.m32644e(this.f43027q);
        if (!(m36339r(chunk) && m36338q(this.f43022l.size() - 1)) && this.f43016f.m36353d(j3, chunk, this.f43023m)) {
            this.f43020j.m36780e();
            if (m36339r(chunk)) {
                this.f43033w = (BaseMediaChunk) chunk;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    boolean m36344s() {
        return this.f43030t != C16907C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public int skipData(long j3) {
        if (m36344s()) {
            return 0;
        }
        int iM36157B = this.f43024n.m36157B(j3, this.f43034x);
        BaseMediaChunk baseMediaChunk = this.f43033w;
        if (baseMediaChunk != null) {
            iM36157B = Math.min(iM36157B, baseMediaChunk.m36313g(0) - this.f43024n.m36184z());
        }
        this.f43024n.m36175b0(iM36157B);
        m36340t();
        return iM36157B;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo35214m(Chunk chunk, long j3, long j4, boolean z2) {
        this.f43027q = null;
        this.f43033w = null;
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f43002a, chunk.f43003b, chunk.m36328d(), chunk.m36327c(), j3, j4, chunk.m36325a());
        this.f43019i.mo36769a(chunk.f43002a);
        this.f43018h.m36030q(loadEventInfo, chunk.f43004c, this.f43013b, chunk.f43005d, chunk.f43006e, chunk.f43007f, chunk.f43008g, chunk.f43009h);
        if (z2) {
            return;
        }
        if (m36344s()) {
            m36343z();
        } else if (m36339r(chunk)) {
            m36336n(this.f43022l.size() - 1);
            if (this.f43022l.isEmpty()) {
                this.f43030t = this.f43031u;
            }
        }
        this.f43017g.mo33809h(this);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo35215o(Chunk chunk, long j3, long j4) {
        this.f43027q = null;
        this.f43016f.m36351b(chunk);
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f43002a, chunk.f43003b, chunk.m36328d(), chunk.m36327c(), j3, j4, chunk.m36325a());
        this.f43019i.mo36769a(chunk.f43002a);
        this.f43018h.m36033t(loadEventInfo, chunk.f43004c, this.f43013b, chunk.f43005d, chunk.f43006e, chunk.f43007f, chunk.f43008g, chunk.f43009h);
        this.f43017g.mo33809h(this);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction mo35212j(Chunk chunk, long j3, long j4, IOException iOException, int i3) {
        Loader.LoadErrorAction loadErrorActionM36779g;
        long jM36325a = chunk.m36325a();
        boolean zM36339r = m36339r(chunk);
        int size = this.f43022l.size() - 1;
        boolean z2 = (jM36325a != 0 && zM36339r && m36338q(size)) ? false : true;
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f43002a, chunk.f43003b, chunk.m36328d(), chunk.m36327c(), j3, j4, jM36325a);
        LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo = new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(chunk.f43004c, this.f43013b, chunk.f43005d, chunk.f43006e, chunk.f43007f, Util.m33016n1(chunk.f43008g), Util.m33016n1(chunk.f43009h)), iOException, i3);
        if (!this.f43016f.m36350a(chunk, z2, loadErrorInfo, this.f43019i)) {
            loadErrorActionM36779g = null;
        } else if (z2) {
            loadErrorActionM36779g = Loader.f43485f;
            if (zM36339r) {
                Assertions.m32646g(m36336n(size) == chunk);
                if (this.f43022l.isEmpty()) {
                    this.f43030t = this.f43031u;
                }
            }
        } else {
            Log.m32767i("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            loadErrorActionM36779g = null;
        }
        if (loadErrorActionM36779g == null) {
            long jMo36772d = this.f43019i.mo36772d(loadErrorInfo);
            loadErrorActionM36779g = jMo36772d != C16907C.TIME_UNSET ? Loader.m36779g(false, jMo36772d) : Loader.f43486g;
        }
        boolean zM36791c = loadErrorActionM36779g.m36791c();
        this.f43018h.m36035v(loadEventInfo, chunk.f43004c, this.f43013b, chunk.f43005d, chunk.f43006e, chunk.f43007f, chunk.f43008g, chunk.f43009h, iOException, !zM36791c);
        if (!zM36791c) {
            this.f43027q = null;
            this.f43019i.mo36769a(chunk.f43002a);
            this.f43017g.mo33809h(this);
        }
        return loadErrorActionM36779g;
    }
}

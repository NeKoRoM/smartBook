package androidx.media3.extractor.text.cea;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderOutputBuffer;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleDecoder;
import androidx.media3.extractor.text.SubtitleInputBuffer;
import androidx.media3.extractor.text.SubtitleOutputBuffer;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes5.dex */
abstract class CeaDecoder implements SubtitleDecoder {

    /* JADX INFO: renamed from: a */
    private final ArrayDeque f44958a = new ArrayDeque();

    /* JADX INFO: renamed from: b */
    private final ArrayDeque f44959b;

    /* JADX INFO: renamed from: c */
    private final PriorityQueue f44960c;

    /* JADX INFO: renamed from: d */
    private CeaInputBuffer f44961d;

    /* JADX INFO: renamed from: e */
    private long f44962e;

    /* JADX INFO: renamed from: f */
    private long f44963f;

    /* JADX INFO: loaded from: classes11.dex */
    private static final class CeaInputBuffer extends SubtitleInputBuffer implements Comparable<CeaInputBuffer> {

        /* JADX INFO: renamed from: m */
        private long f44964m;

        private CeaInputBuffer() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public int compareTo(CeaInputBuffer ceaInputBuffer) {
            if (m33355h() != ceaInputBuffer.m33355h()) {
                return m33355h() ? 1 : -1;
            }
            long j3 = this.f40327h - ceaInputBuffer.f40327h;
            if (j3 == 0) {
                j3 = this.f44964m - ceaInputBuffer.f44964m;
                if (j3 == 0) {
                    return 0;
                }
            }
            return j3 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes3.dex */
    static final class CeaOutputBuffer extends SubtitleOutputBuffer {

        /* JADX INFO: renamed from: i */
        private DecoderOutputBuffer.Owner f44965i;

        public CeaOutputBuffer(DecoderOutputBuffer.Owner owner) {
            this.f44965i = owner;
        }

        @Override // androidx.media3.decoder.DecoderOutputBuffer
        /* JADX INFO: renamed from: m */
        public final void mo33372m() {
            this.f44965i.mo33373a(this);
        }
    }

    public CeaDecoder() {
        for (int i3 = 0; i3 < 10; i3++) {
            this.f44958a.add(new CeaInputBuffer());
        }
        this.f44959b = new ArrayDeque();
        for (int i4 = 0; i4 < 2; i4++) {
            this.f44959b.add(new CeaOutputBuffer(new DecoderOutputBuffer.Owner() { // from class: androidx.media3.extractor.text.cea.b
                @Override // androidx.media3.decoder.DecoderOutputBuffer.Owner
                /* JADX INFO: renamed from: a */
                public final void mo33373a(DecoderOutputBuffer decoderOutputBuffer) {
                    this.f44967a.m38019l((CeaDecoder.CeaOutputBuffer) decoderOutputBuffer);
                }
            }));
        }
        this.f44960c = new PriorityQueue();
    }

    /* JADX INFO: renamed from: k */
    private void m38016k(CeaInputBuffer ceaInputBuffer) {
        ceaInputBuffer.mo33350b();
        this.f44958a.add(ceaInputBuffer);
    }

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: a */
    public final void mo33365a(long j3) {
    }

    /* JADX INFO: renamed from: c */
    protected abstract Subtitle mo37956c();

    /* JADX INFO: renamed from: d */
    protected abstract void mo37957d(SubtitleInputBuffer subtitleInputBuffer);

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public SubtitleInputBuffer dequeueInputBuffer() {
        Assertions.m32646g(this.f44961d == null);
        if (this.f44958a.isEmpty()) {
            return null;
        }
        CeaInputBuffer ceaInputBuffer = (CeaInputBuffer) this.f44958a.pollFirst();
        this.f44961d = ceaInputBuffer;
        return ceaInputBuffer;
    }

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public SubtitleOutputBuffer dequeueOutputBuffer() {
        if (this.f44959b.isEmpty()) {
            return null;
        }
        while (!this.f44960c.isEmpty() && ((CeaInputBuffer) Util.m32999i((CeaInputBuffer) this.f44960c.peek())).f40327h <= this.f44962e) {
            CeaInputBuffer ceaInputBuffer = (CeaInputBuffer) Util.m32999i((CeaInputBuffer) this.f44960c.poll());
            if (ceaInputBuffer.m33355h()) {
                SubtitleOutputBuffer subtitleOutputBuffer = (SubtitleOutputBuffer) Util.m32999i((SubtitleOutputBuffer) this.f44959b.pollFirst());
                subtitleOutputBuffer.m33349a(4);
                m38016k(ceaInputBuffer);
                return subtitleOutputBuffer;
            }
            mo37957d(ceaInputBuffer);
            if (mo37960i()) {
                Subtitle subtitleMo37956c = mo37956c();
                SubtitleOutputBuffer subtitleOutputBuffer2 = (SubtitleOutputBuffer) Util.m32999i((SubtitleOutputBuffer) this.f44959b.pollFirst());
                subtitleOutputBuffer2.m37915n(ceaInputBuffer.f40327h, subtitleMo37956c, Long.MAX_VALUE);
                m38016k(ceaInputBuffer);
                return subtitleOutputBuffer2;
            }
            m38016k(ceaInputBuffer);
        }
        return null;
    }

    @Override // androidx.media3.decoder.Decoder
    public void flush() {
        this.f44963f = 0L;
        this.f44962e = 0L;
        while (!this.f44960c.isEmpty()) {
            m38016k((CeaInputBuffer) Util.m32999i((CeaInputBuffer) this.f44960c.poll()));
        }
        CeaInputBuffer ceaInputBuffer = this.f44961d;
        if (ceaInputBuffer != null) {
            m38016k(ceaInputBuffer);
            this.f44961d = null;
        }
    }

    /* JADX INFO: renamed from: g */
    protected final SubtitleOutputBuffer m38017g() {
        return (SubtitleOutputBuffer) this.f44959b.pollFirst();
    }

    /* JADX INFO: renamed from: h */
    protected final long m38018h() {
        return this.f44962e;
    }

    /* JADX INFO: renamed from: i */
    protected abstract boolean mo37960i();

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void queueInputBuffer(SubtitleInputBuffer subtitleInputBuffer) {
        Assertions.m32640a(subtitleInputBuffer == this.f44961d);
        CeaInputBuffer ceaInputBuffer = (CeaInputBuffer) subtitleInputBuffer;
        if (ceaInputBuffer.m33354g()) {
            m38016k(ceaInputBuffer);
        } else {
            long j3 = this.f44963f;
            this.f44963f = 1 + j3;
            ceaInputBuffer.f44964m = j3;
            this.f44960c.add(ceaInputBuffer);
        }
        this.f44961d = null;
    }

    /* JADX INFO: renamed from: l */
    protected void m38019l(SubtitleOutputBuffer subtitleOutputBuffer) {
        subtitleOutputBuffer.mo33350b();
        this.f44959b.add(subtitleOutputBuffer);
    }

    @Override // androidx.media3.decoder.Decoder
    public void release() {
    }

    @Override // androidx.media3.extractor.text.SubtitleDecoder
    public void setPositionUs(long j3) {
        this.f44962e = j3;
    }
}

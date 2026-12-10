package com.google.android.exoplayer2.text.cea;

import com.google.android.exoplayer2.decoder.DecoderOutputBuffer;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoder;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
abstract class CeaDecoder implements SubtitleDecoder {

    /* JADX INFO: renamed from: a */
    private final ArrayDeque f78937a = new ArrayDeque();

    /* JADX INFO: renamed from: b */
    private final ArrayDeque f78938b;

    /* JADX INFO: renamed from: c */
    private final PriorityQueue f78939c;

    /* JADX INFO: renamed from: d */
    private CeaInputBuffer f78940d;

    /* JADX INFO: renamed from: e */
    private long f78941e;

    /* JADX INFO: renamed from: f */
    private long f78942f;

    /* JADX INFO: loaded from: classes9.dex */
    private static final class CeaInputBuffer extends SubtitleInputBuffer implements Comparable<CeaInputBuffer> {

        /* JADX INFO: renamed from: m */
        private long f78943m;

        private CeaInputBuffer() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public int compareTo(CeaInputBuffer ceaInputBuffer) {
            if (m69048h() != ceaInputBuffer.m69048h()) {
                return m69048h() ? 1 : -1;
            }
            long j3 = this.f75034h - ceaInputBuffer.f75034h;
            if (j3 == 0) {
                j3 = this.f78943m - ceaInputBuffer.f78943m;
                if (j3 == 0) {
                    return 0;
                }
            }
            return j3 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes9.dex */
    static final class CeaOutputBuffer extends SubtitleOutputBuffer {

        /* JADX INFO: renamed from: h */
        private DecoderOutputBuffer.Owner f78944h;

        public CeaOutputBuffer(DecoderOutputBuffer.Owner owner) {
            this.f78944h = owner;
        }

        @Override // com.google.android.exoplayer2.decoder.DecoderOutputBuffer
        /* JADX INFO: renamed from: m */
        public final void mo69066m() {
            this.f78944h.mo69067a(this);
        }
    }

    public CeaDecoder() {
        for (int i3 = 0; i3 < 10; i3++) {
            this.f78937a.add(new CeaInputBuffer());
        }
        this.f78938b = new ArrayDeque();
        for (int i4 = 0; i4 < 2; i4++) {
            this.f78938b.add(new CeaOutputBuffer(new DecoderOutputBuffer.Owner() { // from class: com.google.android.exoplayer2.text.cea.b
                @Override // com.google.android.exoplayer2.decoder.DecoderOutputBuffer.Owner
                /* JADX INFO: renamed from: a */
                public final void mo69067a(DecoderOutputBuffer decoderOutputBuffer) {
                    this.f78946a.m72354j((CeaDecoder.CeaOutputBuffer) decoderOutputBuffer);
                }
            }));
        }
        this.f78939c = new PriorityQueue();
    }

    /* JADX INFO: renamed from: i */
    private void m72351i(CeaInputBuffer ceaInputBuffer) {
        ceaInputBuffer.mo69043b();
        this.f78937a.add(ceaInputBuffer);
    }

    /* JADX INFO: renamed from: a */
    protected abstract Subtitle mo72291a();

    /* JADX INFO: renamed from: b */
    protected abstract void mo72292b(SubtitleInputBuffer subtitleInputBuffer);

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SubtitleInputBuffer dequeueInputBuffer() {
        Assertions.m73588g(this.f78940d == null);
        if (this.f78937a.isEmpty()) {
            return null;
        }
        CeaInputBuffer ceaInputBuffer = (CeaInputBuffer) this.f78937a.pollFirst();
        this.f78940d = ceaInputBuffer;
        return ceaInputBuffer;
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public SubtitleOutputBuffer dequeueOutputBuffer() {
        if (this.f78938b.isEmpty()) {
            return null;
        }
        while (!this.f78939c.isEmpty() && ((CeaInputBuffer) Util.m74036j((CeaInputBuffer) this.f78939c.peek())).f75034h <= this.f78941e) {
            CeaInputBuffer ceaInputBuffer = (CeaInputBuffer) Util.m74036j((CeaInputBuffer) this.f78939c.poll());
            if (ceaInputBuffer.m69048h()) {
                SubtitleOutputBuffer subtitleOutputBuffer = (SubtitleOutputBuffer) Util.m74036j((SubtitleOutputBuffer) this.f78938b.pollFirst());
                subtitleOutputBuffer.m69042a(4);
                m72351i(ceaInputBuffer);
                return subtitleOutputBuffer;
            }
            mo72292b(ceaInputBuffer);
            if (mo72295g()) {
                Subtitle subtitleMo72291a = mo72291a();
                SubtitleOutputBuffer subtitleOutputBuffer2 = (SubtitleOutputBuffer) Util.m74036j((SubtitleOutputBuffer) this.f78938b.pollFirst());
                subtitleOutputBuffer2.m72250n(ceaInputBuffer.f75034h, subtitleMo72291a, Long.MAX_VALUE);
                m72351i(ceaInputBuffer);
                return subtitleOutputBuffer2;
            }
            m72351i(ceaInputBuffer);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    protected final SubtitleOutputBuffer m72352e() {
        return (SubtitleOutputBuffer) this.f78938b.pollFirst();
    }

    /* JADX INFO: renamed from: f */
    protected final long m72353f() {
        return this.f78941e;
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public void flush() {
        this.f78942f = 0L;
        this.f78941e = 0L;
        while (!this.f78939c.isEmpty()) {
            m72351i((CeaInputBuffer) Util.m74036j((CeaInputBuffer) this.f78939c.poll()));
        }
        CeaInputBuffer ceaInputBuffer = this.f78940d;
        if (ceaInputBuffer != null) {
            m72351i(ceaInputBuffer);
            this.f78940d = null;
        }
    }

    /* JADX INFO: renamed from: g */
    protected abstract boolean mo72295g();

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void queueInputBuffer(SubtitleInputBuffer subtitleInputBuffer) {
        Assertions.m73582a(subtitleInputBuffer == this.f78940d);
        CeaInputBuffer ceaInputBuffer = (CeaInputBuffer) subtitleInputBuffer;
        if (ceaInputBuffer.m69047g()) {
            m72351i(ceaInputBuffer);
        } else {
            long j3 = this.f78942f;
            this.f78942f = 1 + j3;
            ceaInputBuffer.f78943m = j3;
            this.f78939c.add(ceaInputBuffer);
        }
        this.f78940d = null;
    }

    /* JADX INFO: renamed from: j */
    protected void m72354j(SubtitleOutputBuffer subtitleOutputBuffer) {
        subtitleOutputBuffer.mo69043b();
        this.f78938b.add(subtitleOutputBuffer);
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public void release() {
    }

    @Override // com.google.android.exoplayer2.text.SubtitleDecoder
    public void setPositionUs(long j3) {
        this.f78941e = j3;
    }
}

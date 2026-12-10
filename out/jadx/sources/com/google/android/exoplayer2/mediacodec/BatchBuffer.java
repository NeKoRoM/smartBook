package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
final class BatchBuffer extends DecoderInputBuffer {

    /* JADX INFO: renamed from: l */
    private long f76413l;

    /* JADX INFO: renamed from: m */
    private int f76414m;

    /* JADX INFO: renamed from: n */
    private int f76415n;

    /* JADX INFO: renamed from: t */
    private boolean m70093t(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        if (!m70098x()) {
            return true;
        }
        if (this.f76414m >= this.f76415n || decoderInputBuffer.m69047g() != m69047g()) {
            return false;
        }
        ByteBuffer byteBuffer2 = decoderInputBuffer.f75032f;
        return byteBuffer2 == null || (byteBuffer = this.f75032f) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    @Override // com.google.android.exoplayer2.decoder.DecoderInputBuffer, com.google.android.exoplayer2.decoder.Buffer
    /* JADX INFO: renamed from: b */
    public void mo69043b() {
        super.mo69043b();
        this.f76414m = 0;
    }

    /* JADX INFO: renamed from: s */
    public boolean m70094s(DecoderInputBuffer decoderInputBuffer) {
        Assertions.m73582a(!decoderInputBuffer.m69064q());
        Assertions.m73582a(!decoderInputBuffer.m69046e());
        Assertions.m73582a(!decoderInputBuffer.m69048h());
        if (!m70093t(decoderInputBuffer)) {
            return false;
        }
        int i3 = this.f76414m;
        this.f76414m = i3 + 1;
        if (i3 == 0) {
            this.f75034h = decoderInputBuffer.f75034h;
            if (decoderInputBuffer.m69050j()) {
                m69052l(1);
            }
        }
        if (decoderInputBuffer.m69047g()) {
            m69052l(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f75032f;
        if (byteBuffer != null) {
            m69062n(byteBuffer.remaining());
            this.f75032f.put(byteBuffer);
        }
        this.f76413l = decoderInputBuffer.f75034h;
        return true;
    }

    /* JADX INFO: renamed from: u */
    public long m70095u() {
        return this.f75034h;
    }

    /* JADX INFO: renamed from: v */
    public long m70096v() {
        return this.f76413l;
    }

    /* JADX INFO: renamed from: w */
    public int m70097w() {
        return this.f76414m;
    }

    /* JADX INFO: renamed from: x */
    public boolean m70098x() {
        return this.f76414m > 0;
    }

    /* JADX INFO: renamed from: y */
    public void m70099y(int i3) {
        Assertions.m73582a(i3 > 0);
        this.f76415n = i3;
    }
}

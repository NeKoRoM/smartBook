package androidx.media3.exoplayer.mediacodec;

import androidx.media3.common.util.Assertions;
import androidx.media3.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class BatchBuffer extends DecoderInputBuffer {

    /* JADX INFO: renamed from: l */
    private long f42159l;

    /* JADX INFO: renamed from: m */
    private int f42160m;

    /* JADX INFO: renamed from: n */
    private int f42161n;

    public BatchBuffer() {
        super(2);
        this.f42161n = 32;
    }

    /* JADX INFO: renamed from: u */
    private boolean m35451u(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        if (!m35457y()) {
            return true;
        }
        if (this.f42160m >= this.f42161n) {
            return false;
        }
        ByteBuffer byteBuffer2 = decoderInputBuffer.f40325f;
        return byteBuffer2 == null || (byteBuffer = this.f40325f) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    /* JADX INFO: renamed from: A */
    public void m35452A(int i3) {
        Assertions.m32640a(i3 > 0);
        this.f42161n = i3;
    }

    @Override // androidx.media3.decoder.DecoderInputBuffer, androidx.media3.decoder.Buffer
    /* JADX INFO: renamed from: b */
    public void mo33350b() {
        super.mo33350b();
        this.f42160m = 0;
    }

    /* JADX INFO: renamed from: t */
    public boolean m35453t(DecoderInputBuffer decoderInputBuffer) {
        Assertions.m32640a(!decoderInputBuffer.m33370q());
        Assertions.m32640a(!decoderInputBuffer.m33353e());
        Assertions.m32640a(!decoderInputBuffer.m33355h());
        if (!m35451u(decoderInputBuffer)) {
            return false;
        }
        int i3 = this.f42160m;
        this.f42160m = i3 + 1;
        if (i3 == 0) {
            this.f40327h = decoderInputBuffer.f40327h;
            if (decoderInputBuffer.m33357j()) {
                m33359l(1);
            }
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f40325f;
        if (byteBuffer != null) {
            m33368n(byteBuffer.remaining());
            this.f40325f.put(byteBuffer);
        }
        this.f42159l = decoderInputBuffer.f40327h;
        return true;
    }

    /* JADX INFO: renamed from: v */
    public long m35454v() {
        return this.f40327h;
    }

    /* JADX INFO: renamed from: w */
    public long m35455w() {
        return this.f42159l;
    }

    /* JADX INFO: renamed from: x */
    public int m35456x() {
        return this.f42160m;
    }

    /* JADX INFO: renamed from: y */
    public boolean m35457y() {
        return this.f42160m > 0;
    }
}

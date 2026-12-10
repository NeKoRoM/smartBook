package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public final class SilenceSkippingAudioProcessor extends androidx.media3.common.audio.BaseAudioProcessor {

    /* JADX INFO: renamed from: i */
    private final long f41439i;

    /* JADX INFO: renamed from: j */
    private final long f41440j;

    /* JADX INFO: renamed from: k */
    private final short f41441k;

    /* JADX INFO: renamed from: l */
    private int f41442l;

    /* JADX INFO: renamed from: m */
    private boolean f41443m;

    /* JADX INFO: renamed from: n */
    private byte[] f41444n;

    /* JADX INFO: renamed from: o */
    private byte[] f41445o;

    /* JADX INFO: renamed from: p */
    private int f41446p;

    /* JADX INFO: renamed from: q */
    private int f41447q;

    /* JADX INFO: renamed from: r */
    private int f41448r;

    /* JADX INFO: renamed from: s */
    private boolean f41449s;

    /* JADX INFO: renamed from: t */
    private long f41450t;

    public SilenceSkippingAudioProcessor() {
        this(150000L, 20000L, (short) 1024);
    }

    public SilenceSkippingAudioProcessor(long j3, long j4, short s2) {
        Assertions.m32640a(j4 <= j3);
        this.f41439i = j3;
        this.f41440j = j4;
        this.f41441k = s2;
        byte[] bArr = Util.f39948f;
        this.f41444n = bArr;
        this.f41445o = bArr;
    }

    /* JADX INFO: renamed from: h */
    private int m34799h(long j3) {
        return (int) ((j3 * ((long) this.f39669b.f39664a)) / 1000000);
    }

    /* JADX INFO: renamed from: i */
    private int m34800i(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        do {
            iLimit -= 2;
            if (iLimit < byteBuffer.position()) {
                return byteBuffer.position();
            }
        } while (Math.abs((int) byteBuffer.getShort(iLimit)) <= this.f41441k);
        int i3 = this.f41442l;
        return ((iLimit / i3) * i3) + i3;
    }

    /* JADX INFO: renamed from: j */
    private int m34801j(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position(); iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.getShort(iPosition)) > this.f41441k) {
                int i3 = this.f41442l;
                return i3 * (iPosition / i3);
            }
        }
        return byteBuffer.limit();
    }

    /* JADX INFO: renamed from: l */
    private void m34802l(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        m32531g(iRemaining).put(byteBuffer).flip();
        if (iRemaining > 0) {
            this.f41449s = true;
        }
    }

    /* JADX INFO: renamed from: m */
    private void m34803m(byte[] bArr, int i3) {
        m32531g(i3).put(bArr, 0, i3).flip();
        if (i3 > 0) {
            this.f41449s = true;
        }
    }

    /* JADX INFO: renamed from: n */
    private void m34804n(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iM34801j = m34801j(byteBuffer);
        int iPosition = iM34801j - byteBuffer.position();
        byte[] bArr = this.f41444n;
        int length = bArr.length;
        int i3 = this.f41447q;
        int i4 = length - i3;
        if (iM34801j < iLimit && iPosition < i4) {
            m34803m(bArr, i3);
            this.f41447q = 0;
            this.f41446p = 0;
            return;
        }
        int iMin = Math.min(iPosition, i4);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f41444n, this.f41447q, iMin);
        int i5 = this.f41447q + iMin;
        this.f41447q = i5;
        byte[] bArr2 = this.f41444n;
        if (i5 == bArr2.length) {
            if (this.f41449s) {
                m34803m(bArr2, this.f41448r);
                this.f41450t += (long) ((this.f41447q - (this.f41448r * 2)) / this.f41442l);
            } else {
                this.f41450t += (long) ((i5 - this.f41448r) / this.f41442l);
            }
            m34807r(byteBuffer, this.f41444n, this.f41447q);
            this.f41447q = 0;
            this.f41446p = 2;
        }
        byteBuffer.limit(iLimit);
    }

    /* JADX INFO: renamed from: o */
    private void m34805o(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f41444n.length));
        int iM34800i = m34800i(byteBuffer);
        if (iM34800i == byteBuffer.position()) {
            this.f41446p = 1;
        } else {
            byteBuffer.limit(iM34800i);
            m34802l(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    /* JADX INFO: renamed from: p */
    private void m34806p(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iM34801j = m34801j(byteBuffer);
        byteBuffer.limit(iM34801j);
        this.f41450t += (long) (byteBuffer.remaining() / this.f41442l);
        m34807r(byteBuffer, this.f41445o, this.f41448r);
        if (iM34801j < iLimit) {
            m34803m(this.f41445o, this.f41448r);
            this.f41446p = 0;
            byteBuffer.limit(iLimit);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m34807r(ByteBuffer byteBuffer, byte[] bArr, int i3) {
        int iMin = Math.min(byteBuffer.remaining(), this.f41448r);
        int i4 = this.f41448r - iMin;
        System.arraycopy(bArr, i3 - i4, this.f41445o, 0, i4);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.f41445o, i4, iMin);
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: c */
    public AudioProcessor.AudioFormat mo32527c(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.f39666c == 2) {
            return this.f41443m ? audioFormat : AudioProcessor.AudioFormat.f39663e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: d */
    protected void mo32528d() {
        if (this.f41443m) {
            this.f41442l = this.f39669b.f39667d;
            int iM34799h = m34799h(this.f41439i) * this.f41442l;
            if (this.f41444n.length != iM34799h) {
                this.f41444n = new byte[iM34799h];
            }
            int iM34799h2 = m34799h(this.f41440j) * this.f41442l;
            this.f41448r = iM34799h2;
            if (this.f41445o.length != iM34799h2) {
                this.f41445o = new byte[iM34799h2];
            }
        }
        this.f41446p = 0;
        this.f41450t = 0L;
        this.f41447q = 0;
        this.f41449s = false;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: e */
    protected void mo32529e() {
        int i3 = this.f41447q;
        if (i3 > 0) {
            m34803m(this.f41444n, i3);
            this.f41447q = 0;
            this.f41446p = 0;
        }
        if (this.f41449s) {
            return;
        }
        this.f41450t += (long) (this.f41448r / this.f41442l);
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: f */
    protected void mo32530f() {
        this.f41443m = false;
        this.f41448r = 0;
        byte[] bArr = Util.f39948f;
        this.f41444n = bArr;
        this.f41445o = bArr;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public boolean isActive() {
        return this.f41443m;
    }

    /* JADX INFO: renamed from: k */
    public long m34808k() {
        return this.f41450t;
    }

    /* JADX INFO: renamed from: q */
    public void m34809q(boolean z2) {
        this.f41443m = z2;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !m32526b()) {
            int i3 = this.f41446p;
            if (i3 == 0) {
                m34805o(byteBuffer);
            } else if (i3 == 1) {
                m34804n(byteBuffer);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException();
                }
                m34806p(byteBuffer);
            }
        }
    }
}

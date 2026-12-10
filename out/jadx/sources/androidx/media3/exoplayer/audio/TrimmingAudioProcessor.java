package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes11.dex */
final class TrimmingAudioProcessor extends androidx.media3.common.audio.BaseAudioProcessor {

    /* JADX INFO: renamed from: i */
    private int f41462i;

    /* JADX INFO: renamed from: j */
    private int f41463j;

    /* JADX INFO: renamed from: k */
    private boolean f41464k;

    /* JADX INFO: renamed from: l */
    private int f41465l;

    /* JADX INFO: renamed from: m */
    private byte[] f41466m = Util.f39948f;

    /* JADX INFO: renamed from: n */
    private int f41467n;

    /* JADX INFO: renamed from: o */
    private long f41468o;

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: c */
    public AudioProcessor.AudioFormat mo32527c(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.f39666c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        this.f41464k = true;
        return (this.f41462i == 0 && this.f41463j == 0) ? AudioProcessor.AudioFormat.f39663e : audioFormat;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: d */
    protected void mo32528d() {
        if (this.f41464k) {
            this.f41464k = false;
            int i3 = this.f41463j;
            int i4 = this.f39669b.f39667d;
            this.f41466m = new byte[i3 * i4];
            this.f41465l = this.f41462i * i4;
        }
        this.f41467n = 0;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: e */
    protected void mo32529e() {
        if (this.f41464k) {
            int i3 = this.f41467n;
            if (i3 > 0) {
                this.f41468o += (long) (i3 / this.f39669b.f39667d);
            }
            this.f41467n = 0;
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: f */
    protected void mo32530f() {
        this.f41466m = Util.f39948f;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public ByteBuffer getOutput() {
        int i3;
        if (super.isEnded() && (i3 = this.f41467n) > 0) {
            m32531g(i3).put(this.f41466m, 0, this.f41467n).flip();
            this.f41467n = 0;
        }
        return super.getOutput();
    }

    /* JADX INFO: renamed from: h */
    public long m34819h() {
        return this.f41468o;
    }

    /* JADX INFO: renamed from: i */
    public void m34820i() {
        this.f41468o = 0L;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public boolean isEnded() {
        return super.isEnded() && this.f41467n == 0;
    }

    /* JADX INFO: renamed from: j */
    public void m34821j(int i3, int i4) {
        this.f41462i = i3;
        this.f41463j = i4;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        if (i3 == 0) {
            return;
        }
        int iMin = Math.min(i3, this.f41465l);
        this.f41468o += (long) (iMin / this.f39669b.f39667d);
        this.f41465l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f41465l > 0) {
            return;
        }
        int i4 = i3 - iMin;
        int length = (this.f41467n + i4) - this.f41466m.length;
        ByteBuffer byteBufferM32531g = m32531g(length);
        int iM33020p = Util.m33020p(length, 0, this.f41467n);
        byteBufferM32531g.put(this.f41466m, 0, iM33020p);
        int iM33020p2 = Util.m33020p(length - iM33020p, 0, i4);
        byteBuffer.limit(byteBuffer.position() + iM33020p2);
        byteBufferM32531g.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i5 = i4 - iM33020p2;
        int i6 = this.f41467n - iM33020p;
        this.f41467n = i6;
        byte[] bArr = this.f41466m;
        System.arraycopy(bArr, iM33020p, bArr, 0, i6);
        byteBuffer.get(this.f41466m, this.f41467n, i5);
        this.f41467n += i5;
        byteBufferM32531g.flip();
    }
}

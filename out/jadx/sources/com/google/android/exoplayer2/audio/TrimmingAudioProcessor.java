package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
final class TrimmingAudioProcessor extends BaseAudioProcessor {

    /* JADX INFO: renamed from: i */
    private int f74940i;

    /* JADX INFO: renamed from: j */
    private int f74941j;

    /* JADX INFO: renamed from: k */
    private boolean f74942k;

    /* JADX INFO: renamed from: l */
    private int f74943l;

    /* JADX INFO: renamed from: m */
    private byte[] f74944m;

    /* JADX INFO: renamed from: n */
    private int f74945n;

    /* JADX INFO: renamed from: o */
    private long f74946o;

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: c */
    public AudioProcessor.AudioFormat mo68795c(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.f74649c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        this.f74942k = true;
        return (this.f74940i == 0 && this.f74941j == 0) ? AudioProcessor.AudioFormat.f74646e : audioFormat;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: d */
    protected void mo68796d() {
        if (this.f74942k) {
            this.f74942k = false;
            int i3 = this.f74941j;
            int i4 = this.f74708b.f74650d;
            this.f74944m = new byte[i3 * i4];
            this.f74943l = this.f74940i * i4;
        }
        this.f74945n = 0;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: e */
    protected void mo68797e() {
        if (this.f74942k) {
            int i3 = this.f74945n;
            if (i3 > 0) {
                this.f74946o += (long) (i3 / this.f74708b.f74650d);
            }
            this.f74945n = 0;
        }
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: f */
    protected void mo68798f() {
        this.f74944m = Util.f80622f;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor, com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer getOutput() {
        int i3;
        if (super.isEnded() && (i3 = this.f74945n) > 0) {
            m68799g(i3).put(this.f74944m, 0, this.f74945n).flip();
            this.f74945n = 0;
        }
        return super.getOutput();
    }

    /* JADX INFO: renamed from: h */
    public long m69007h() {
        return this.f74946o;
    }

    /* JADX INFO: renamed from: i */
    public void m69008i() {
        this.f74946o = 0L;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor, com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isEnded() {
        return super.isEnded() && this.f74945n == 0;
    }

    /* JADX INFO: renamed from: j */
    public void m69009j(int i3, int i4) {
        this.f74940i = i3;
        this.f74941j = i4;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        if (i3 == 0) {
            return;
        }
        int iMin = Math.min(i3, this.f74943l);
        this.f74946o += (long) (iMin / this.f74708b.f74650d);
        this.f74943l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f74943l > 0) {
            return;
        }
        int i4 = i3 - iMin;
        int length = (this.f74945n + i4) - this.f74944m.length;
        ByteBuffer byteBufferM68799g = m68799g(length);
        int iM74050q = Util.m74050q(length, 0, this.f74945n);
        byteBufferM68799g.put(this.f74944m, 0, iM74050q);
        int iM74050q2 = Util.m74050q(length - iM74050q, 0, i4);
        byteBuffer.limit(byteBuffer.position() + iM74050q2);
        byteBufferM68799g.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i5 = i4 - iM74050q2;
        int i6 = this.f74945n - iM74050q;
        this.f74945n = i6;
        byte[] bArr = this.f74944m;
        System.arraycopy(bArr, iM74050q, bArr, 0, i6);
        byteBuffer.get(this.f74944m, this.f74945n, i5);
        this.f74945n += i5;
        byteBufferM68799g.flip();
    }
}

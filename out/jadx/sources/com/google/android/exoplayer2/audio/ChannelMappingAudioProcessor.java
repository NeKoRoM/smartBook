package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class ChannelMappingAudioProcessor extends BaseAudioProcessor {

    /* JADX INFO: renamed from: i */
    private int[] f74715i;

    /* JADX INFO: renamed from: j */
    private int[] f74716j;

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: c */
    public AudioProcessor.AudioFormat mo68795c(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        int[] iArr = this.f74715i;
        if (iArr == null) {
            return AudioProcessor.AudioFormat.f74646e;
        }
        if (audioFormat.f74649c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        boolean z2 = audioFormat.f74648b != iArr.length;
        int i3 = 0;
        while (i3 < iArr.length) {
            int i4 = iArr[i3];
            if (i4 >= audioFormat.f74648b) {
                throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
            }
            z2 |= i4 != i3;
            i3++;
        }
        return z2 ? new AudioProcessor.AudioFormat(audioFormat.f74647a, iArr.length, 2) : AudioProcessor.AudioFormat.f74646e;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: d */
    protected void mo68796d() {
        this.f74716j = this.f74715i;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: f */
    protected void mo68798f() {
        this.f74716j = null;
        this.f74715i = null;
    }

    /* JADX INFO: renamed from: h */
    public void m68800h(int[] iArr) {
        this.f74715i = iArr;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) Assertions.m73586e(this.f74716j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM68799g = m68799g(((iLimit - iPosition) / this.f74708b.f74650d) * this.f74709c.f74650d);
        while (iPosition < iLimit) {
            for (int i3 : iArr) {
                byteBufferM68799g.putShort(byteBuffer.getShort((i3 * 2) + iPosition));
            }
            iPosition += this.f74708b.f74650d;
        }
        byteBuffer.position(iLimit);
        byteBufferM68799g.flip();
    }
}

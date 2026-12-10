package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
final class ChannelMappingAudioProcessor extends androidx.media3.common.audio.BaseAudioProcessor {

    /* JADX INFO: renamed from: i */
    private int[] f41276i;

    /* JADX INFO: renamed from: j */
    private int[] f41277j;

    ChannelMappingAudioProcessor() {
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: c */
    public AudioProcessor.AudioFormat mo32527c(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        int[] iArr = this.f41276i;
        if (iArr == null) {
            return AudioProcessor.AudioFormat.f39663e;
        }
        if (audioFormat.f39666c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        boolean z2 = audioFormat.f39665b != iArr.length;
        int i3 = 0;
        while (i3 < iArr.length) {
            int i4 = iArr[i3];
            if (i4 >= audioFormat.f39665b) {
                throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
            }
            z2 |= i4 != i3;
            i3++;
        }
        return z2 ? new AudioProcessor.AudioFormat(audioFormat.f39664a, iArr.length, 2) : AudioProcessor.AudioFormat.f39663e;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: d */
    protected void mo32528d() {
        this.f41277j = this.f41276i;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: f */
    protected void mo32530f() {
        this.f41277j = null;
        this.f41276i = null;
    }

    /* JADX INFO: renamed from: h */
    public void m34649h(int[] iArr) {
        this.f41276i = iArr;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) Assertions.m32644e(this.f41277j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM32531g = m32531g(((iLimit - iPosition) / this.f39669b.f39667d) * this.f39670c.f39667d);
        while (iPosition < iLimit) {
            for (int i3 : iArr) {
                byteBufferM32531g.putShort(byteBuffer.getShort((i3 * 2) + iPosition));
            }
            iPosition += this.f39669b.f39667d;
        }
        byteBuffer.position(iLimit);
        byteBufferM32531g.flip();
    }
}

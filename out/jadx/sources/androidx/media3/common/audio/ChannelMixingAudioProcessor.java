package androidx.media3.common.audio;

import android.util.SparseArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class ChannelMixingAudioProcessor extends BaseAudioProcessor {

    /* JADX INFO: renamed from: i */
    private final SparseArray f39676i;

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: c */
    protected AudioProcessor.AudioFormat mo32527c(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.f39666c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        ChannelMixingMatrix channelMixingMatrix = (ChannelMixingMatrix) this.f39676i.get(audioFormat.f39665b);
        if (channelMixingMatrix != null) {
            return channelMixingMatrix.m32539h() ? AudioProcessor.AudioFormat.f39663e : new AudioProcessor.AudioFormat(audioFormat.f39664a, channelMixingMatrix.m32538f(), 2);
        }
        throw new AudioProcessor.UnhandledAudioFormatException("No mixing matrix for input channel count", audioFormat);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        ChannelMixingMatrix channelMixingMatrix = (ChannelMixingMatrix) Assertions.m32648i((ChannelMixingMatrix) this.f39676i.get(this.f39669b.f39665b));
        int iRemaining = byteBuffer.remaining() / this.f39669b.f39667d;
        ByteBuffer byteBufferM32531g = m32531g(this.f39670c.f39667d * iRemaining);
        AudioMixingUtil.m32512d(byteBuffer, this.f39669b, byteBufferM32531g, this.f39670c, channelMixingMatrix, iRemaining, false);
        byteBufferM32531g.flip();
    }
}

package com.google.android.exoplayer2.audio;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class ChannelMixingAudioProcessor extends BaseAudioProcessor {

    /* JADX INFO: renamed from: i */
    private final SparseArray f74717i;

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: c */
    protected AudioProcessor.AudioFormat mo68795c(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.f74649c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        ChannelMixingMatrix channelMixingMatrix = (ChannelMixingMatrix) this.f74717i.get(audioFormat.f74648b);
        if (channelMixingMatrix != null) {
            return channelMixingMatrix.m68804d() ? AudioProcessor.AudioFormat.f74646e : new AudioProcessor.AudioFormat(audioFormat.f74647a, channelMixingMatrix.m68803c(), 2);
        }
        throw new AudioProcessor.UnhandledAudioFormatException("No mixing matrix for input channel count", audioFormat);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        ChannelMixingMatrix channelMixingMatrix = (ChannelMixingMatrix) Assertions.m73590i((ChannelMixingMatrix) this.f74717i.get(this.f74708b.f74648b));
        ByteBuffer byteBufferM68799g = m68799g((byteBuffer.remaining() / this.f74708b.f74650d) * this.f74709c.f74650d);
        int iM68801a = channelMixingMatrix.m68801a();
        int iM68803c = channelMixingMatrix.m68803c();
        float[] fArr = new float[iM68803c];
        while (byteBuffer.hasRemaining()) {
            for (int i3 = 0; i3 < iM68801a; i3++) {
                short s2 = byteBuffer.getShort();
                for (int i4 = 0; i4 < iM68803c; i4++) {
                    fArr[i4] = fArr[i4] + (channelMixingMatrix.m68802b(i3, i4) * s2);
                }
            }
            for (int i5 = 0; i5 < iM68803c; i5++) {
                short sM74048p = (short) Util.m74048p(fArr[i5], -32768.0f, 32767.0f);
                byteBufferM68799g.put((byte) (sM74048p & 255));
                byteBufferM68799g.put((byte) ((sM74048p >> 8) & 255));
                fArr[i5] = 0.0f;
            }
        }
        byteBufferM68799g.flip();
    }
}

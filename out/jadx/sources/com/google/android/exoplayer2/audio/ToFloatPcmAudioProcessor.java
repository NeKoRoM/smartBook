package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
final class ToFloatPcmAudioProcessor extends BaseAudioProcessor {

    /* JADX INFO: renamed from: i */
    private static final int f74939i = Float.floatToIntBits(Float.NaN);

    /* JADX INFO: renamed from: h */
    private static void m69006h(int i3, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i3) * 4.656612875245797E-10d));
        if (iFloatToIntBits == f74939i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: c */
    public AudioProcessor.AudioFormat mo68795c(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        int i3 = audioFormat.f74649c;
        if (Util.m74055s0(i3)) {
            return i3 != 4 ? new AudioProcessor.AudioFormat(audioFormat.f74647a, audioFormat.f74648b, 4) : AudioProcessor.AudioFormat.f74646e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferM68799g;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        int i4 = this.f74708b.f74649c;
        if (i4 == 536870912) {
            byteBufferM68799g = m68799g((i3 / 3) * 4);
            while (iPosition < iLimit) {
                m69006h(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), byteBufferM68799g);
                iPosition += 3;
            }
        } else {
            if (i4 != 805306368) {
                throw new IllegalStateException();
            }
            byteBufferM68799g = m68799g(i3);
            while (iPosition < iLimit) {
                m69006h((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), byteBufferM68799g);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM68799g.flip();
    }
}

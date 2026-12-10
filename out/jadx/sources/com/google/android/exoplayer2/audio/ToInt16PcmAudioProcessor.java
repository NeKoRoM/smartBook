package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class ToInt16PcmAudioProcessor extends BaseAudioProcessor {
    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: c */
    public AudioProcessor.AudioFormat mo68795c(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        int i3 = audioFormat.f74649c;
        if (i3 == 3 || i3 == 2 || i3 == 268435456 || i3 == 536870912 || i3 == 805306368 || i3 == 4) {
            return i3 != 2 ? new AudioProcessor.AudioFormat(audioFormat.f74647a, audioFormat.f74648b, 2) : AudioProcessor.AudioFormat.f74646e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        int i4 = this.f74708b.f74649c;
        if (i4 == 3) {
            i3 *= 2;
        } else if (i4 == 4) {
            i3 /= 2;
        } else if (i4 != 268435456) {
            if (i4 != 536870912) {
                if (i4 != 805306368) {
                    throw new IllegalStateException();
                }
                i3 /= 2;
            } else {
                i3 /= 3;
                i3 *= 2;
            }
        }
        ByteBuffer byteBufferM68799g = m68799g(i3);
        int i5 = this.f74708b.f74649c;
        if (i5 == 3) {
            while (iPosition < iLimit) {
                byteBufferM68799g.put((byte) 0);
                byteBufferM68799g.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else if (i5 == 4) {
            while (iPosition < iLimit) {
                short sM74048p = (short) (Util.m74048p(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferM68799g.put((byte) (sM74048p & 255));
                byteBufferM68799g.put((byte) ((sM74048p >> 8) & 255));
                iPosition += 4;
            }
        } else if (i5 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferM68799g.put(byteBuffer.get(iPosition + 1));
                byteBufferM68799g.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i5 == 536870912) {
            while (iPosition < iLimit) {
                byteBufferM68799g.put(byteBuffer.get(iPosition + 1));
                byteBufferM68799g.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else {
            if (i5 != 805306368) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                byteBufferM68799g.put(byteBuffer.get(iPosition + 2));
                byteBufferM68799g.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM68799g.flip();
    }
}

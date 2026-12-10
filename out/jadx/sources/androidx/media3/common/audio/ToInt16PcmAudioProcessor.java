package androidx.media3.common.audio;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public final class ToInt16PcmAudioProcessor extends BaseAudioProcessor {
    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: c */
    public AudioProcessor.AudioFormat mo32527c(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        int i3 = audioFormat.f39666c;
        if (i3 == 3 || i3 == 2 || i3 == 268435456 || i3 == 536870912 || i3 == 1342177280 || i3 == 805306368 || i3 == 1610612736 || i3 == 4) {
            return i3 != 2 ? new AudioProcessor.AudioFormat(audioFormat.f39664a, audioFormat.f39665b, 2) : AudioProcessor.AudioFormat.f39663e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        int i4 = this.f39669b.f39666c;
        if (i4 == 3) {
            i3 *= 2;
        } else if (i4 == 4) {
            i3 /= 2;
        } else if (i4 != 268435456) {
            if (i4 != 536870912) {
                if (i4 != 805306368) {
                    if (i4 != 1342177280) {
                        if (i4 != 1610612736) {
                            throw new IllegalStateException();
                        }
                    }
                }
                i3 /= 2;
            }
            i3 /= 3;
            i3 *= 2;
        }
        ByteBuffer byteBufferM32531g = m32531g(i3);
        int i5 = this.f39669b.f39666c;
        if (i5 == 3) {
            while (iPosition < iLimit) {
                byteBufferM32531g.put((byte) 0);
                byteBufferM32531g.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else if (i5 == 4) {
            while (iPosition < iLimit) {
                short sM33017o = (short) (Util.m33017o(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferM32531g.put((byte) (sM33017o & 255));
                byteBufferM32531g.put((byte) ((sM33017o >> 8) & 255));
                iPosition += 4;
            }
        } else if (i5 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferM32531g.put(byteBuffer.get(iPosition + 1));
                byteBufferM32531g.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i5 == 536870912) {
            while (iPosition < iLimit) {
                byteBufferM32531g.put(byteBuffer.get(iPosition + 1));
                byteBufferM32531g.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else if (i5 == 805306368) {
            while (iPosition < iLimit) {
                byteBufferM32531g.put(byteBuffer.get(iPosition + 2));
                byteBufferM32531g.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        } else if (i5 == 1342177280) {
            while (iPosition < iLimit) {
                byteBufferM32531g.put(byteBuffer.get(iPosition + 1));
                byteBufferM32531g.put(byteBuffer.get(iPosition));
                iPosition += 3;
            }
        } else {
            if (i5 != 1610612736) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                byteBufferM32531g.put(byteBuffer.get(iPosition + 1));
                byteBufferM32531g.put(byteBuffer.get(iPosition));
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM32531g.flip();
    }
}

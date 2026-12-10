package androidx.media3.common.audio;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class AudioMixingUtil {
    /* JADX INFO: renamed from: a */
    private static float m32509a(float f3) {
        return Util.m33017o(f3 * (f3 < 0.0f ? 32768 : 32767), -32768.0f, 32767.0f);
    }

    /* JADX INFO: renamed from: b */
    private static float m32510b(ByteBuffer byteBuffer, boolean z2, boolean z3) {
        if (z3) {
            return z2 ? byteBuffer.getShort() : m32509a(byteBuffer.getFloat());
        }
        return z2 ? m32511c(byteBuffer.getShort()) : byteBuffer.getFloat();
    }

    /* JADX INFO: renamed from: c */
    private static float m32511c(short s2) {
        return s2 / (s2 < 0 ? 32768 : 32767);
    }

    /* JADX INFO: renamed from: d */
    public static ByteBuffer m32512d(ByteBuffer byteBuffer, AudioProcessor.AudioFormat audioFormat, ByteBuffer byteBuffer2, AudioProcessor.AudioFormat audioFormat2, ChannelMixingMatrix channelMixingMatrix, int i3, boolean z2) {
        boolean z3 = audioFormat.f39666c == 2;
        boolean z4 = audioFormat2.f39666c == 2;
        int iM32536d = channelMixingMatrix.m32536d();
        int iM32538f = channelMixingMatrix.m32538f();
        float[] fArr = new float[iM32536d];
        float[] fArr2 = new float[iM32538f];
        for (int i4 = 0; i4 < i3; i4++) {
            if (z2) {
                int iPosition = byteBuffer2.position();
                for (int i5 = 0; i5 < iM32538f; i5++) {
                    fArr2[i5] = m32510b(byteBuffer2, z4, z4);
                }
                byteBuffer2.position(iPosition);
            }
            for (int i6 = 0; i6 < iM32536d; i6++) {
                fArr[i6] = m32510b(byteBuffer, z3, z4);
            }
            for (int i7 = 0; i7 < iM32538f; i7++) {
                for (int i8 = 0; i8 < iM32536d; i8++) {
                    fArr2[i7] = fArr2[i7] + (fArr[i8] * channelMixingMatrix.m32537e(i8, i7));
                }
                if (z4) {
                    byteBuffer2.putShort((short) Util.m33017o(fArr2[i7], -32768.0f, 32767.0f));
                } else {
                    byteBuffer2.putFloat(Util.m33017o(fArr2[i7], -1.0f, 1.0f));
                }
                fArr2[i7] = 0.0f;
            }
        }
        return byteBuffer2;
    }
}

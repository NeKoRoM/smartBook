package androidx.media3.common.util;

import android.media.MediaFormat;
import androidx.media3.common.ColorInfo;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public final class MediaFormatUtil {
    /* JADX INFO: renamed from: a */
    public static byte[] m32783a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public static ColorInfo m32784b(MediaFormat mediaFormat) {
        return m32785c(mediaFormat, false);
    }

    /* JADX INFO: renamed from: c */
    private static ColorInfo m32785c(MediaFormat mediaFormat, boolean z2) {
        if (Util.f39943a < 24) {
            return null;
        }
        int iM32786d = m32786d(mediaFormat, "color-standard", -1);
        int iM32786d2 = m32786d(mediaFormat, "color-range", -1);
        int iM32786d3 = m32786d(mediaFormat, "color-transfer", -1);
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
        byte[] bArrM32783a = byteBuffer != null ? m32783a(byteBuffer) : null;
        if (!z2) {
            if (!m32788f(iM32786d)) {
                iM32786d = -1;
            }
            if (!m32787e(iM32786d2)) {
                iM32786d2 = -1;
            }
            if (!m32789g(iM32786d3)) {
                iM32786d3 = -1;
            }
        }
        if (iM32786d == -1 && iM32786d2 == -1 && iM32786d3 == -1 && bArrM32783a == null) {
            return null;
        }
        return new ColorInfo.Builder().m31800d(iM32786d).m31799c(iM32786d2).m31801e(iM32786d3).m31802f(bArrM32783a).m31797a();
    }

    /* JADX INFO: renamed from: d */
    public static int m32786d(MediaFormat mediaFormat, String str, int i3) {
        return mediaFormat.containsKey(str) ? mediaFormat.getInteger(str) : i3;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m32787e(int i3) {
        return i3 == 2 || i3 == 1 || i3 == -1;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m32788f(int i3) {
        return i3 == 2 || i3 == 1 || i3 == 6 || i3 == -1;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m32789g(int i3) {
        return i3 == 1 || i3 == 3 || i3 == 6 || i3 == 7 || i3 == -1;
    }

    /* JADX INFO: renamed from: h */
    public static void m32790h(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m32791i(MediaFormat mediaFormat, ColorInfo colorInfo) {
        if (colorInfo != null) {
            m32793k(mediaFormat, "color-transfer", colorInfo.f38853d);
            m32793k(mediaFormat, "color-standard", colorInfo.f38851b);
            m32793k(mediaFormat, "color-range", colorInfo.f38852c);
            m32790h(mediaFormat, "hdr-static-info", colorInfo.f38854f);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m32792j(MediaFormat mediaFormat, String str, float f3) {
        if (f3 != -1.0f) {
            mediaFormat.setFloat(str, f3);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m32793k(MediaFormat mediaFormat, String str, int i3) {
        if (i3 != -1) {
            mediaFormat.setInteger(str, i3);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m32794l(MediaFormat mediaFormat, List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            mediaFormat.setByteBuffer("csd-" + i3, ByteBuffer.wrap((byte[]) list.get(i3)));
        }
    }
}

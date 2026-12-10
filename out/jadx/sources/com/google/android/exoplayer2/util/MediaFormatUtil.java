package com.google.android.exoplayer2.util;

import android.media.MediaFormat;
import com.google.android.exoplayer2.video.ColorInfo;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class MediaFormatUtil {
    /* JADX INFO: renamed from: a */
    public static byte[] m73752a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public static ColorInfo m73753b(MediaFormat mediaFormat) {
        return m73754c(mediaFormat, false);
    }

    /* JADX INFO: renamed from: c */
    private static ColorInfo m73754c(MediaFormat mediaFormat, boolean z2) {
        if (Util.f80617a < 24) {
            return null;
        }
        int iM73755d = m73755d(mediaFormat, "color-standard", -1);
        int iM73755d2 = m73755d(mediaFormat, "color-range", -1);
        int iM73755d3 = m73755d(mediaFormat, "color-transfer", -1);
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
        byte[] bArrM73752a = byteBuffer != null ? m73752a(byteBuffer) : null;
        if (!z2) {
            if (!m73757f(iM73755d)) {
                iM73755d = -1;
            }
            if (!m73756e(iM73755d2)) {
                iM73755d2 = -1;
            }
            if (!m73758g(iM73755d3)) {
                iM73755d3 = -1;
            }
        }
        if (iM73755d == -1 && iM73755d2 == -1 && iM73755d3 == -1 && bArrM73752a == null) {
            return null;
        }
        return new ColorInfo.Builder().m74104c(iM73755d).m74103b(iM73755d2).m74105d(iM73755d3).m74106e(bArrM73752a).m74102a();
    }

    /* JADX INFO: renamed from: d */
    public static int m73755d(MediaFormat mediaFormat, String str, int i3) {
        return mediaFormat.containsKey(str) ? mediaFormat.getInteger(str) : i3;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m73756e(int i3) {
        return i3 == 2 || i3 == 1 || i3 == -1;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m73757f(int i3) {
        return i3 == 2 || i3 == 1 || i3 == 6 || i3 == -1;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m73758g(int i3) {
        return i3 == 1 || i3 == 3 || i3 == 6 || i3 == 7 || i3 == -1;
    }

    /* JADX INFO: renamed from: h */
    public static void m73759h(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m73760i(MediaFormat mediaFormat, ColorInfo colorInfo) {
        if (colorInfo != null) {
            m73762k(mediaFormat, "color-transfer", colorInfo.f80664d);
            m73762k(mediaFormat, "color-standard", colorInfo.f80662b);
            m73762k(mediaFormat, "color-range", colorInfo.f80663c);
            m73759h(mediaFormat, "hdr-static-info", colorInfo.f80665f);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m73761j(MediaFormat mediaFormat, String str, float f3) {
        if (f3 != -1.0f) {
            mediaFormat.setFloat(str, f3);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m73762k(MediaFormat mediaFormat, String str, int i3) {
        if (i3 != -1) {
            mediaFormat.setInteger(str, i3);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m73763l(MediaFormat mediaFormat, List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            mediaFormat.setByteBuffer("csd-" + i3, ByteBuffer.wrap((byte[]) list.get(i3)));
        }
    }
}

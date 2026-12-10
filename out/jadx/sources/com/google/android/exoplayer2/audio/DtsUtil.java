package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class DtsUtil {

    /* JADX INFO: renamed from: a */
    private static final int[] f74843a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: b */
    private static final int[] f74844b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: c */
    private static final int[] f74845c = {64, InterfaceC13347c3.d.b.f99519j, 128, PsExtractor.AUDIO_STREAM, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, C13781a.f101803n, IronSourceConstants.IS_AD_UNIT_CAPPED, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static int m68896a(byte[] bArr) {
        int i3;
        byte b3;
        int i4;
        int i5;
        byte b4;
        boolean z2 = false;
        byte b5 = bArr[0];
        if (b5 != -2) {
            if (b5 == -1) {
                i5 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b4 = bArr[9];
            } else if (b5 != 31) {
                i3 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b3 = bArr[7];
            } else {
                i5 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b4 = bArr[8];
            }
            i4 = (((b4 & 60) >> 2) | i5) + 1;
            z2 = true;
            if (z2) {
                return (i4 * 16) / 14;
            }
            return i4;
        }
        i3 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b3 = bArr[6];
        i4 = (((b3 & 240) >> 4) | i3) + 1;
        if (z2) {
            return (i4 * 16) / 14;
        }
        return i4;
    }

    /* JADX INFO: renamed from: b */
    private static ParsableBitArray m68897b(byte[] bArr) {
        if (bArr[0] == 127) {
            return new ParsableBitArray(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (m68898c(bArrCopyOf)) {
            for (int i3 = 0; i3 < bArrCopyOf.length - 1; i3 += 2) {
                byte b3 = bArrCopyOf[i3];
                int i4 = i3 + 1;
                bArrCopyOf[i3] = bArrCopyOf[i4];
                bArrCopyOf[i4] = b3;
            }
        }
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            ParsableBitArray parsableBitArray2 = new ParsableBitArray(bArrCopyOf);
            while (parsableBitArray2.m73811b() >= 16) {
                parsableBitArray2.m73827r(2);
                parsableBitArray.m73815f(parsableBitArray2.m73817h(14), 14);
            }
        }
        parsableBitArray.m73823n(bArrCopyOf);
        return parsableBitArray;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m68898c(byte[] bArr) {
        byte b3 = bArr[0];
        return b3 == -2 || b3 == -1;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m68899d(int i3) {
        return i3 == 2147385345 || i3 == -25230976 || i3 == 536864768 || i3 == -14745368;
    }

    /* JADX INFO: renamed from: e */
    public static int m68900e(ByteBuffer byteBuffer) {
        int i3;
        byte b3;
        int i4;
        byte b4;
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition = byteBuffer.position();
        byte b5 = byteBuffer.get(iPosition);
        if (b5 != -2) {
            if (b5 == -1) {
                i3 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b4 = byteBuffer.get(iPosition + 7);
            } else if (b5 != 31) {
                i3 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b3 = byteBuffer.get(iPosition + 5);
            } else {
                i3 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b4 = byteBuffer.get(iPosition + 6);
            }
            i4 = b4 & 60;
            return (((i4 >> 2) | i3) + 1) * 32;
        }
        i3 = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b3 = byteBuffer.get(iPosition + 4);
        i4 = b3 & 252;
        return (((i4 >> 2) | i3) + 1) * 32;
    }

    /* JADX INFO: renamed from: f */
    public static int m68901f(byte[] bArr) {
        int i3;
        byte b3;
        int i4;
        byte b4;
        byte b5 = bArr[0];
        if (b5 != -2) {
            if (b5 == -1) {
                i3 = (bArr[4] & 7) << 4;
                b4 = bArr[7];
            } else if (b5 != 31) {
                i3 = (bArr[4] & 1) << 6;
                b3 = bArr[5];
            } else {
                i3 = (bArr[5] & 7) << 4;
                b4 = bArr[6];
            }
            i4 = b4 & 60;
            return (((i4 >> 2) | i3) + 1) * 32;
        }
        i3 = (bArr[5] & 1) << 6;
        b3 = bArr[4];
        i4 = b3 & 252;
        return (((i4 >> 2) | i3) + 1) * 32;
    }

    /* JADX INFO: renamed from: g */
    public static Format m68902g(byte[] bArr, String str, String str2, DrmInitData drmInitData) {
        ParsableBitArray parsableBitArrayM68897b = m68897b(bArr);
        parsableBitArrayM68897b.m73827r(60);
        int i3 = f74843a[parsableBitArrayM68897b.m73817h(6)];
        int i4 = f74844b[parsableBitArrayM68897b.m73817h(4)];
        int iM73817h = parsableBitArrayM68897b.m73817h(5);
        int[] iArr = f74845c;
        int i5 = iM73817h >= iArr.length ? -1 : (iArr[iM73817h] * 1000) / 2;
        parsableBitArrayM68897b.m73827r(10);
        return new Format.Builder().m67622U(str).m67634g0(MimeTypes.AUDIO_DTS).m67610I(i5).m67611J(i3 + (parsableBitArrayM68897b.m73817h(2) > 0 ? 1 : 0)).m67635h0(i4).m67616O(drmInitData).m67625X(str2).m67608G();
    }
}
